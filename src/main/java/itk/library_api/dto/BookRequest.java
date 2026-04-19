package itk.library_api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BookRequest {

    @NotBlank(message = "Название книги - обязательно.")
    @Size(max = 200)
    private String title;

    @PastOrPresent(message = "Дата не может быть в будущем.")
    private LocalDate publicationDate;

    @Min(value = 1, message = "Минимум 1 страница.")
    private Integer pages;

    @NotNull(message = "Автор обязателен.")
    private Long authorId;
}