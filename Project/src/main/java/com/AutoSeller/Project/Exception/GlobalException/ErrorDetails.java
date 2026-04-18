package com.AutoSeller.Project.Exception.GlobalException;

import java.time.LocalDateTime;

public record ErrorDetails(
    LocalDateTime timestamp,
    String message,
    String details,
    int errorCode
) {
    
}
