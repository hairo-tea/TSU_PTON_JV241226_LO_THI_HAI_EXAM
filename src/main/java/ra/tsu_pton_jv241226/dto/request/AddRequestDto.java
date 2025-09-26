package ra.tsu_pton_jv241226.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.Date;

@Data
@Builder
public class AddRequestDto {
    @NotBlank
    private String urbanName;
    @NotNull
    private double planningArea;
    @NotBlank
    private String areaUnit;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;
    @NotNull
    private int planningTime;
    @NotBlank
    private String timeUnit;
    @NotBlank
    private String content;
}
