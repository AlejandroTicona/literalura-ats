package com.literalura.literalura.dto;

import java.util.List;

public record ApiResponseDTO(int count,
                             String next,
                             String previous,
                             List<BookDTO> results) {

}
