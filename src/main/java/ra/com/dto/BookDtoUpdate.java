package ra.com.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class BookDtoUpdate {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "vui long khong de trong")
    private String title;

    @NotBlank(message = "vui long khong de trong")
    private String author;

    @NotNull(message = "vui long khong de trong")
    @Min(1)
    private double price;

    @NotNull(message = "vui long khong de trong")
    @DateTimeFormat(pattern = "dd-MM-yyyy")
    private LocalDate publishYear;

    private String oldUrl;

    private MultipartFile image;


}
