package vn.truongngo.ptit.oop.midterm.persistence.specification;

import java.util.Collection;
import java.util.List;

public class WhereClause {

    private final CriteriaBuilder builder;
    private final String field;

    WhereClause(CriteriaBuilder builder, String field) {
        this.builder = builder;
        this.field = field;
    }

    public CriteriaBuilder isEqualTo(Object value) {
        return builder.add(this.field, Operator.EQ, value);
    }

    public CriteriaBuilder isNotEqualTo(Object value) {
        return builder.add(this.field, Operator.NE, value);
    }

    public CriteriaBuilder contains(String value) {
        if (value != null && !value.isEmpty()) {
            return builder.add(this.field, Operator.LIKE, "%" + value + "%");
        }
        return builder;
    }

    public CriteriaBuilder isGreaterThan(Number value) {
        return builder.add(this.field, Operator.GT, value);
    }

    public CriteriaBuilder isGreaterThanOrEqualTo(Number value) {
        return builder.add(this.field, Operator.GTE, value);
    }

    public CriteriaBuilder isLessThan(Number value) {
        return builder.add(this.field, Operator.LT, value);
    }

    public CriteriaBuilder isLessThanOrEqualTo(Number value) {
        return builder.add(this.field, Operator.LTE, value);
    }

    public CriteriaBuilder in(Collection<?> values) {
        return builder.add(this.field, Operator.IN, values);
    }

    public CriteriaBuilder isBetween(Object startValue, Object endValue) {
        if (startValue != null && endValue != null) {
            return builder.add(this.field, Operator.BETWEEN, List.of(startValue, endValue));
        }
        return builder;
    }
}