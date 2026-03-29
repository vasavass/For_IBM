package service;

import dto.CommentRequestDTO;
import dto.CommentResponseDTO;
import lombok.RequiredArgsConstructor;
import model.Comment;
import model.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    public CommentResponseDTO createComment(CommentRequestDTO commentRequestDTO) {
        Comment comment = new Comment();
        comment.setText(commentRequestDTO.getText());
        Comment saved = commentRepository.save(comment);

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
