package com.AutoSeller.Project.vehicle.app.Service.UpdatesDataServices;

import java.math.BigDecimal;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.vehicle.app.Dto.VehicleInfoDto.VehicleInfoDto;
import com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase.UpdateVehicleInfoUseCase;
import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort;
import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.*;

@Service
public class UpdateVehicleInfoService implements UpdateVehicleInfoUseCase {

    private final VehicleRepositoryPort vehicleRepository;

    public UpdateVehicleInfoService(VehicleRepositoryPort vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    @Transactional
    public void updateVehicleInfo(UUID id, VehicleInfoDto vehicleDto) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Vehicle not found with id: " + id));

        VehicleInfo current = vehicle.getVehicleInfo();

        VehicleInfo updated = new VehicleInfo(
           
            (vehicleDto.brand() != null && !vehicleDto.brand().isBlank()) 
                ? BrandEnum.valueOf(vehicleDto.brand().toUpperCase()) : current.brand(),

            
            (vehicleDto.model() != null && !vehicleDto.model().isBlank()) 
                ? new Model(vehicleDto.model()) : current.model(),

            
            vehicleDto.yearManufacture() != 0 
                ? new YearOfManufacture(vehicleDto.yearManufacture()) : current.yearManufacture(),

            
            (vehicleDto.price() != null && vehicleDto.price().compareTo(BigDecimal.ZERO) != 0) 
                ? new Price(vehicleDto.price()) : current.price(),

           
            vehicleDto.bodyType() != null ? vehicleDto.bodyType() : current.bodyType(),

            (vehicleDto.licensePlate() != null && !vehicleDto.licensePlate().isBlank()) 
                ? new LicensePlate(vehicleDto.licensePlate()) : current.licensePlate()
        );

        
        vehicle.updateVehicleInfo(updated);
        vehicleRepository.saveVehicle(vehicle);
    }
}