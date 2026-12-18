package com.vinyaayurveda.backend.controller;

import com.vinyaayurveda.backend.model.HairCareProfile;
import com.vinyaayurveda.backend.model.HairProgressRecord;
import com.vinyaayurveda.backend.service.CurrentCustomerService;
import com.vinyaayurveda.backend.service.HairCareService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/haircare")
@CrossOrigin(origins = "*")
public class HairCareApiController {
    private final HairCareService service;
    private final CurrentCustomerService currentCustomer;

    public HairCareApiController(HairCareService service, CurrentCustomerService currentCustomer) {
        this.service = service;
        this.currentCustomer = currentCustomer;
    }

    @GetMapping("/profile")
    public HairCareProfile getProfile() {
        try { return service.getProfile(currentCustomer.currentEmail()); }
        catch (IllegalStateException ex) { throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, ex.getMessage()); }
    }

    @PutMapping("/profile")
    public HairCareProfile saveProfilePut(@RequestBody HairCareProfile input) {
        try { return service.saveProfile(currentCustomer.currentEmail(), input); }
        catch (IllegalStateException ex) { throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, ex.getMessage()); }
    }

    @PostMapping("/profile")
    public HairCareProfile saveProfilePost(@RequestBody HairCareProfile input) {
        try { return service.saveProfile(currentCustomer.currentEmail(), input); }
        catch (IllegalStateException ex) { throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, ex.getMessage()); }
    }

    @GetMapping("/progress")
    public List<HairProgressRecord> getProgress() {
        try { return service.getProgress(currentCustomer.currentEmail()); }
        catch (IllegalStateException ex) { throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, ex.getMessage()); }
    }

    @PostMapping("/progress")
    public HairProgressRecord addProgress(@RequestBody HairProgressRecord input) {
        try { return service.addProgress(currentCustomer.currentEmail(), input); }
        catch (IllegalStateException ex) { throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, ex.getMessage()); }
        catch (IllegalArgumentException ex) { throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage()); }
    }

    @DeleteMapping("/progress/{id}")
    public void deleteProgress(@PathVariable Long id) {
        try { service.deleteProgress(currentCustomer.currentEmail(), id); }
        catch (IllegalStateException ex) { throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, ex.getMessage()); }
        catch (IllegalArgumentException ex) { throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage()); }
    }
}