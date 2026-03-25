package ru.hokamuno.keyboard;

import api.longpoll.bots.model.objects.additional.Keyboard;
import api.longpoll.bots.model.objects.additional.buttons.Button;
import api.longpoll.bots.model.objects.additional.buttons.TextButton;
import java.util.ArrayList;
import java.util.List;
import ru.hokamuno.configuration.MessagesConfig;
import ru.hokamuno.model.MessageInfo;

public class BellTypeKeyboard {
  public static void addKeyboard(MessageInfo message) {
    List<List<Button>> keyboard = new ArrayList<>();

    List<Button> row = new ArrayList<>();

    row.add(new TextButton(Button.Color.PRIMARY, new TextButton.Action("Понедельник")));
    row.add(new TextButton(Button.Color.PRIMARY, new TextButton.Action("Основное")));
    row.add(new TextButton(Button.Color.PRIMARY, new TextButton.Action("Суббота")));

    keyboard.add(row);
    row = new ArrayList<>();

    row.add(
        new TextButton(Button.Color.PRIMARY, new TextButton.Action(MessagesConfig.RETURN_COMMAND)));

    keyboard.add(row);

    message.setKeyboard(new Keyboard(keyboard));
  }
}
