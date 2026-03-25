package ru.hokamuno.handler;

import api.longpoll.bots.model.objects.basic.Message;
import java.util.List;
import org.springframework.stereotype.Component;
import ru.hokamuno.configuration.MessagesConfig;
import ru.hokamuno.keyboard.MainKeyboard;
import ru.hokamuno.model.MessageInfo;
import ru.hokamuno.service.LessonScheduleService;

@Component
public class ChangeGroupHandler implements Handler {
  private final LessonScheduleService lessonScheduleService;

  public ChangeGroupHandler(LessonScheduleService lessonScheduleService) {
    this.lessonScheduleService = lessonScheduleService;
  }

  @Override
  public List<MessageInfo> handle(Message message, ru.hokamuno.model.Person person) {
    String textMessage = message.getText().toLowerCase();

    person.setInputType(InputType.COMMAND);

    MessageInfo messageInfo = new MessageInfo();
    messageInfo.setPerson(person);
    MainKeyboard.addKeyboard(messageInfo);

    int group;

    try {
      group = Integer.parseInt(textMessage);

      if (!lessonScheduleService.isGroupExists(group)) {
        throw new NumberFormatException();
      }

      messageInfo.setText(MessagesConfig.SUCCESS_CHANGE_GROUP_MESSAGE);

      person.setGroupNum(group);
    } catch (Exception e) {
      messageInfo.setText(MessagesConfig.GROUP_NOT_FOUND_EXCEPTION);
    }

    return List.of(messageInfo);
  }

  @Override
  public InputType getInputType() {
    return InputType.GROUP;
  }
}
