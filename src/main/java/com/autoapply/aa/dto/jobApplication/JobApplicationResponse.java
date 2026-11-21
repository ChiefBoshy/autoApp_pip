

package com.autoapply.aa.dto.jobApplication;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobApplicationResponse {

    private Long id;
    private String company;
    private String position;
    private String status;
    private LocalDate applicationDate;
    private LocalDateTime createdAt;
}
