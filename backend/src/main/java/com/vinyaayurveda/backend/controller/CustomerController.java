package com.vinyaayurveda.backend.controller;

import com.vinyaayurveda.backend.model.Customer;
import com.vinyaayurveda.backend.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "*")
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        return customerRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        String email = customer.getEmail() != null ? customer.getEmail().trim().toLowerCase() : "";
        String fullName = customer.getFullName() != null ? customer.getFullName().trim() : null;
        String phone = customer.getPhone() != null ? customer.getPhone().trim() : null;
        String message = customer.getMessage() != null ? customer.getMessage().trim() : null;

        if (!email.isBlank()) {
            Optional<Customer> existingOpt = customerRepository.findByEmail(email);
            if (existingOpt.isPresent()) {
                Customer existing = existingOpt.get();
                if (fullName != null && !fullName.isBlank()
                        && (existing.getFullName() == null || existing.getFullName().isBlank())) {
                    existing.setFullName(fullName);
                }
                if (phone != null && !phone.isBlank()) {
                    existing.setPhone(phone);
                }
                if (message != null && !message.isBlank()) {
                    existing.setMessage(message);
                }
                Customer updated = customerRepository.save(existing);
                updated.setPassword(null);
                return ResponseEntity.ok(updated);
            }
            customer.setEmail(email);
        }

        customer.setFullName(fullName);
        customer.setPhone(phone);
        customer.setMessage(message);
        Customer savedCustomer = customerRepository.save(customer);
        savedCustomer.setPassword(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCustomer);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Customer input) {
        if (input.getEmail() == null || input.getEmail().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email is required"));
        }
        String email = input.getEmail().trim().toLowerCase();
        if (customerRepository.findByEmail(email).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "Email already registered"));
        }
        input.setEmail(email);
        Customer saved = customerRepository.save(input);
        saved.setPassword(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.getOrDefault("email", "").trim().toLowerCase();
        String password = credentials.getOrDefault("password", "");

        Optional<Customer> found = customerRepository.findByEmail(email);
        if (found.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Account not found"));
        }

        Customer customer = found.get();
        if (customer.getPassword() == null || customer.getPassword().isBlank()
                || !customer.getPassword().equals(password)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid credentials"));
        }

        customer.setPassword(null);
        return ResponseEntity.ok(customer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        if (!customerRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        customerRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
