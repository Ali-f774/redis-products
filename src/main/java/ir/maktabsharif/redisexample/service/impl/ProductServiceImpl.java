package ir.maktabsharif.redisexample.service.impl;

import ir.maktabsharif.redisexample.model.Product;
import ir.maktabsharif.redisexample.repository.ProductRepository;
import ir.maktabsharif.redisexample.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    @Override
    public Product addOrUpdate(Product product) {
        return repository.save(product);
    }

    @Override
    public Product findById(Long id) {
        return repository.findById(id).orElseThrow(IllegalArgumentException::new);
    }

    @Override
    public List<Product> findAll() {
        return repository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        repository.delete(findById(id));
    }
}
