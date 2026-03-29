package dto;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;

@Getter
@Setter
public class CommentRequestDTO {
    @NotBlank
    @Size(max = 500)
    private  String text;

}
