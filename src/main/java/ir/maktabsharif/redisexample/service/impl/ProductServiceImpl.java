package ir.maktabsharif.redisexample.service.impl;

import ir.maktabsharif.redisexample.mapper.ProductMapper;
import ir.maktabsharif.redisexample.model.AddProductDto;
import ir.maktabsharif.redisexample.model.Product;
import ir.maktabsharif.redisexample.repository.ProductRepository;
import ir.maktabsharif.redisexample.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final ProductMapper productMapper;

    @CachePut(value = "all_product",key = "#result.id")
    @CacheEvict(value = "all_product",key = "'all'")
    @Override
    public AddProductDto addOrUpdate(Product product) {
         return productMapper.toDto(repository.save(product));
    }

    @Cacheable(value = "all_product",key = "#id")
    @Override
    public AddProductDto findById(Long id) {
        return productMapper.toDto(repository.findById(id).orElseThrow(IllegalArgumentException::new));
    }

    @Cacheable(value = "all_product",key = "'all'")
    @Override
    public List<AddProductDto> findAll() {
        return repository.findAll().stream().map(productMapper::toDto).toList();
    }


    @CacheEvict(value = "all_product",key = "#id")
    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
