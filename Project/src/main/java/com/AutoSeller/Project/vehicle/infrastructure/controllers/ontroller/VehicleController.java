package com.AutoSeller.Project.vehicle.infrastructure.controllers.ontroller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.vehicle.app.Dto.BusinessAttributesDto.BusinessAttributesDto;
import com.AutoSeller.Project.vehicle.app.Dto.ConditionsVehicleDto.ConditionsVehicleDto;
import com.AutoSeller.Project.vehicle.app.Dto.EquipmentComfortDto.EquipmentComfortDto;
import com.AutoSeller.Project.vehicle.app.Dto.LocationDto.LocationDto;
import com.AutoSeller.Project.vehicle.app.Dto.MultimediaDto.PhotoDto;
import com.AutoSeller.Project.vehicle.app.Dto.MultimediaDto.VideoDto;
import com.AutoSeller.Project.vehicle.app.Dto.RegisterNewVehicleDto;
import com.AutoSeller.Project.vehicle.app.Dto.TechnicalSpecification.TechnicalSpecificationDto;
import com.AutoSeller.Project.vehicle.app.Dto.VehicleInfoDto.VehicleInfoDto;
import com.AutoSeller.Project.vehicle.app.InputPort.DeleteVehicleUseCase;
import com.AutoSeller.Project.vehicle.app.InputPort.RegisterNewVehicle;
import com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase.GetVehicleUseCase;
import com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase.SearchConditionsUseCase;
import com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase.SearchGeneralInfoUseCase;
import com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase.SearchLocationAndStyleUseCase;
import com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase.SearchTechnicalSpecsUseCase;
import com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase.*;
import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.BusinessAttributes.AdStatusEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.ConditionEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.EnvironmentalLabelEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.MaintenanceBookEnum;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.FuelTypeEnum;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.TractionEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.BodyTypeEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.BrandEnum;
import com.AutoSeller.Project.vehicle.infrastructure.controllers.dto.VehicleResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auto_seller/V1/vehicle")
@RequiredArgsConstructor
public class VehicleController {

    private final RegisterNewVehicle registerNewVehicle;
    private final DeleteVehicleUseCase deleteVehicle;
    private final GetVehicleUseCase getVehicle;
    private final SearchGeneralInfoUseCase searchGeneralInfo;
    private final SearchTechnicalSpecsUseCase searchTechnicalSpecs;
    private final SearchConditionsUseCase searchConditions;
    private final SearchLocationAndStyleUseCase searchLocationAndStyle;
    private final UpdateVehicleInfoUseCase updateVehicleInfo;
    private final UpdateSpecificationsUseCase updateSpecifications;
    private final UpdateConditionsUseCase updateConditions;
    private final UpdateEquipmentUseCase updateEquipment;
    private final UpdateMediaUseCase updateMedia;
    private final UpdateLocationUseCase updateLocation;
    private final UpdateBusinessAttributesUseCase updateBusinessAttributes;

