package ru.hokamuno.command;

import api.longpoll.bots.model.objects.basic.Message;
import java.util.List;
import org.springframework.stereotype.Component;
import ru.hokamuno.configuration.MessagesConfig;
import ru.hokamuno.handler.InputType;
import ru.hokamuno.keyboard.MainKeyboard;
import ru.hokamuno.model.MessageInfo;
import ru.hokamuno.model.Person;

@Component
public class ReturnCommand implements Command {
  @Override
  public String getCommand() {
    return MessagesConfig.RETURN_COMMAND;
  }

  @Override
  public boolean isRequiredAdminRights() {
    return false;
  }

  @Override
  public List<MessageInfo> handle(Message message, Person person) {
    MessageInfo messageInfo = new MessageInfo(person, MessagesConfig.HELP_MESSAGE);

    MainKeyboard.addKeyboard(messageInfo);
    person.setInputType(InputType.COMMAND);

    return List.of(messageInfo);
  }
}
