package com.AutoSeller.Project.vehicle.app.Service.UpdatesDataServices;

import java.util.UUID;


import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.*;
import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort;
import com.AutoSeller.Project.vehicle.app.Dto.ConditionsVehicleDto.ConditionsVehicleDto;
import com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase.UpdateConditionsUseCase;
import com.AutoSeller.Project.vehicle.domain.Vehicle;

public class UpdateConditionsVehicleService implements UpdateConditionsUseCase {

    private final VehicleRepositoryPort vehicleRepository;

    public UpdateConditionsVehicleService(VehicleRepositoryPort vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public void updateConditions(UUID id, ConditionsVehicleDto conditionDto) {

        Vehicle vehicle = vehicleRepository.findById(id).orElseThrow(() -> new DataNotFoundException("Vehicle not found with id: " + id));

        // Obtener el estado actual de las condiciones para comparar
        ConditionsVehicle current = vehicle.getConditionsVehicle();

        ConditionsVehicle updated = new ConditionsVehicle(
            conditionDto.condition() != null ? conditionDto.condition() : current.condition(),
            
            conditionDto.ownerNumber() != null ? conditionDto.ownerNumber() : current.ownerNumber(),
            
            conditionDto.maintenanceBook() != null ? conditionDto.maintenanceBook() : current.maintenanceBook(),
            
            // Lógica para el objeto anidado LastITV
            new LastITV(
                conditionDto.month() != 0 ? conditionDto.month() : current.lastITV().month(),
                conditionDto.year() != 0 ? conditionDto.year() : current.lastITV().year()
            ),
            
            conditionDto.environmentalLabel() != null ? conditionDto.environmentalLabel() : current.environmentalLabel()
        );

        vehicle.updateConditions(updated);
        vehicleRepository.saveVehicle(vehicle);
    }
}

