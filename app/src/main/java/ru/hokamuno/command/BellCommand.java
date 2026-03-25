package ru.hokamuno.command;

import api.longpoll.bots.model.objects.basic.Message;
import java.util.List;
import org.springframework.stereotype.Component;
import ru.hokamuno.configuration.MessagesConfig;
import ru.hokamuno.handler.InputType;
import ru.hokamuno.keyboard.BellTypeKeyboard;
import ru.hokamuno.model.MessageInfo;
import ru.hokamuno.model.Person;

@Component
public class BellCommand implements Command {
  @Override
  public String getCommand() {
    return MessagesConfig.RECESS_SCHEDULE_COMMAND;
  }

  @Override
  public boolean isRequiredAdminRights() {
    return false;
  }

  @Override
  public List<MessageInfo> handle(Message message, Person person) {
    MessageInfo messageInfo = new MessageInfo(person, MessagesConfig.BELL_MESSAGE);

    person.setInputType(InputType.BELL_TYPE);
    BellTypeKeyboard.addKeyboard(messageInfo);

    return List.of(messageInfo);
  }
}
