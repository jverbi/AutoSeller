package com.AutoSeller.Project.vehicle.infrastructure.adacter.Mapper;

import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.*;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.*;
import com.AutoSeller.Project.vehicle.domain.Multimedia.*;
import com.AutoSeller.Project.vehicle.domain.Location.*;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.*;
import com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort.DoorNumberEnum;
import com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort.EquipmentComfort;
import com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort.ExtraEnum;
import com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort.NumberPlacesEnum;
import com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort.UpholsteryEnum;
import com.AutoSeller.Project.vehicle.domain.BusinessAttributes.*;
import com.AutoSeller.Project.vehicle.infrastructure.Entity.VehicleEntity;
import com.AutoSeller.Project.vehicle.infrastructure.Entity.PhotoEmbeddable;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;
import java.util.List;

@Component
public class VehiclePersistenceMapper {

    public VehicleEntity toEntity(Vehicle domain) {
        if (domain == null) return null;

        VehicleEntity entity = new VehicleEntity();
        entity.setId(domain.getVehicleId());
        
        entity.setBrand(domain.getVehicleInfo().brand().name());
        entity.setModel(domain.getVehicleInfo().model().model()); 
        entity.setYearManufacture(domain.getVehicleInfo().yearManufacture().yearManufacture());
        entity.setPrice(domain.getVehicleInfo().price().price());
        entity.setBodyType(domain.getVehicleInfo().bodyType());
        entity.setLicensePlate(domain.getVehicleInfo().licensePlate().licensePlate());

        entity.setMileage(domain.getSpecification().mileage().mileage());
        entity.setFuelType(domain.getSpecification().fuelType().name());
        entity.setTransmission(domain.getSpecification().transmission().name());
        entity.setPower(domain.getSpecification().power().cv()); 
        entity.setDisplacementCC(domain.getSpecification().displacement().cc());
        entity.setDisplacementL(domain.getSpecification().displacement().liter());
        entity.setTraction(domain.getSpecification().traction().name());
        entity.setMotorType(domain.getSpecification().motorType().name());

        entity.setProvince(domain.getLocation().province());
        entity.setCity(domain.getLocation().city());
        entity.setZipCode(domain.getLocation().zipCode());

        entity.setVehicleCondition(domain.getConditionsVehicle().condition());
        entity.setOwnerNumber(domain.getConditionsVehicle().ownerNumber());
        entity.setMaintenanceBook(domain.getConditionsVehicle().maintenanceBook());
        entity.setMonth(domain.getConditionsVehicle().lastITV().month()); 
        entity.setYear(domain.getConditionsVehicle().lastITV().year());
        entity.setEnvironmentalLabel(domain.getConditionsVehicle().environmentalLabel());

        entity.setColor(domain.getEquipment().color());
        entity.setUpholstery(domain.getEquipment().upholstery().name());
        entity.setDoorNumber(domain.getEquipment().door().name());
        entity.setPlacesNumber(domain.getEquipment().places().name());
        entity.setExtras(domain.getEquipment().extra().stream()
                .map(Enum::name)
                .collect(Collectors.toSet()));

        List<PhotoEmbeddable> photoEntities = new java.util.ArrayList<>();
        for (Photo p : domain.getPhoto()) {
            photoEntities.add(new PhotoEmbeddable(p.url(), p.isCover(), p.order()));
        }
        
        entity.setVideoUrl(domain.getVideo() != null ? domain.getVideo().url() : null);

        entity.setSellerId(domain.getBusinessAttributes().sellerId());
        entity.setPublishedDate(domain.getBusinessAttributes().date().value()); 
        entity.setAdStatus(domain.getBusinessAttributes().status());
        
        return entity;
    }

    public Vehicle toDomain(VehicleEntity entity) {
        if (entity == null) return null;

        return new Vehicle(
            entity.getId(),
            new VehicleInfo(
                BrandEnum.valueOf(entity.getBrand()),
                new Model(entity.getModel()),
                new YearOfManufacture(entity.getYearManufacture()),
                new Price(entity.getPrice()),
                entity.getBodyType(),
                new LicensePlate(entity.getLicensePlate())
            ),
            new TechnicalSpecifications(
                new Mileage(entity.getMileage()),
                FuelTypeEnum.valueOf(entity.getFuelType()),
                TransmissionEnum.valueOf(entity.getTransmission()),
                new Power(entity.getPower(),0),
                new EngineDisplacement(entity.getDisplacementCC(), 0.0),
                TractionEnum.valueOf(entity.getTraction()),
                MotorTypeEnum.valueOf(entity.getMotorType())
            ),
            new ConditionsVehicle(
                entity.getVehicleCondition(),
                entity.getOwnerNumber(),
                entity.getMaintenanceBook(),
                new LastITV(entity.getMonth(), entity.getYear()), 
                entity.getEnvironmentalLabel()
            ),
            new EquipmentComfort(
                entity.getColor(),
                UpholsteryEnum.valueOf(entity.getUpholstery()),
                DoorNumberEnum.valueOf(entity.getDoorNumber()),
                NumberPlacesEnum.valueOf(entity.getPlacesNumber()),
                entity.getExtras().stream()
                    .map(ExtraEnum::valueOf)
                    .collect(Collectors.toSet())
            ),
            entity.getPhotos().stream()
                .map(p -> new Photo(p.getUrl(), p.isCover(), p.getPhotoOrder()))
                .collect(Collectors.toList()),
            entity.getVideoUrl() != null ? new Video(entity.getVideoUrl()) : null,
            new Location(
                entity.getProvince(),
                entity.getCity(),
                entity.getZipCode()
            ),
            new BusinessAttributes(
                entity.getSellerId(),
                new PublicationDate(entity.getPublishedDate()),
                entity.getAdStatus()
            )
        );
    }
}