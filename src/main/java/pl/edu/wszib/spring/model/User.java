package pl.edu.wszib.spring.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User {
    private String name;
    private String surname;
    private String email;
    private String password;
}
