package com.AutoSeller.Project.vehicle.app.Service;

import java.util.UUID;
import java.util.List;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.vehicle.app.Dto.RegisterNewVehicleDto;
import com.AutoSeller.Project.vehicle.app.Dto.BusinessAttributesDto.BusinessAttributesDto;
import com.AutoSeller.Project.vehicle.app.Dto.ConditionsVehicleDto.ConditionsVehicleDto;
import com.AutoSeller.Project.vehicle.app.Dto.EquipmentComfortDto.EquipmentComfortDto;
import com.AutoSeller.Project.vehicle.app.Dto.LocationDto.LocationDto;
import com.AutoSeller.Project.vehicle.app.Dto.MultimediaDto.PhotoDto;
import com.AutoSeller.Project.vehicle.app.Dto.MultimediaDto.VideoDto;
import com.AutoSeller.Project.vehicle.app.Dto.TechnicalSpecification.TechnicalSpecificationDto;
import com.AutoSeller.Project.vehicle.app.Dto.VehicleInfoDto.VehicleInfoDto;
import com.AutoSeller.Project.vehicle.app.InputPort.RegisterNewVehicle;


import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.EngineDisplacement;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.Mileage;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.Power;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.TechnicalSpecifications;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.BrandEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.LicensePlate;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.Model;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.Price;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.VehicleInfo;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.YearOfManufacture;
import com.AutoSeller.Project.vehicle.domain.BusinessAttributes.AdStatusEnum;
import com.AutoSeller.Project.vehicle.domain.BusinessAttributes.BusinessAttributes;
import com.AutoSeller.Project.vehicle.domain.BusinessAttributes.PublicationDate;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.ConditionsVehicle;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.LastITV;
import com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort.EquipmentComfort;
import com.AutoSeller.Project.vehicle.domain.Location.Location;
import com.AutoSeller.Project.vehicle.domain.Multimedia.Photo;
import com.AutoSeller.Project.vehicle.domain.Multimedia.Video;


@Service
public class RegisterNewVehicleService implements RegisterNewVehicle {

    private final VehicleRepositoryPort repository;

    public RegisterNewVehicleService(VehicleRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void registerVehicle(RegisterNewVehicleDto dto) {
        
        Vehicle vehicle = new Vehicle(
            UUID.randomUUID(),
            mapVehicleInfo(dto.vehicleInfo()),
            mapSpecifications(dto.specifications()),
            mapConditions(dto.conditions()),
            mapEquipment(dto.equipment()),
            mapPhotos(dto.photos()),
            mapVideo(dto.video()),
            mapLocation(dto.location()),
            mapBusiness(dto.business())
        );

        repository.saveVehicle(vehicle);
    }

    private VehicleInfo mapVehicleInfo(VehicleInfoDto dto) {
        return new VehicleInfo(
            BrandEnum.valueOf(dto.brand().toUpperCase()),
            new Model(dto.model()),
            new YearOfManufacture(dto.yearManufacture()),
            new Price(dto.price()),
            dto.bodyType(), 
            new LicensePlate(dto.licensePlate())
        );
    }

    private TechnicalSpecifications mapSpecifications(TechnicalSpecificationDto dto) {
        return new TechnicalSpecifications(
            new Mileage(dto.mileage()),
            dto.fuelType(),          
            dto.transmission(),      
            new Power(dto.power(), 0.0), 
            new EngineDisplacement(dto.displacement(), 0.0), 
            dto.traction(),          
            dto.motorType()          
        );
    }

    private ConditionsVehicle mapConditions(ConditionsVehicleDto condition) {
        return new ConditionsVehicle(
            condition.condition(),         
            condition.ownerNumber(),       
            condition.maintenanceBook(),  
            new LastITV(condition.month(), condition.year()),
            condition.environmentalLabel() 
        );
    }

    private EquipmentComfort mapEquipment(EquipmentComfortDto equipment) {
        return new EquipmentComfort(
            equipment.color(),
            equipment.upholstery(), 
            equipment.doorNumber(), 
            equipment.numberPlaces(),   
            equipment.extras()
        );
    }

    private List<Photo> mapPhotos(List<PhotoDto> photoDtos) {
        return photoDtos.stream()
            .map(dto -> new Photo(dto.url(), dto.isCover(), dto.order()))
            .collect(Collectors.toList());
    }

    private Video mapVideo(VideoDto video) {
        return video != null ? new Video(video.Url()) : null;
    }

    private Location mapLocation(LocationDto location) {
        return new Location(
            location.province(),
            location.city(),
            location.zipCode()
        );
    }

    private BusinessAttributes mapBusiness(BusinessAttributesDto attributes) {
        return new BusinessAttributes(
            UUID.fromString(attributes.sellerId()),
            new PublicationDate(LocalDateTime.now()), 
            AdStatusEnum.AVAILABLE
        );
    }
}