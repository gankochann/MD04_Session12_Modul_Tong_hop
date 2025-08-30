package ra.com.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.NotBlank;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.validation.constraints.Pattern;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class CustomerDto {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "khong de trong ten")
    private String customerName;

    @NotBlank(message = "khong de trong email")
    private String email;

    @NotBlank(message = "khong de trong password")
    private String password;

    @NotBlank(message = "khong de trong sdt")
    @Pattern(regexp = "(03|05|06|09)[0-9]{8}")
    private String phone;
}
