package ir.maktabsharif.redisexample.service.impl;

import ir.maktabsharif.redisexample.mapper.CategoryMapper;
import ir.maktabsharif.redisexample.model.Category;
import ir.maktabsharif.redisexample.model.CategoryDto;
import ir.maktabsharif.redisexample.repository.CategoryRepository;
import ir.maktabsharif.redisexample.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository repository;

    private final RedisTemplate<String,Object> redisTemplate;
    private final String LIST_KEY = "all_category::all";

    @Override
    public CategoryDto addOrUpdate(Category category) {
        Category saved = repository.save(category);

        String singleKey = "allCategories:" + saved.getId();
        redisTemplate.opsForValue().set(singleKey, CategoryMapper.toDto(saved), Duration.ofMinutes(10));
        redisTemplate.delete(LIST_KEY); // پاک کردن لیست کامل برای بازسازی

        return CategoryMapper.toDto(saved);
    }

    @Override
    public CategoryDto findById(Long id) {
        CategoryDto categoryDto = (CategoryDto) redisTemplate.opsForValue().get("allCategories:" + id);
        if (redisTemplate.opsForValue().get("allCategories:"+id) != null) return categoryDto;
        CategoryDto dto = CategoryMapper.toDto(repository.findById(id).orElseThrow(IllegalArgumentException::new));
        redisTemplate.opsForValue().set("allCategories:" + id,dto,Duration.ofMinutes(10));
        return dto;
    }

    @Override
    public List<CategoryDto> findAll() {
        List<CategoryDto> cachedList = (List<CategoryDto>) redisTemplate.opsForValue().get(LIST_KEY);
        if (cachedList != null) return cachedList;
        List<CategoryDto> list = repository.findAll().stream().map(CategoryMapper::toDto).toList();
        redisTemplate.opsForValue().set(LIST_KEY, list, Duration.ofMinutes(10));
        return list;
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
        CategoryDto categoryDto = (CategoryDto) redisTemplate.opsForValue().get("allCategories:" + id);
        if (categoryDto != null)
            redisTemplate.delete("allCategories:" + id);
    }
}
