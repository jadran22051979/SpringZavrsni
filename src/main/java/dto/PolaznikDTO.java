package dto;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PolaznikDTO {
    @NotBlank(message = "Ime je obavezno")
    private String ime;

    @NotBlank(message = "Email je obavezan")
    private String prezime;
}
