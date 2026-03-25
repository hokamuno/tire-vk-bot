package ru.hokamuno.handler;

import api.longpoll.bots.model.objects.basic.Message;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.hokamuno.command.Command;
import ru.hokamuno.configuration.MessagesConfig;
import ru.hokamuno.keyboard.MainKeyboard;
import ru.hokamuno.model.MessageInfo;
import ru.hokamuno.model.Person;

@Component
@RequiredArgsConstructor
public class CommandsHandler implements Handler {

  private final List<Command> commands;

  @Override
  public List<MessageInfo> handle(Message message, Person person) {
    String textMessage = message.getText().toLowerCase();

    for (Command command : commands) {
      if (command.isRequiredAdminRights() && !person.isAdmin()) {
        continue;
      }

      if (textMessage.startsWith(command.getCommand())) {
        return command.handle(message, person);
      }
    }

    MessageInfo errorMessage = new MessageInfo(person, MessagesConfig.UNKNOWN_COMMAND_EXCEPTION);
    MainKeyboard.addKeyboard(errorMessage);
    return List.of(errorMessage);
  }

  @Override
  public InputType getInputType() {
    return InputType.COMMAND;
  }
}
