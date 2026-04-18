package com.AutoSeller.Project.user.dtoCommon;

public record UpdatePasswordDto(
    String oldPassword,
    String newPassword
) {
    
}
