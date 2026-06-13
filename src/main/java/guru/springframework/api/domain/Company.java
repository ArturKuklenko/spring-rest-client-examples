package guru.springframework.api.domain;

import lombok.*;
import org.springframework.stereotype.Service;


@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Company {

    private String name;
    private String catchPhrase;
    private String bs;
}
