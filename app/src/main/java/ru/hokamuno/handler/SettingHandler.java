package ru.hokamuno.handler;

import api.longpoll.bots.model.objects.basic.Message;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;
import ru.hokamuno.command.ChangeGroupCommand;
import ru.hokamuno.command.Command;
import ru.hokamuno.command.ReturnCommand;
import ru.hokamuno.configuration.MessagesConfig;
import ru.hokamuno.model.MessageInfo;
import ru.hokamuno.model.Person;

@Component
public class SettingHandler implements Handler {

  private final List<Command> commands;

  @Override
  public InputType getInputType() {
    return InputType.SETTINGS_MAIN;
  }

  public SettingHandler(ChangeGroupCommand changeGroupCommand, ReturnCommand returnCommand) {
    commands = new ArrayList<>();

    commands.add(returnCommand);
    commands.add(changeGroupCommand);
  }

  @Override
  public List<MessageInfo> handle(Message message, Person person) {
    String textMessage = message.getText().toLowerCase();

    for (Command command : commands) {
      if (command.isRequiredAdminRights() && !person.isAdmin()) {
        continue;
      }

      if (command.getCommand().equals(textMessage)) {
        return command.handle(message, person);
      }
    }

    MessageInfo errorMessage = new MessageInfo(person, MessagesConfig.UNKNOWN_COMMAND_EXCEPTION);
    person.setInputType(InputType.COMMAND);

    return List.of(errorMessage);
  }
}
