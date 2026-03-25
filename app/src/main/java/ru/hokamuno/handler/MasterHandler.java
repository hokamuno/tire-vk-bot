package ru.hokamuno.handler;

import api.longpoll.bots.model.objects.basic.Message;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.hokamuno.configuration.MessagesConfig;
import ru.hokamuno.model.MessageInfo;
import ru.hokamuno.model.Person;

@Component
@RequiredArgsConstructor
public class MasterHandler {

  private final List<Handler> handlers;

  public List<MessageInfo> handle(Message message, Person person) {
    List<MessageInfo> messages = new ArrayList<>();

    if (message.getText().equals(MessagesConfig.RETURN_COMMAND)) {
      person.setInputType(InputType.COMMAND);
    }

    if (person.isBanned()) {
      MessageInfo messageInfo = new MessageInfo(person, "Ошибка доступа к боту..");
      messages.add(messageInfo);

      return messages;
    }

    handlers.stream()
        .filter(handler -> handler.getInputType().equals(person.getInputType()))
        .findFirst()
        .ifPresent(handler -> messages.addAll(handler.handle(message, person)));

    return messages;
  }
}
