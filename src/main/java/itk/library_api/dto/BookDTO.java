package itk.library_api.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BookDTO {
    private Long id;
    private String title;
    private LocalDate publicationDate;
    private Integer pages;
    private Long authorId;
    private String authorName;
}