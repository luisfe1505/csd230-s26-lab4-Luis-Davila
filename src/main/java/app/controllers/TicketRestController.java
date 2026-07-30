package app.controllers;

import app.entities.TicketEntity;
import app.repositories.TicketEntityRepository;
import app.exceptions.ResourceNotFoundException;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@CrossOrigin
@Tag(name = "Ticket Operations", description = "Endpoints for managing tickets")
public class TicketRestController {

    @Autowired
    private TicketEntityRepository ticketEntityRepository;

    @GetMapping
    @Operation(summary = "Get a list of all tickets")
    @ApiResponse(responseCode = "200", description = "Success")
    public List<TicketEntity> getAllTickets() {
        return ticketEntityRepository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a specific ticket by ID")
    @ApiResponse(responseCode = "200", description = "Ticket found")
    @ApiResponse(responseCode = "404", description = "Ticket not found")
    public TicketEntity getTicketById(@PathVariable Long id) {
        return ticketEntityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with ID: " + id));
    }

    @PostMapping
    @Operation(summary = "Create a new ticket")
    @ApiResponse(responseCode = "200", description = "Ticket created")
    public TicketEntity createTicket(@RequestBody TicketEntity newTicket) {
        newTicket.setId(null);
        return ticketEntityRepository.save(newTicket);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing ticket or create a new one (Upsert)")
    public TicketEntity updateTicket(@PathVariable Long id, @RequestBody TicketEntity updatedTicket) {
        return ticketEntityRepository.findById(id)
                .map(existingTicket -> {
                    // Updating fields using your specific getters and setters
                    existingTicket.setDescription(updatedTicket.getDescription());
                    existingTicket.setPrice(updatedTicket.getPrice());

                    return ticketEntityRepository.save(existingTicket);
                })
                .orElseGet(() -> {
                    updatedTicket.setId(id);
                    return ticketEntityRepository.save(updatedTicket);
                });
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a ticket by ID")
    public void deleteTicket(@PathVariable Long id) {
        if (!ticketEntityRepository.existsById(id)) {
            throw new ResourceNotFoundException("Cannot delete. Ticket not found with ID: " + id);
        }
        ticketEntityRepository.deleteById(id);
    }
}