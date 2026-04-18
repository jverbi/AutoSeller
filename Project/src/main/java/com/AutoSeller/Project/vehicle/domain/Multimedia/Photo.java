package com.AutoSeller.Project.vehicle.domain.Multimedia;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record Photo( String url,  boolean isCover, int order) {
    
    public Photo{

        if(!url.startsWith("Http")){
            throw new ValidationObjectException("Photo URL must be a valid HTTP/HTTPS URL");
        }
        if (order < 0) {
            throw new ValidationObjectException("Photo order cannot be negative");
        }
    }

    public static Photo of(String url, int order) {
        return new Photo(url, false, order);
    }

    public static Photo cover(String url) {
        return new Photo(url, true, 0);
    }
}
