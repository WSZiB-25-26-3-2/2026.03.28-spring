package pl.edu.wszib.spring.repository.impl;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import pl.edu.wszib.spring.repository.INameRepository;

import java.util.List;
import java.util.Random;

@Repository
public class NameRepositoryImpl implements INameRepository {
    private final List<String> names =
            List.of("Adam", "Ewa", "Kasia", "Marek", "Tomek");

    @Override
    public String getRandom() {
        return this.names.get(new Random().nextInt(this.names.size()));
    }

    @Override
    public List<String> getAll() {
        return this.names;
    }
}
