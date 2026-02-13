package util;

import entity.*;
import exception.InvalidDataException;
import java.util.ArrayList;
import java.util.List;

public class DataStore<T extends Person> {

    private final ArrayList<T> entities = new ArrayList<>();

    public T create(T entity, Type type) throws InvalidDataException {
        if (type.equals(Type.PATIENT)) {
            if (Validator.patientValidator((Patient) entity)) {
                entities.add(entity);
                return entity;
            }
            throw new InvalidDataException("invalid patient information");
        } else {
            if (Validator.doctorValidator((Doctor) entity)) {
                entities.add(entity);
                return entity;
            }
            throw new InvalidDataException("invalid doctor information");
        }
    }

    public T getByID(Long id) throws InvalidDataException {
        for (T person : entities) {
            if (person.getId().equals(id)) {
                return person;
            }
        }

        throw new InvalidDataException("Invalid ID");
    }


    public void update(Long id, T entity) throws InvalidDataException {
        T toBeUpdatedEntity = getByID(id);
        if (toBeUpdatedEntity != null) {
            for (int i = 0; i < entities.size(); i++) {
                if (toBeUpdatedEntity.getId().equals(id)) {
                    if (toBeUpdatedEntity.getType().equals(Type.PATIENT) && Validator.patientValidator((Patient) toBeUpdatedEntity)) {
                        entities.set(i, entity);
                    }
                    if(toBeUpdatedEntity.getType().equals(Type.DOCTOR) && Validator.doctorValidator((Doctor) toBeUpdatedEntity)){
                        entities.set(i, entity);
                    }
                }
            }
            System.out.println("entity is updated");
        } else {
            System.out.println("entity is not updated");
        }
    }

    public void delete(Long id) throws InvalidDataException {
        T entity = getByID(id);
        entities.remove(entity);
        System.out.println(entities);

    }

    public List<T> searchPerson(String name){
        return entities.stream()
                .filter(person -> person.getFirstName().equals(name)).toList();
    }

    public List<T> searchPerson(int age){
        return entities.stream()
                .filter(person -> person.getAge()==age).toList();
    }

    public List<T> searchPerson(Gender gender){
        return entities.stream()
                .filter(person -> person.getGender().equals(gender)).toList();
    }

    public List<T> searchPerson(Type type){
        return entities.stream()
                .filter(person -> person.getType().equals(type)).toList();
    }
}