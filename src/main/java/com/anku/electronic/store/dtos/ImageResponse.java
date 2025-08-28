package com.anku.electronic.store.dtos;

import lombok.*;
import org.springframework.http.HttpStatus;

//Custom Message for ResponseEntity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ImageResponse {

        private String imageName;
        private String message;
        private boolean success;
        private HttpStatus status;

}
