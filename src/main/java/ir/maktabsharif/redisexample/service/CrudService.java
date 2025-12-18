package ir.maktabsharif.redisexample.service;

import java.util.List;

public interface CrudService<T>{

    T addOrUpdate(T t);

    T findById(Long id);

    List<T> findAll();

    void deleteById(Long id);


}
