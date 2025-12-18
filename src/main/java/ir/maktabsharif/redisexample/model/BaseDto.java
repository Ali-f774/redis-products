package ir.maktabsharif.redisexample.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Builder
@Data
public class BaseDto<T> {

    private String message;

    private T data;
}
