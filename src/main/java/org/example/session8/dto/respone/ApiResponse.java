package org.example.session8.dto.respone;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApiResponse <T> {
    boolean success;
    String message;
    T data;
}
