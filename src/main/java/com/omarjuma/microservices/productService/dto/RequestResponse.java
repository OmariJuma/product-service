package com.omarjuma.microservices.productService.dto;

import java.time.LocalDateTime;

public record RequestResponse(int status,
                              String message,
                              Object body,
                              LocalDateTime timestamp) {
}
