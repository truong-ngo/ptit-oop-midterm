package vn.truongngo.ptit.oop.midterm.persistence.specification;

public enum Operator {
    EQ("="),
    NE("!="),
    GT(">"),
    LT("<"),
    GTE(">="),
    LTE("<="),
    LIKE("LIKE"),
    IN("IN"),
    BETWEEN("BETWEEN");

    private final String token;

    Operator(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }
}