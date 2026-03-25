package ru.hokamuno.model;

import api.longpoll.bots.model.objects.additional.Keyboard;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MessageInfo {

  private Person person;
  private String text;
  private Keyboard keyboard;

  public MessageInfo(Person person, String text) {
    this.text = text;
    this.person = person;
  }
}
