package ir.maktabsharif.redisexample.model;

import lombok.AllArgsConstructor;
import lombok.Builder;

@AllArgsConstructor
@Builder
public class BaseDto<T> {

    private String message;

    private T data;
}
