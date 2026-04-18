package com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase;

import java.util.List;
import java.util.UUID;

import com.AutoSeller.Project.vehicle.app.Dto.MultimediaDto.PhotoDto;
import com.AutoSeller.Project.vehicle.app.Dto.MultimediaDto.VideoDto;

public interface UpdateMediaUseCase {
    void updateMedia(UUID vehicleId, List<PhotoDto> photo, VideoDto video);
}
