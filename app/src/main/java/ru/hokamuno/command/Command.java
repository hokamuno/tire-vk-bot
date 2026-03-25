package ru.hokamuno.command;

import api.longpoll.bots.model.objects.basic.Message;
import java.util.List;
import ru.hokamuno.model.MessageInfo;
import ru.hokamuno.model.Person;

public interface Command {
  String getCommand();

  boolean isRequiredAdminRights();

  List<MessageInfo> handle(Message message, Person person);
}
