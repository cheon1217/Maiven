package com.maiven.common.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SuccessResponse<T> {

    private final boolean success = true;
    private final T data;

    public static <T> SuccessResponse<T> ok(T data) {
        return SuccessResponse.<T>builder()
                .data(data)
                .build();
    }
}