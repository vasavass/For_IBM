package dto;

import lombok.Getter;
import lombok.Setter;
import model.*;

@Getter
@Setter
public class TicketResponseDTO {
    private Long id;
    private String title;
    private String summary;
    private Category category;
    private Priority priority;
    private Long commentId;
}
