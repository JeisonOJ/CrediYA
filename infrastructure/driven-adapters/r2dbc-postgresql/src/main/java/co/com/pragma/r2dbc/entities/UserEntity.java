package co.com.pragma.r2dbc.entities;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class UserEntity {

    @Id
    @Column("user_id")
    private String id;

    private String name;

    private String lastname;

    private String email;

    @Column("birth_date")
    private LocalDate birthDate;

    private String address;

    @Column("phone_number")
    private String phoneNumber;

    @Column("base_salary")
    private Integer baseSalary;

    @Column("created_at")
    private LocalDate createdAt;

    
}