    @PostMapping
    public ResponseEntity<Void> register(@Valid @RequestBody RegisterNewVehicleDto dto) {
        registerNewVehicle.registerVehicle(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{vehicleId}")
    public ResponseEntity<VehicleResponse> getById(@PathVariable UUID vehicleId) {
        Vehicle vehicle = getVehicle.byId(vehicleId)
                .orElseThrow(() -> new DataNotFoundException("Vehicle not found with id: " + vehicleId));
        return ResponseEntity.ok(VehicleResponse.from(vehicle));
    }

    @DeleteMapping("/{vehicleId}")
    public ResponseEntity<Void> delete(@PathVariable UUID vehicleId) {
        deleteVehicle.deleteVehicle(vehicleId);
        return ResponseEntity.noContent().build();
    }

    // ── Búsquedas generales ──────────────────────────────────────────────────

    @GetMapping("/search/brand/{brand}")
    public ResponseEntity<Page<VehicleResponse>> byBrand(
            @PathVariable String brand,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(
            searchGeneralInfo.byBrand(BrandEnum.valueOf(brand.toUpperCase()), pageable).map(VehicleResponse::from));
    }

    @GetMapping("/search/price")
    public ResponseEntity<Page<VehicleResponse>> byPrice(
            @RequestParam BigDecimal min, @RequestParam BigDecimal max,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(searchGeneralInfo.byPriceRange(min, max, pageable).map(VehicleResponse::from));
    }

    @GetMapping("/search/year")
    public ResponseEntity<Page<VehicleResponse>> byYear(
            @RequestParam Integer from, @RequestParam Integer to,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(searchGeneralInfo.byYearRange(from, to, pageable).map(VehicleResponse::from));
    }

    @GetMapping("/search/body-type/{bodyType}")
    public ResponseEntity<Page<VehicleResponse>> byBodyType(
            @PathVariable BodyTypeEnum bodyType,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(searchGeneralInfo.byBodyType(bodyType, pageable).map(VehicleResponse::from));
    }

    // ── Búsquedas técnicas ───────────────────────────────────────────────────

    @GetMapping("/search/fuel/{fuelType}")
    public ResponseEntity<Page<VehicleResponse>> byFuel(
            @PathVariable FuelTypeEnum fuelType,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(searchTechnicalSpecs.byFuelType(fuelType, pageable).map(VehicleResponse::from));
    }

    @GetMapping("/search/traction/{traction}")
    public ResponseEntity<Page<VehicleResponse>> byTraction(
            @PathVariable TractionEnum traction,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(searchTechnicalSpecs.byTraction(traction, pageable).map(VehicleResponse::from));
    }

    // ── Búsquedas por condición ───────────────────────────────────────────────

    @GetMapping("/search/condition/{condition}")
    public ResponseEntity<Page<VehicleResponse>> byCondition(
            @PathVariable ConditionEnum condition,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(searchConditions.byCondition(condition, pageable).map(VehicleResponse::from));
    }

    @GetMapping("/search/environmental-label/{label}")
    public ResponseEntity<Page<VehicleResponse>> byEnvironmentalLabel(
            @PathVariable EnvironmentalLabelEnum label,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(searchConditions.byEnvironmentalLabel(label, pageable).map(VehicleResponse::from));
    }

    @GetMapping("/search/maintenance/{maintenanceBook}")
    public ResponseEntity<Page<VehicleResponse>> byMaintenanceBook(
            @PathVariable MaintenanceBookEnum maintenanceBook,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(searchConditions.byMaintenanceBook(maintenanceBook, pageable).map(VehicleResponse::from));
    }

    // ── Búsquedas por ubicación ───────────────────────────────────────────────

    @GetMapping("/search/city/{city}")
    public ResponseEntity<Page<VehicleResponse>> byCity(
            @PathVariable String city,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(searchLocationAndStyle.byCity(city, pageable).map(VehicleResponse::from));
    }

    @GetMapping("/search/color/{color}")
    public ResponseEntity<Page<VehicleResponse>> byColor(
            @PathVariable String color,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(searchLocationAndStyle.byColor(color, pageable).map(VehicleResponse::from));
    }

    // ── Búsquedas de negocio ──────────────────────────────────────────────────

    @GetMapping("/search/status/{status}")
    public ResponseEntity<Page<VehicleResponse>> byStatus(
            @PathVariable AdStatusEnum status,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(getVehicle.byAdStatus(status, pageable).map(VehicleResponse::from));
    }

    @GetMapping("/search/recent")
    public ResponseEntity<Page<VehicleResponse>> recent(
            @RequestParam(defaultValue = "30") int days,
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(
            getVehicle.recentlyPublished(LocalDateTime.now().minusDays(days), pageable).map(VehicleResponse::from));
    }

    // ── Updates ───────────────────────────────────────────────────────────────

    @PatchMapping("/{vehicleId}/info")
    public ResponseEntity<Void> updateInfo(@PathVariable UUID vehicleId, @Valid @RequestBody VehicleInfoDto dto) {
        updateVehicleInfo.updateVehicleInfo(vehicleId, dto);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{vehicleId}/specifications")
    public ResponseEntity<Void> updateSpecifications(@PathVariable UUID vehicleId, @Valid @RequestBody TechnicalSpecificationDto dto) {
        updateSpecifications.updateSpecifications(vehicleId, dto);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{vehicleId}/conditions")
    public ResponseEntity<Void> updateConditions(@PathVariable UUID vehicleId, @Valid @RequestBody ConditionsVehicleDto dto) {
        updateConditions.updateConditions(vehicleId, dto);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{vehicleId}/equipment")
    public ResponseEntity<Void> updateEquipment(@PathVariable UUID vehicleId, @Valid @RequestBody EquipmentComfortDto dto) {
        updateEquipment.updateEquipment(vehicleId, dto);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{vehicleId}/media")
    public ResponseEntity<Void> updateMedia(
            @PathVariable UUID vehicleId,
            @RequestBody List<PhotoDto> photos,
            @RequestParam(required = false) String videoUrl) {
        VideoDto video = videoUrl != null ? new VideoDto(videoUrl) : null;
        updateMedia.updateMedia(vehicleId, photos, video);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{vehicleId}/location")
    public ResponseEntity<Void> updateLocation(@PathVariable UUID vehicleId, @Valid @RequestBody LocationDto dto) {
        updateLocation.updateLocation(vehicleId, dto);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{vehicleId}/business")
    public ResponseEntity<Void> updateBusiness(@PathVariable UUID vehicleId, @Valid @RequestBody BusinessAttributesDto dto) {
        updateBusinessAttributes.updateBusinessAttributes(vehicleId, dto);
        return ResponseEntity.noContent().build();
    }
}
