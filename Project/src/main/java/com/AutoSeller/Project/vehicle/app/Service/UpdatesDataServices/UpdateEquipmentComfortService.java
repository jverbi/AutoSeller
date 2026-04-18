package com.AutoSeller.Project.vehicle.app.Service.UpdatesDataServices;

import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort.*;
import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort;
import com.AutoSeller.Project.vehicle.app.Dto.EquipmentComfortDto.EquipmentComfortDto;
import com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase.UpdateEquipmentUseCase;
import com.AutoSeller.Project.vehicle.domain.Vehicle;

@Service
public class UpdateEquipmentComfortService implements UpdateEquipmentUseCase {

    private final VehicleRepositoryPort vehicleRepository;

    public UpdateEquipmentComfortService(VehicleRepositoryPort vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    @Transactional
    public void updateEquipment(UUID id, EquipmentComfortDto vehicleDto) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Vehicle not found with id: " + id));
        
        EquipmentComfort old = vehicle.getEquipment();

        
        EquipmentComfort updated = new EquipmentComfort(
               
                (vehicleDto.color() != null && !vehicleDto.color().isBlank()) 
                    ? vehicleDto.color() : old.color(),
                
                vehicleDto.upholstery() != null 
                    ? vehicleDto.upholstery() : old.upholstery(),
                
                vehicleDto.doorNumber() != null 
                    ? vehicleDto.doorNumber() : old.door(),
                
                vehicleDto.numberPlaces() != null 
                    ? vehicleDto.numberPlaces() : old.places(),
                
                (vehicleDto.extras() != null && !vehicleDto.extras().isEmpty()) 
                    ? vehicleDto.extras() : old.extra()
        );

        vehicle.updateEquipment(updated);
        vehicleRepository.saveVehicle(vehicle);
    }
}
