package app.controllers;

import app.entities.ElectronicEntity;
import app.repositories.ElectronicEntityRepository;
import app.exceptions.ResourceNotFoundException;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/electronics")
@CrossOrigin // Prevents CORS issues as required
@Tag(name = "Electronic Niche Operations", description = "Endpoints for managing the Electronics hierarchy (Laptops and Phones)")
public class ElectronicRestController {

    @Autowired
    private ElectronicEntityRepository electronicEntityRepository;

    @GetMapping
    @Operation(summary = "Get a list of all electronics (including Laptops and Phones)")
    @ApiResponse(responseCode = "200", description = "Success")
    public List<ElectronicEntity> getAllElectronics() {
        // Thanks to inheritance, this will return both laptops and phones[cite: 2]
        return electronicEntityRepository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a specific electronic item by ID")
    @ApiResponse(responseCode = "200", description = "Item found")
    @ApiResponse(responseCode = "404", description = "Item not found")
    public ElectronicEntity getElectronicById(@PathVariable Long id) {
        return electronicEntityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Electronic item not found with ID: " + id));
    }

    @PostMapping
    @Operation(summary = "Create a new electronic item (Laptop or Phone)")
    @ApiResponse(responseCode = "200", description = "Item created")
    public ElectronicEntity createElectronic(@RequestBody ElectronicEntity newElectronic) {
        newElectronic.setId(null);
        return electronicEntityRepository.save(newElectronic);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing electronic item or create a new one (Upsert)")
    public ElectronicEntity updateElectronic(@PathVariable Long id, @RequestBody ElectronicEntity updatedElectronic) {
        return electronicEntityRepository.findById(id)
                .map(existingElectronic -> {
                    // IMPORTANT: Add your actual entity fields here to update them.
                    // Example: existingElectronic.setBrand(updatedElectronic.getBrand());
                    // Example: existingElectronic.setPrice(updatedElectronic.getPrice());

                    return electronicEntityRepository.save(existingElectronic);
                })
                .orElseGet(() -> {
                    updatedElectronic.setId(id);
                    return electronicEntityRepository.save(updatedElectronic);
                });
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an electronic item by ID")
    public void deleteElectronic(@PathVariable Long id) {
        if (!electronicEntityRepository.existsById(id)) {
            throw new ResourceNotFoundException("Cannot delete. Electronic item not found with ID: " + id);
        }
        electronicEntityRepository.deleteById(id);
    }
}