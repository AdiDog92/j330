package src.jdbcapplication.model.entityes.person;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table("address")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressEntity {

    @Id
    @Column(value = "id")
    private Long id;

    @Column(value = "ip")
    @NotBlank(message = "IP-адрес не может быть пустым")
    @Pattern(regexp = "^((25[0-5]|2[0-4]\\d|[01]?\\d\\d?)\\.){3}(25[0-5]|2[0-4]\\d|[01]?\\d\\d?)$",
            message = "Неверный формат IPv4 (допустимо: 0.0.0.0 – 255.255.255.255)")
    private String ip;

    @Column(value = "mac")
    @NotBlank(message = "Mac-адрес не может быть пустым")
    @Pattern(regexp = "^([0-9A-Fa-f]{2}-){5}[0-9A-Fa-f]{2}$",
            message = "Неверный формат. Ожидается: XX-XX-XX-XX-XX-XX (0-9, A-F)")
    private String mac;

    @Column(value = "model")
    @NotBlank(message = "Модель устройства должна быть заполнена")
    @Size(max = 100, message = "Длинна не более 100 символов")
    private String model;

    @Column(value = "address")
    @NotBlank(message = "Должен быть указан адрес")
    @Size(max = 200, message = "Длинна не более 200 символов")
    private String address;

}
