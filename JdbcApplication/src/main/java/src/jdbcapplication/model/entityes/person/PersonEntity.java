package src.jdbcapplication.model.entityes.person;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table("person")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonEntity {

    @Id
    @Column(value = "id")
    private Long id;

    @Column(value = "client_name")
    @NotBlank(message = "Имя клиента не должно быть пустым")
    @Size(max = 100, message = "Длинна не более 100 символов")
    @Pattern(regexp = "^[а-яА-ЯёЁ \\.\\-]+$",
            message = "Только русские буквы, дефис, точка, пробел")
    private String clientName;

    @Column(value = "create_at")
    private LocalDate createAt;

    @Column(value = "type")
    @NotBlank(message = "Тип не может быть пустым")
    @Pattern(regexp = "^(Юридическое лицо|Физическое лицо|юридическое лицо|физическое лицо)$",
            message = "Допустимые значения: «Юридическое лицо» или «Физическое лицо»\"")
    private String type;

    @MappedCollection(idColumn = "person")
    private Set<AddressEntity> addresses = new HashSet<>();

}
