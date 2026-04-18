package com.AutoSeller.Project.vehicle.domain.Multimedia;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record Video(String url) {
    
    public Video {
        
        if (!url.startsWith("http")) {
            throw new ValidationObjectException("Video URL must be a valid HTTP/HTTPS URL");
        }
    }

    public static Video of(String url) {
        return new Video(url);
    }
}
