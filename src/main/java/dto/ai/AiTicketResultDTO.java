package dto.ai;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import model.Category;
import model.Priority;
import com.fasterxml.jackson.annotation.JsonProperty;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AiTicketResultDTO {
    @JsonProperty("isTicket")
    private boolean isTicket;
    private String title;
    private Category  category;
    private Priority priority;
    private String summary;
}
