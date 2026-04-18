package com.AutoSeller.Project.vehicle.app.Service.UpdatesDataServices;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.vehicle.app.Dto.MultimediaDto.PhotoDto;
import com.AutoSeller.Project.vehicle.app.Dto.MultimediaDto.VideoDto;
import com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase.UpdateMediaUseCase;
import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort;
import com.AutoSeller.Project.vehicle.domain.Multimedia.*;
import com.AutoSeller.Project.vehicle.domain.Vehicle;

@Service
public class UpdateMediaService implements UpdateMediaUseCase {

    private final VehicleRepositoryPort repository;

    public UpdateMediaService(VehicleRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void updateMedia(UUID id, List<PhotoDto> photoDto, VideoDto videoDto) {

        Vehicle vehicle = repository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Vehicle not found with id: " + id));

        
        List<Photo> updatedPhotos;
    
        if (photoDto != null && !photoDto.isEmpty()) {
            updatedPhotos = photoDto.stream()
                .map(p -> new Photo(p.url(), p.isCover(), p.order()))
                .collect(Collectors.toList());
        } else {
            
            updatedPhotos = vehicle.getPhoto(); 
        }

        Video updatedVideo = (videoDto != null) 
            ? new Video(videoDto.Url())
            : vehicle.getVideo();

        vehicle.updateMedia(updatedPhotos, updatedVideo);
        repository.saveVehicle(vehicle);
    }
}
