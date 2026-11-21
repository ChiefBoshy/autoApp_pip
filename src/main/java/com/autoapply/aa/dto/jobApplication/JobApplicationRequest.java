
package com.autoapply.aa.dto.jobApplication;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobApplicationRequest {

    private String company;
    private String position;
    private String status;
}
