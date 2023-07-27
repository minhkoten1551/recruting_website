
//package com.internship.jobportal.dto;
//
//import java.io.Serializable;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//public class StatusDto implements Serializable {
//    private Long id;
//    private StatusDto status;
//
//}
//

package com.internship.jobportal.dto;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StatusDto implements Serializable {
    private Long id;
    private String status;

}
