package org.cfs.bms.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    private Long id;
    private String name;
    private  String email;
    private  String phoneNumber;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)  // accepted in requests, never sent back
    private String password;
}
