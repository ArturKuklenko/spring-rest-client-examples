package guru.springframework.api.domain;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class User {

    private Integer id;
    private String name;
    private String username;
    private String email;
    private Address address;
    private Company company;
}
