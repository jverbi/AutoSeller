package com.AutoSeller.Project.vehicle.app.Service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.vehicle.app.InputPort.DeleteVehicleUseCase;
import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort;

@Service
public class DeleteVehicleService implements DeleteVehicleUseCase {

    private final VehicleRepositoryPort repository;

    public DeleteVehicleService(VehicleRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void deleteVehicle(UUID id) {
        if (!repository.existById(id)) {
            throw new DataNotFoundException("Vehicle not found for deletion with ID: " + id);
        }
        repository.deleteById(id);
    }
}