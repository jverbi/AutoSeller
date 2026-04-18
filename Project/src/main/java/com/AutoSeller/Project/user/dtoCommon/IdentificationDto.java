package com.AutoSeller.Project.user.dtoCommon;

import com.AutoSeller.Project.user.valueObject.IdentificationTypeEnum;

public record IdentificationDto(
    IdentificationTypeEnum type,
    String number
) {

    
    
}
