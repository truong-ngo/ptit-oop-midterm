package vn.truongngo.ptit.oop.midterm.persistence.repository;

import vn.truongngo.ptit.oop.midterm.persistence.annotation.Column;
import vn.truongngo.ptit.oop.midterm.persistence.annotation.Id;
import vn.truongngo.ptit.oop.midterm.persistence.annotation.Table;
import vn.truongngo.ptit.oop.midterm.persistence.jdbc.JdbcExecutor;
import vn.truongngo.ptit.oop.midterm.persistence.jdbc.SqlResult;
import vn.truongngo.ptit.oop.midterm.persistence.specification.Criteria;
import vn.truongngo.ptit.oop.midterm.utils.Utils;

import java.lang.reflect.Field;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;

public class BaseRepository<E, ID> implements Repository<E, ID> {

    private final Class<E> entityClass;
    private final String tableName;

    private Field idField;
    private final Map<String, Field> columnFields = new LinkedHashMap<>();

    public BaseRepository(Class<E> entityClass) {
        this.entityClass = entityClass;
        Table table = entityClass.getAnnotation(Table.class);
        String tableName = table.name();
        this.tableName = tableName.isEmpty() ? Utils.toSnakeCase(entityClass.getSimpleName()) : tableName;
        boolean isIdAnnotated = false;
        for (Field f : entityClass.getDeclaredFields()) {
            f.setAccessible(true);
            columnFields.put(f.getName(), f);
            if (f.isAnnotationPresent(Id.class)) {
                isIdAnnotated = true;
                idField = f;
                idField.setAccessible(true);
            }
        }
        if (!isIdAnnotated) {
            throw new IllegalStateException(entityClass.getSimpleName() + " is not annotated with @Id");
        }
    }

    @Override
    public E insert(E entity) {
        String sql = buildInsertSql();
        Object[] params = getColumnValuesWithoutId(entity);
        Long generatedId = JdbcExecutor.executeInsertAndGetGeneratedId(sql, params);

        try {
            if (idField.getType() == Long.class || idField.getType() == long.class) {
                idField.set(entity, generatedId);
            } else {
                throw new IllegalStateException("Unsupported Id type for auto-generation: " + idField.getType());
            }
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to set generated Id on entity", e);
        }

        return entity;
    }

