package ru.hokamuno.handler;

import api.longpoll.bots.model.objects.basic.Message;
import java.util.List;
import org.springframework.stereotype.Component;
import ru.hokamuno.configuration.MessagesConfig;
import ru.hokamuno.keyboard.MainKeyboard;
import ru.hokamuno.model.MessageInfo;
import ru.hokamuno.model.Person;
import ru.hokamuno.service.LessonScheduleService;
import ru.hokamuno.util.Day;
import ru.hokamuno.util.DayUtil;

@Component
public class RecessHandler implements Handler {
  private final LessonScheduleService lessonScheduleService;

  public RecessHandler(LessonScheduleService lessonScheduleService) {
    this.lessonScheduleService = lessonScheduleService;
  }

  @Override
  public List<MessageInfo> handle(Message message, Person person) {
    person.setInputType(InputType.COMMAND);

    MessageInfo messageInfo = new MessageInfo();
    messageInfo.setPerson(person);
    MainKeyboard.addKeyboard(messageInfo);

    String textMessage = message.getText().toLowerCase();

    try {
      Day day = DayUtil.convertStrToDay(textMessage);

      List<List<String>> lessons = lessonScheduleService.getLessons(person.getGroupNum(), day);

      StringBuilder result =
          new StringBuilder(
              "Расписание " + person.getGroupNum() + " группы\n" + textMessage + "\n\n");

      if (lessons.isEmpty()) {
        messageInfo.setText(MessagesConfig.NO_LESSONS_MESSAGE);
        return List.of(messageInfo);
      }

      for (List<String> list : lessons) {
        result.append("").append(list.get(0)).append(" пара: ").append(list.get(1)).append("\n");
        result.append("Кабинет: ").append(list.get(2)).append("\n\n");
      }

      messageInfo.setText(result.toString());
    } catch (Exception e) {
      return List.of(new MessageInfo(person, e.getMessage()));
    }

    return List.of(messageInfo);
  }

  @Override
  public InputType getInputType() {
    return InputType.DAY;
  }
}
