package ru.hokamuno.configuration;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Getter
@Configuration
public class VKBotConfiguration {

  @Value("${bot.token}")
  private String token;

  @Value("${bot.group_id}")
  private Long groupId;
}
