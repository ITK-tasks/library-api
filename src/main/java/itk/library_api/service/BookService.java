package itk.library_api.service;

import itk.library_api.dto.BookDTO;
import itk.library_api.dto.BookMapper;
import itk.library_api.dto.BookRequest;
import itk.library_api.exception.ResourceNotFoundException;
import itk.library_api.model.Author;
import itk.library_api.model.Book;
import itk.library_api.repository.AuthorRepository;
import itk.library_api.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookMapper mapper;

    @Transactional(readOnly = true)
    public Page<BookDTO> getAllBooks(Pageable pageable) {
        return bookRepository.findAll(pageable)
                .map(mapper::toDTO);
    }

    @Transactional(readOnly = true)
    public BookDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(String.format("Книга не найдена id: %d", id)));
        return mapper.toDTO(book);
    }

    @Transactional
    public BookDTO createBook(BookRequest request) {
        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Автор не найден id=" + request.getAuthorId()));
        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setPublicationDate(request.getPublicationDate());
        book.setPages(request.getPages());
        book.setAuthor(author);
        return mapper.toDTO(bookRepository.save(book));
    }

    @Transactional
    public BookDTO updateBook(Long id, BookRequest request) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Книга не найдена id=" + id));
        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Автор не найден id=" + request.getAuthorId()));
        book.setTitle(request.getTitle());
        book.setPublicationDate(request.getPublicationDate());
        book.setPages(request.getPages());
        book.setAuthor(author);
        return mapper.toDTO(book);
    }

    @Transactional
    public void deleteBook(Long id) {
        try {
            bookRepository.deleteById(id);
        } catch (EmptyResultDataAccessException ex) {
            throw new ResourceNotFoundException("Книга не найдена id=" + id);
        }
    }
}
