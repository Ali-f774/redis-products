package ir.maktabsharif.redisexample.model;

public record AddProductDto(
        String name,
        Double price,
        Integer stock,
        Long categoryId
) {
}
