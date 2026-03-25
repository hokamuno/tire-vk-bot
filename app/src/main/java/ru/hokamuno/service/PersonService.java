package ru.hokamuno.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.hokamuno.exception.PersonNotFoundException;
import ru.hokamuno.model.Person;
import ru.hokamuno.repository.PersonRepository;

@Service
@RequiredArgsConstructor
public class PersonService {

  private final PersonRepository personRepository;

  @Transactional(readOnly = true)
  public boolean isExistsById(Integer id) {
    return personRepository.existsById(id);
  }

  @Transactional(readOnly = true)
  public List<Person> findAll() {
    return personRepository.findAll();
  }

  @Transactional(readOnly = true)
  public Person findById(Integer id) throws PersonNotFoundException {
    return personRepository
        .findById(id)
        .orElseThrow(() -> new PersonNotFoundException("Person with id " + id + " not found"));
  }

  @Transactional
  public void save(Person person) {
    personRepository.save(person);
  }
}
