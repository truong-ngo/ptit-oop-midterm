package vn.truongngo.ptit.oop.midterm.persistence.specification;

import java.util.ArrayList;
import java.util.List;

public class CriteriaBuilder {

    private final List<Criteria> criteriaList;

    private CriteriaBuilder() {
        this.criteriaList = new ArrayList<>();
    }

    public static CriteriaBuilder builder() {
        return new CriteriaBuilder();
    }

    public WhereClause where(String field) {
        return new WhereClause(this, field);
    }

    public CriteriaBuilder add(String field, Operator operator, Object value) {
        if (value != null && !(value instanceof String && ((String) value).isEmpty())) {
            criteriaList.add(new Criteria(field, operator, value));
        }
        return this;
    }

    public List<Criteria> build() {
        return this.criteriaList;
    }
}