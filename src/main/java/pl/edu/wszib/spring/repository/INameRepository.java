package pl.edu.wszib.spring.repository;

import java.util.List;

public interface INameRepository {
    String getRandom();
    List<String> getAll();
}
