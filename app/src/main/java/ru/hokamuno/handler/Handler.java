package ru.hokamuno.handler;

import api.longpoll.bots.model.objects.basic.Message;
import java.util.List;
import ru.hokamuno.model.MessageInfo;
import ru.hokamuno.model.Person;

public interface Handler {
  List<MessageInfo> handle(Message message, Person person);

  InputType getInputType();
}
