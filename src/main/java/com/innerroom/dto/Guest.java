package com.innerroom.dto;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Guest {
    private String name;
    private String email;

    private RSVPStatus rsvpStatus;
}
