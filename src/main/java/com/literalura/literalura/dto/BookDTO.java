package com.literalura.literalura.dto;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import java.util.Map;

public record BookDTO(long id,
                      String title,
                      List<AuthorDTO> authors,
                      List<String> summaries,
                      JsonNode editors,
                      List<String> translators,
                      List<String> subjects,
                      List<String> bookshelves,
                      List<String> languages,
                      boolean copyright,
                      String media_type,
                      Map<String, String> formats,
                      int download_count) {

}
