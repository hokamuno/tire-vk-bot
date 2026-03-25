package ru.hokamuno.keyboard;

import api.longpoll.bots.model.objects.additional.Keyboard;
import api.longpoll.bots.model.objects.additional.buttons.Button;
import api.longpoll.bots.model.objects.additional.buttons.TextButton;
import java.util.ArrayList;
import java.util.List;
import ru.hokamuno.model.MessageInfo;

public class DayKeyboard {
  public static void addKeyboard(MessageInfo message) {
    List<List<Button>> keyboard = new ArrayList<>();

    List<Button> row = new ArrayList<>();
    row.add(new TextButton(Button.Color.PRIMARY, new TextButton.Action("Понедельник")));
    row.add(new TextButton(Button.Color.PRIMARY, new TextButton.Action("Вторник")));
    row.add(new TextButton(Button.Color.PRIMARY, new TextButton.Action("Среда")));
    keyboard.add(row);

    row = new ArrayList<>();
    row.add(new TextButton(Button.Color.PRIMARY, new TextButton.Action("Четверг")));
    row.add(new TextButton(Button.Color.PRIMARY, new TextButton.Action("Пятница")));
    row.add(new TextButton(Button.Color.PRIMARY, new TextButton.Action("Суббота")));
    keyboard.add(row);

    row = new ArrayList<>();
    row.add(new TextButton(Button.Color.PRIMARY, new TextButton.Action("Сегодня")));
    row.add(new TextButton(Button.Color.PRIMARY, new TextButton.Action("Завтра")));
    keyboard.add(row);

    message.setKeyboard(new Keyboard(keyboard));
  }
}
