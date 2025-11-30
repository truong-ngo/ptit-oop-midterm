package vn.truongngo.ptit.oop.midterm.domain;

import vn.truongngo.ptit.oop.midterm.persistence.annotation.Id;
import vn.truongngo.ptit.oop.midterm.persistence.annotation.Table;

@Table(name = "course")
public class Course {
    @Id
    private Long id;
    private String code;
    private String name;
    private Double fee;
    private Integer duration;
    private String description;
    private String creator;

    public Course() {
    }

    public Course(Long id, String code, String name, Double fee, Integer duration, String description, String creator) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.fee = fee;
        this.duration = duration;
        this.description = description;
        this.creator = creator;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Double getFee() {
        return fee;
    }

    public Integer getDuration() {
        return duration;
    }

    public String getDescription() {
        return description;
    }

    public String getCreator() {
        return creator;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setFee(Double fee) {
        this.fee = fee;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private String code;
        private String name;
        private Double fee;
        private Integer duration;
        private String description;
        private String creator;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder code(String code) {
            this.code = code;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder fee(Double fee) {
            this.fee = fee;
            return this;
        }

        public Builder duration(Integer duration) {
            this.duration = duration;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder creator(String creator) {
            this.creator = creator;
            return this;
        }

        public Course build() {
            return new Course(id, code, name, fee, duration, description, creator);
        }
    }

}

