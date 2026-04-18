package com.AutoSeller.Project.vehicle.infrastructure.Entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PhotoEmbeddable {

    private String url;

    private boolean isCover;

    private int photoOrder;

}
