package ir.maktabsharif.redisexample.service.impl;

import ir.maktabsharif.redisexample.model.Category;
import ir.maktabsharif.redisexample.repository.CategoryRepository;
import ir.maktabsharif.redisexample.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository repository;


    @Override
    public Category addOrUpdate(Category category) {
        return repository.save(category);
    }

    @Override
    public Category findById(Long id) {
        return repository.findById(id).orElseThrow(IllegalArgumentException::new);
    }

    @Override
    public List<Category> findAll() {
        return repository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        repository.delete(findById(id));
    }
}
