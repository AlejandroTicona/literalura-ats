package dto;

import java.util.List;

public record BookDTO(String title,
                      List<AuthorDTO> authors,
                      List<String> languages,
                      Integer download_count) {

}
