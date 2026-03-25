package ru.hokamuno.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.hokamuno.handler.InputType;

@NoArgsConstructor
@Getter
@Setter
@Entity
public class Person {
  @Id private Integer id;
  private Integer groupNum;

  private boolean isAdmin = false;
  private boolean isBanned = false;

  @Enumerated(value = EnumType.STRING)
  private InputType inputType;
}
