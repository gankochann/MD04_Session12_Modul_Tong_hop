package ra.com.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.NotBlank;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class CustomerLoginDto {
    @NotBlank(message = "vui long khong de trong")
    private String email;

    @NotBlank(message = "vui long khong de trong")
    private String password;
}
