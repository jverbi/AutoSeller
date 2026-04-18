package com.AutoSeller.Project.vehicle.infrastructure.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import com.AutoSeller.Project.user.valueObject.Address.Province;
import com.AutoSeller.Project.vehicle.domain.BusinessAttributes.AdStatusEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.ConditionEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.MaintenanceBookEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.OwnerNumberEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.EnvironmentalLabelEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.BodyTypeEnum;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "vehicles")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleEntity {

    @Id
    @Column(name = "vehicle_id", nullable = false, unique = true, updatable = false)
    private UUID id;

    // VehicleInfo 
    @Column(name = "brand", nullable = false)
    private String brand;

    @Column(name = "model")
    private String model;

    @Column(name = "year_manufacture")
    private int yearManufacture;

    @Column(name = "price")
    private BigDecimal price;

    @Column(name = "body_type")
    @Enumerated(EnumType.STRING)
    private BodyTypeEnum bodyType;

    @Column(name = "license_plate", nullable = false, unique = true)
    private String licensePlate;

    // TechnicalSpecifications 
    @Column(name = "mileage")
    private int mileage;

    @Column(name = "fuel_type")
    private String fuelType; 

    @Column(name = "transmission")
    private String transmission;

    @Column(name = "power")
    private int power;

    @Column(name = "displacement_CC")
    private int displacementCC;

    @Column(name="displacement_Liter")
    private double displacementL;

    @Column(name = "traction")
    private String traction;

    @Column(name = "motor_type")
    private String motorType;

    // Location 
    @Column(name = "province")
    @Enumerated(EnumType.STRING)
    private Province province;

    @Column(name = "city")
    private String city;

    @Column(name = "zip_code", nullable = false)
    private String zipCode;

    // Conditions 
    @Column(name = "vehicle_condition")
    @Enumerated(EnumType.STRING)
    private ConditionEnum vehicleCondition;

    @Column(name = "owner_number")
    @Enumerated(EnumType.STRING)
    private OwnerNumberEnum ownerNumber;

    @Column(name = "maintenance_book")
    @Enumerated(EnumType.STRING)
    private MaintenanceBookEnum maintenanceBook;

    @Column(name = "last_itv_month")
    private int month;
    @Column(name = "last_itv_year")
    private int year;

    @Column(name = "environmental_label")
    @Enumerated(EnumType.STRING)
    private EnvironmentalLabelEnum environmentalLabel;

    // EquipmentComfort 
    @Column(name = "color")
    private String color;

    @Column(name = "upholstery")
    private String upholstery;

    @Column(name = "door_number")
    private String doorNumber;

    @Column(name = "places_number")
    private String placesNumber;

    @ElementCollection
    @CollectionTable(name = "vehicle_extras", joinColumns = @JoinColumn(name = "vehicle_id"))
    @Column(name = "extra_name")
    private Set<String> extras;

    // Multimedia
    @ElementCollection
    @CollectionTable(name = "vehicle_photos", joinColumns = @JoinColumn(name = "vehicle_id"))
    private List<PhotoEmbeddable> photos;

    @Column(name = "video_url")
    private String videoUrl;

    // BusinessAttributes 
    @Column(name = "seller_id", nullable = false, updatable = false)
    private UUID sellerId;

    @Column(name = "published_date", nullable = false, updatable = false)
    private LocalDateTime publishedDate;

    @Column(name = "ad_status")
    @Enumerated(EnumType.STRING)
    private AdStatusEnum adStatus;
}


