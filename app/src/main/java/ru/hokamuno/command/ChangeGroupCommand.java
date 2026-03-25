package ru.hokamuno.command;

import api.longpoll.bots.model.objects.basic.Message;
import java.util.List;
import org.springframework.stereotype.Component;
import ru.hokamuno.configuration.MessagesConfig;
import ru.hokamuno.handler.InputType;
import ru.hokamuno.keyboard.ReturnKeyboard;
import ru.hokamuno.model.MessageInfo;
import ru.hokamuno.model.Person;

@Component
public class ChangeGroupCommand implements Command {
  @Override
  public String getCommand() {
    return MessagesConfig.CHANGE_GROUP_COMMAND;
  }

  @Override
  public boolean isRequiredAdminRights() {
    return false;
  }

  @Override
  public List<MessageInfo> handle(Message message, Person person) {
    MessageInfo messageInfo = new MessageInfo(person, MessagesConfig.CHANGE_GROUP_MESSAGE);
    ReturnKeyboard.addKeyboard(messageInfo);
    person.setInputType(InputType.GROUP);

    return List.of(messageInfo);
  }
}
