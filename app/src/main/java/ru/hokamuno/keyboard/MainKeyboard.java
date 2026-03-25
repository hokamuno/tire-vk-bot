package ru.hokamuno.keyboard;

import api.longpoll.bots.model.objects.additional.Keyboard;
import api.longpoll.bots.model.objects.additional.buttons.Button;
import api.longpoll.bots.model.objects.additional.buttons.TextButton;
import java.util.ArrayList;
import java.util.List;
import ru.hokamuno.configuration.MessagesConfig;
import ru.hokamuno.model.MessageInfo;

public class MainKeyboard {
  public static void addKeyboard(MessageInfo message) {
    List<List<Button>> keyboard = new ArrayList<>();

    List<Button> row = new ArrayList<>();
    row.add(
        new TextButton(
            Button.Color.PRIMARY, new TextButton.Action(MessagesConfig.RECESS_SCHEDULE_COMMAND)));
    row.add(
        new TextButton(
            Button.Color.PRIMARY, new TextButton.Action(MessagesConfig.LESSON_SCHEDULE_COMMAND)));
    keyboard.add(row);

    row = new ArrayList<>();
    row.add(
        new TextButton(
            Button.Color.PRIMARY, new TextButton.Action(MessagesConfig.SETTINGS_COMMAND)));
    keyboard.add(row);

    message.setKeyboard(new Keyboard(keyboard));
  }
}
