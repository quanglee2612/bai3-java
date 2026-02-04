package phattrienungdungj2ee.bai3.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Book {

    private Long id;   // ⭐ Long
    private String title;
    private String author;

}
