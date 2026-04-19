package itk.library_api.dto;

import itk.library_api.model.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public BookDTO toDTO(Book book) {
        BookDTO dto = new BookDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setPublicationDate(book.getPublicationDate());
        dto.setPages(book.getPages());
        dto.setAuthorId(book.getAuthor().getId());
        dto.setAuthorName(
                book.getAuthor().getFirstName() + " " + book.getAuthor().getLastName()
        );
        return dto;
    }
}