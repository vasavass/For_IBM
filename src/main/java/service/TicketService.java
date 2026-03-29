package service;


import dto.CommentResponseDTO;
import dto.TicketResponseDTO;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import model.Comment;
import model.Ticket;
import model.TicketRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    public List<TicketResponseDTO> getAllTickets() {
        return ticketRepository.findAll().stream().map(this :: mapToResponse).toList();
    }

    private TicketResponseDTO mapToResponse(Ticket ticket) {
        TicketResponseDTO dto = new TicketResponseDTO();
        dto.setId(ticket.getId());
        dto.setTitle(ticket.getTitle());
        dto.setSummary(ticket.getSummary());
        dto.setCategory(ticket.getCategory());
        dto.setPriority(ticket.getPriority());
        dto.setCommentId(ticket.getComment() != null ? ticket.getComment().getId() : null);
        return dto;
    }

    public TicketResponseDTO getTicketById(Long id) {
        Ticket ticket = ticketRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket Not Found")
        );
        return mapToResponse(ticket);
    }
}
