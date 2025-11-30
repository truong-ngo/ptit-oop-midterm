package vn.truongngo.ptit.oop.midterm.persistence.repository;

import vn.truongngo.ptit.oop.midterm.persistence.specification.Criteria;

import java.util.List;
import java.util.Optional;

public interface Repository<E, ID> {
    E insert(E entity);
    void update(E entity);
    Optional<E> findById(ID id);
    boolean existsById(ID id);
    boolean deleteById(ID id);
    List<E> findAll();

    List<E> search(List<Criteria> criteriaList);
}
