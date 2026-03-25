package ru.hokamuno.handler;

import api.longpoll.bots.model.objects.basic.Message;
import java.util.List;
import org.springframework.stereotype.Component;
import ru.hokamuno.keyboard.MainKeyboard;
import ru.hokamuno.model.MessageInfo;
import ru.hokamuno.model.Person;
import ru.hokamuno.service.BellScheduleService;
import ru.hokamuno.util.BellUtil;

@Component
public class BellTypeHandler implements Handler {

  @Override
  public InputType getInputType() {
    return InputType.BELL_TYPE;
  }

  @Override
  public List<MessageInfo> handle(Message message, Person person) {
    person.setInputType(InputType.COMMAND);

    MessageInfo messageInfo = new MessageInfo();
    messageInfo.setPerson(person);
    MainKeyboard.addKeyboard(messageInfo);
    String textMessage = message.getText().toLowerCase();

    try {
      messageInfo.setText(
          BellScheduleService.getStringWithSchedule(BellUtil.convertStrToBell(textMessage)));
    } catch (Exception e) {
      messageInfo.setText(e.getMessage());
    }

    return List.of(messageInfo);
  }
}
