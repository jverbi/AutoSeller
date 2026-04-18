package com.AutoSeller.Project.vehicle.domain;

import java.util.List;
import java.util.UUID;

import com.AutoSeller.Project.vehicle.domain.BusinessAttributes.BusinessAttributes;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.ConditionsVehicle;
import com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort.EquipmentComfort;
import com.AutoSeller.Project.vehicle.domain.Location.Location;
import com.AutoSeller.Project.vehicle.domain.Multimedia.Photo;
import com.AutoSeller.Project.vehicle.domain.Multimedia.Video;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.TechnicalSpecifications;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.VehicleInfo;

public class Vehicle {
    private UUID vehicleId;
    private VehicleInfo vehicleInfo;
    private TechnicalSpecifications specification;
    private ConditionsVehicle conditionsVehicle;
    private EquipmentComfort equipment;
    private List<Photo> photo;
    private Video video;
    private Location location;
    private BusinessAttributes businessAttributes;

    public Vehicle(
        UUID vehicleId,
        VehicleInfo vehicleInfo,
        TechnicalSpecifications specification,
        ConditionsVehicle conditionsVehicle,
        EquipmentComfort equipment,
        List<Photo> photo,
        Video video,
        Location location,
        BusinessAttributes businessAttributes
    ){
        this.vehicleId = vehicleId;
        this.vehicleInfo = vehicleInfo;
        this.specification = specification;
        this.conditionsVehicle = conditionsVehicle;
        this.equipment = equipment;
        this.photo = photo;
        this.video = video;
        this.location = location;
        this.businessAttributes = businessAttributes;
    }

    //Getter
    public UUID getVehicleId() { return vehicleId; }
    public VehicleInfo getVehicleInfo() { return vehicleInfo; }
    public TechnicalSpecifications getSpecification() { return specification; }
    public ConditionsVehicle getConditionsVehicle() { return conditionsVehicle; }
    public EquipmentComfort getEquipment() { return equipment; }
    public List<Photo> getPhoto() { return photo; }
    public Video getVideo() { return video; }
    public Location getLocation() { return location; }
    public BusinessAttributes getBusinessAttributes() { return businessAttributes; }

    //Update
    public void updateVehicleInfo(VehicleInfo newVehicleInfo){
        this.vehicleInfo = newVehicleInfo;
    }
    public void upTechnicalSpecifications(TechnicalSpecifications newTechnicalSpecifications){
        this.specification = newTechnicalSpecifications;
    }
    public void updateConditions(ConditionsVehicle newConditions) {
        this.conditionsVehicle = newConditions;
    }

    public void updateEquipment(EquipmentComfort newEquipment) {
        this.equipment = newEquipment;
    }

    public void updateMedia(List<Photo> newPhoto, Video newVideo) {
        this.photo = newPhoto;
        this.video = newVideo;
    }

    public void updateLocation(Location newLocation) {
        this.location = newLocation;
    }

    public void updateBusinessData(BusinessAttributes newAttributes) {
        this.businessAttributes = newAttributes;
    }
}
