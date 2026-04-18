package com.AutoSeller.Project.user.seller.infrastructure.Entity;

import java.math.BigDecimal;
import java.util.UUID;

import com.AutoSeller.Project.user.valueObject.Status;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TypeSeller;
import com.AutoSeller.Project.user.valueObject.IdentificationTypeEnum;
import com.AutoSeller.Project.user.valueObject.Address.Province;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "sellers")
@NoArgsConstructor
@Getter
@Setter
public class SellerEntity {
    @Id
    @Column(name = "seller_id", nullable = false, unique = true, updatable = false)
    private UUID sellerId;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_seller", nullable = false)
    private TypeSeller typeSeller;

    @Column(name = "company_name", nullable = true)
    private String companyName;

    @Column(name = "tax_id", nullable = true)
    private String taxId;
    @Column(name = "type_company", nullable = true)
    private String typeCompany;

    @Enumerated(EnumType.STRING)
    @Column(name = "id_type", nullable = false)
    private IdentificationTypeEnum typeIdentification;
    @Column(name = "number_identification", nullable = false)
    private String numberIdentification;
    
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "last_name", nullable = false)
    private String lastName;
    @Column(name = "email", nullable = false, unique = true)
    private String email;
    @Column(name = "phone_number", nullable = false)
    private String phoneNumber;
    
    //Datos de dirección
    @Enumerated(EnumType.STRING)
    @Column(name = "province", nullable = false)
    private Province province;
    @Column(name = "city", nullable = false)
    private String city;
    @Column(name = "zip_code", nullable = false, length = 10)
    private String zipCode;
    @Column(name = "street", nullable = false)
    private String street;
    @Column(name= "number_street", nullable = false)
    private String numberStreet;
    @Column(name = "flat", nullable = false)
    private int flat;
    @Column(name = "door", nullable = false)
    private String door;

    @Column(name = "password", nullable = false, length = 100)
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status;

    // Suma acumulada de puntos (no el promedio) para poder recalcular la media correctamente
    @Column(name = "total_points", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPoints;
    @Column(name = "number_of_ratings", nullable = false)
    private int numberOfRatings;
}