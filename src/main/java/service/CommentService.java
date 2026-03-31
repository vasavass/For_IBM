package service;

import dto.CommentRequestDTO;
import dto.CommentResponseDTO;
import dto.ai.AiTicketResultDTO;
import lombok.RequiredArgsConstructor;
import model.Comment;
import model.CommentRepository;
import model.Ticket;
import model.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final HuggingFaceAiService  huggingFaceAiService;
    private final TicketRepository  ticketRepository;
    public CommentResponseDTO createComment(CommentRequestDTO commentRequestDTO) {
        Comment comment = new Comment();
        comment.setText(commentRequestDTO.getText());
        Comment saved = commentRepository.save(comment);

        AiTicketResultDTO aiResult = huggingFaceAiService.analyzeComment(saved.getText());
        if (aiResult.isTicket()){
            Ticket ticket = new Ticket();
            ticket.setTitle(aiResult.getTitle());
            ticket.setSummary(aiResult.getSummary());
            ticket.setCategory(aiResult.getCategory());
            ticket.setPriority(aiResult.getPriority());
            ticket.setComment(saved);
            ticketRepository.save(ticket);

        }

        return mapToResponse(saved);
    }
    private CommentResponseDTO mapToResponse(Comment entity) {
        CommentResponseDTO dto = new CommentResponseDTO();
        dto.setId(entity.getId());
        dto.setText(entity.getText());
        dto.setCreatedAt(entity.getCreatedAt());
        return dto;
    }
    public List<CommentResponseDTO> getAllComments() {
        return commentRepository.findAll().stream().map(this::mapToResponse).toList();
    }
}
