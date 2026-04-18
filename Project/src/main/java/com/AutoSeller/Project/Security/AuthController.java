package com.AutoSeller.Project.Security;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auto_seller/V1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final CustomerRepositoryPort customerRepository;
    private final SellerRepositoryPort sellerRepository;
    private final PasswordHasher passwordHasher;
    private final JwtService jwtService;

    public record LoginRequest(
        @NotBlank @Email String email,
        @NotBlank String password
    ) {}

    public record LoginResponse(String token, String role, String id) {}

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {

        var customer = customerRepository.findByEmail(request.email());
        if (customer.isPresent()) {
            return authenticate(customer.get(), request.password());
        }

        var seller = sellerRepository.findByEmail(request.email());
        if (seller.isPresent()) {
            return authenticate(seller.get(), request.password());
        }

        throw new BadCredentialsException("Invalid email or password");
    }

    private ResponseEntity<LoginResponse> authenticate(Customer customer, String rawPassword) {
        if (!passwordHasher.matches(rawPassword, customer.getPassword().password())) {
            throw new BadCredentialsException("Invalid email or password");
        }
        String token = jwtService.generateToken(customer.getCustomerId(), customer.getEmail().email(), "CUSTOMER");
        return ResponseEntity.ok(new LoginResponse(token, "CUSTOMER", customer.getCustomerId().toString()));
    }

    private ResponseEntity<LoginResponse> authenticate(Seller seller, String rawPassword) {
        if (!passwordHasher.matches(rawPassword, seller.getPassword().password())) {
            throw new BadCredentialsException("Invalid email or password");
        }
        String token = jwtService.generateToken(seller.getSellerId(), seller.getEmail().email(), "SELLER");
        return ResponseEntity.ok(new LoginResponse(token, "SELLER", seller.getSellerId().toString()));
    }
}
