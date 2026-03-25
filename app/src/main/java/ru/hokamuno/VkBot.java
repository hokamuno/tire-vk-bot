package ru.hokamuno;

import api.longpoll.bots.LongPollBot;
import api.longpoll.bots.exceptions.VkApiException;
import api.longpoll.bots.model.events.messages.MessageNew;
import api.longpoll.bots.model.objects.basic.Message;
import jakarta.annotation.PostConstruct;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.hokamuno.configuration.VKBotConfiguration;
import ru.hokamuno.exception.PersonNotFoundException;
import ru.hokamuno.handler.InputType;
import ru.hokamuno.handler.MasterHandler;
import ru.hokamuno.model.MessageInfo;
import ru.hokamuno.model.Person;
import ru.hokamuno.service.PersonService;

@Component
@Slf4j
@RequiredArgsConstructor
public class VkBot extends LongPollBot {

  private final VKBotConfiguration vkBotConfiguration;
  private final MasterHandler masterHandler;
  private final PersonService personService;
  private final ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor();

  @Override
  public void onMessageNew(MessageNew messageNew) {
    executorService.execute(
        () -> {
          Message message = messageNew.getMessage();

          if (!message.hasText()) return;

          Person person;
          try {
            person = personService.findById(message.getPeerId());
          } catch (PersonNotFoundException e) {
            person = new Person();
            person.setId(message.getPeerId());
            person.setInputType(InputType.COMMAND);
            person.setBanned(false);
            person.setAdmin(false);
          }

          List<MessageInfo> result = masterHandler.handle(message, person);
          personService.save(person);
          sendMessages(result);
        });
  }

  private void sendMessages(List<MessageInfo> list) {
    list.forEach(
        messageInfo -> {
          try {
            var sendMessage =
                vk.messages
                    .send()
                    .setPeerId(messageInfo.getPerson().getId())
                    .setMessage(messageInfo.getText());

            if (messageInfo.getKeyboard() != null)
              sendMessage.setKeyboard(messageInfo.getKeyboard());

            sendMessage.execute();
          } catch (VkApiException e) {
            throw new RuntimeException(e);
          }
        });
  }

  @Override
  public String getAccessToken() {
    return vkBotConfiguration.getToken();
  }

  @PostConstruct
  public void startBot() throws VkApiException {
    this.startPolling();
  }
}
