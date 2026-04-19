package itk.library_api.controller;

import itk.library_api.dto.BookDTO;
import itk.library_api.dto.BookRequest;
import itk.library_api.service.BookService;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import tools.jackson.databind.ObjectMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;


import java.util.List;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookService bookService;

    private ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void shouldReturnAllBooks() throws Exception {
        BookDTO dto = new BookDTO();
        dto.setId(1L);
        dto.setTitle("Test");
        Page<BookDTO> page = new PageImpl<>(List.of(dto));
        when(bookService.getAllBooks(any(Pageable.class))).thenReturn(page);
        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].title").value("Test"));
    }

    @Test
    void shouldReturnBookById() throws Exception {
        BookDTO dto = new BookDTO();
        dto.setId(1L);
        dto.setTitle("Test");
        when(bookService.getBookById(1L)).thenReturn(dto);
        mockMvc.perform(get("/api/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Test"));
    }

    @Test
    void shouldCreateBook() throws Exception {
        BookRequest request = new BookRequest();
        request.setTitle("Test");
        request.setPages(100);
        request.setAuthorId(1L);
        BookDTO response = new BookDTO();
        response.setId(1L);
        response.setTitle("Test");
        when(bookService.createBook(any())).thenReturn(response);
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void shouldUpdateBook() throws Exception {
        BookRequest request = new BookRequest();
        request.setTitle("Updated");
        request.setPages(200);
        request.setAuthorId(1L);
        BookDTO response = new BookDTO();
        response.setId(1L);
        response.setTitle("Updated");
        when(bookService.updateBook(eq(1L), any())).thenReturn(response);
        mockMvc.perform(put("/api/books/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated"));
    }

    @Test
    void shouldDeleteBook() throws Exception {
        doNothing().when(bookService).deleteBook(1L);
        mockMvc.perform(delete("/api/books/1"))
                .andExpect(status().isNoContent());
    }

}
