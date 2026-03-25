package ru.hokamuno.command;

import api.longpoll.bots.model.objects.basic.Message;
import java.util.List;
import org.springframework.stereotype.Component;
import ru.hokamuno.configuration.MessagesConfig;
import ru.hokamuno.handler.InputType;
import ru.hokamuno.keyboard.DayKeyboard;
import ru.hokamuno.model.MessageInfo;
import ru.hokamuno.model.Person;

@Component
public class ScheduleCommand implements Command {
  @Override
  public String getCommand() {
    return MessagesConfig.LESSON_SCHEDULE_COMMAND;
  }

  @Override
  public boolean isRequiredAdminRights() {
    return false;
  }

  @Override
  public List<MessageInfo> handle(Message message, Person person) {
    if (person.getGroupNum() == null) {
      return List.of(new MessageInfo(person, MessagesConfig.GROUP_NOT_DEFINED_EXCEPTION));
    }

    person.setInputType(InputType.DAY);
    MessageInfo messageInfo = new MessageInfo(person, MessagesConfig.DAY_MESSAGE);
    DayKeyboard.addKeyboard(messageInfo);

    return List.of(messageInfo);
  }
}
