package ir.maktabsharif.redisexample.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class AddProductDto{
       private Long id;
       private String name;
       private Double price;
       private Integer stock;
       private Long categoryId;
}