    @Override
    public void update(E entity) {
        String sql = buildUpdateSql();
        Object idValue;
        try {
            idValue = idField.get(entity);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        List<Object> paramsList = new ArrayList<>(Arrays.asList(getColumnValues(entity)));
        paramsList.add(idValue);
        int rows = JdbcExecutor.executeUpdate(sql, paramsList.toArray());
        if (rows == 0) throw new RuntimeException("Update failed");
    }

    @Override
    public Optional<E> findById(ID id) {
        if (idField == null) throw new RuntimeException("Entity has no @Id field");
        String idCol = getIdColumnName();
        String sql = "SELECT * FROM " + tableName + " WHERE " + idCol + " = ?";
        try (SqlResult result = JdbcExecutor.executeQuery(sql, id)) {
            ResultSet rs = result.getResultSet();
            if (rs.next()) {
                return Optional.of(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
        return Optional.empty();
    }

    @Override
    public boolean existsById(ID id) {
        if (idField == null) {
            throw new IllegalStateException("Entity must have @Id field to check existence");
        }
        String idCol = getIdColumnName();
        String sql = "SELECT 1 FROM " + tableName + " WHERE " + idCol + " = ? LIMIT 1";
        try (SqlResult result = JdbcExecutor.executeQuery(sql, id)) {
            ResultSet rs = result.getResultSet();
            return rs.next();
        } catch (SQLException e) {
            throw new IllegalStateException("existsById query failed", e);
        }
    }

    @Override
    public boolean deleteById(ID id) {
        if (idField == null) {
            throw new RuntimeException("Entity must have @Id field to delete by id");
        }
        String idCol = getIdColumnName();
        String sql = "DELETE FROM " + tableName + " WHERE " + idCol + " = ?";
        int rowsAffected = JdbcExecutor.executeUpdate(sql, id);
        return rowsAffected > 0;
    }

    @Override
    public List<E> findAll() {
        String sql = "SELECT * FROM " + tableName + " ORDER BY " + getIdColumnName() + " DESC";
        List<E> list = new ArrayList<>();
        try (SqlResult result = JdbcExecutor.executeQuery(sql)) {
            ResultSet rs = result.getResultSet();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public List<E> search(List<Criteria> criteriaList) {
        String sql = buildSearchSql(criteriaList);
        Object[] params = buildParams(criteriaList);
        List<E> list = new ArrayList<>();
        try (SqlResult result = JdbcExecutor.executeQuery(sql, params)) {
            ResultSet rs = result.getResultSet();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    private String buildInsertSql() {
        StringBuilder sql = new StringBuilder();
        sql.append("INSERT INTO ");
        sql.append(tableName);
        sql.append(" (");
        String columnNames = columnFields.values().stream()
                .filter(f -> !f.isAnnotationPresent(Id.class))
                .map(this::getColumnName)
                .collect(Collectors.joining(", "));
        sql.append(columnNames);
        sql.append(") VALUES (");
        long numColumns = columnFields.values().stream().filter(f -> !f.isAnnotationPresent(Id.class)).count();
        String placeholders = String.join(", ", Collections.nCopies((int) numColumns, "?"));
        sql.append(placeholders);
        sql.append(")");
        return sql.toString();
    }

    private String buildUpdateSql() {
        List<String> setColumns = columnFields.values().stream().map(this::getColumnName).toList();
        if (setColumns.isEmpty()) {
            throw new RuntimeException("No columns to update in entity " + entityClass.getSimpleName());
        }
        String setClause = setColumns.stream()
                .map(c -> c + " = ?")
                .collect(Collectors.joining(", "));
        String idCol = getIdColumnName();
        return "UPDATE " + tableName + " SET " + setClause + " WHERE " + idCol + " = ?";
    }

    private String buildSearchSql(List<Criteria> criteriaList) {
        StringBuilder sql = new StringBuilder("SELECT * FROM ").append(tableName);
        if (criteriaList != null && !criteriaList.isEmpty()) {
            sql.append(" WHERE ");
            List<String> conditions = new ArrayList<>();
            for (Criteria c : criteriaList) {
                Field f = columnFields.get(c.field());
                if (f == null) throw new RuntimeException("Unknown field: " + c.field());
                String colName = getColumnName(f);

                switch (c.operator()) {
                    case IN:
                        Collection<?> coll = (Collection<?>) c.value();
                        if (coll == null || coll.isEmpty()) {
                            conditions.add("1 = 0");
                        } else {
                            String placeholders = String.join(",", Collections.nCopies(coll.size(), "?"));
                            conditions.add(colName + " IN (" + placeholders + ")");
                        }
                        break;
                    
                    case BETWEEN:
                        conditions.add(colName + " BETWEEN ? AND ?");
                        break;

                    default:
                        conditions.add(colName + " " + c.operator().getToken() + " ?");
                        break;
                }
            }
            sql.append(String.join(" AND ", conditions));
        }
        return sql.toString();
    }

    private E mapRow(ResultSet rs) {
        try {
            E entity = entityClass.getDeclaredConstructor().newInstance();
            for (Map.Entry<String, Field> entry : columnFields.entrySet()) {
                Object value = rs.getObject(getColumnName(entry.getValue()));
                entry.getValue().set(entity, value);
            }
            return entity;
        } catch (Exception e) {
            throw new IllegalStateException("Mapping ResultSet to entity failed", e);
        }
    }

    private String getColumnName(Field f) {
        Column c = f.getAnnotation(Column.class);
        return (c != null && !c.name().isEmpty()) ? c.name() : Utils.toSnakeCase(f.getName());
    }

    private String getIdColumnName() {
        return getColumnName(idField);
    }

    private Object[] getColumnValues(E entity) {
        return columnFields.values().stream().map(f -> {
            try {
                return f.get(entity);
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot access field " + f.getName(), e);
            }
        }).toArray();
    }

    private Object[] getColumnValuesWithoutId(E entity) {
        return columnFields.values().stream()
                .filter(f -> !f.isAnnotationPresent(Id.class))
                .map(f -> {
                    try {
                        return f.get(entity);
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException("Cannot access field " + f.getName(), e);
                    }
                }).toArray();
    }

    private Object[] buildParams(List<Criteria> criteriaList) {
        List<Object> params = new ArrayList<>();
        if (criteriaList == null) return params.toArray();

        for (Criteria c : criteriaList) {
            switch (c.operator()) {
                case IN:
                    Collection<?> coll = (Collection<?>) c.value();
                    if (coll != null && !coll.isEmpty()) {
                        params.addAll(coll);
                    }
                    break;
                
                case BETWEEN:
                    List<?> values = (List<?>) c.value();
                    if (values != null && values.size() == 2) {
                        params.add(values.get(0));
                        params.add(values.get(1));
                    } else {
                        throw new IllegalStateException("Invalid between value");
                    }
                    break;

                default:
                    params.add(c.value());
                    break;
            }
        }
        return params.toArray();
    }
}