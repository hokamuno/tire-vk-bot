package ru.hokamuno.command;

import api.longpoll.bots.model.objects.basic.Message;
import java.util.List;
import org.springframework.stereotype.Component;
import ru.hokamuno.configuration.MessagesConfig;
import ru.hokamuno.keyboard.SettingsMainKeyboard;
import ru.hokamuno.model.MessageInfo;
import ru.hokamuno.model.Person;

@Component
public class SettingsCommand implements Command {
  @Override
  public String getCommand() {
    return MessagesConfig.SETTINGS_COMMAND;
  }

  @Override
  public boolean isRequiredAdminRights() {
    return false;
  }

  @Override
  public List<MessageInfo> handle(Message message, Person person) {
    String textResult =
        "Настройки:\n\n\uD83D\uDCDA Группа: "
            + (person.getGroupNum() == null ? "Не установлена" : person.getGroupNum().toString());
    MessageInfo messageInfo = new MessageInfo(person, textResult);

    SettingsMainKeyboard.addKeyboard(messageInfo);

    return List.of(messageInfo);
  }
}
