package pl.edu.wszib.spring.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import pl.edu.wszib.spring.repository.INameRepository;
import pl.edu.wszib.spring.services.INameService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NameServiceImpl implements INameService {

    private final INameRepository nameRepository;

    @Override
    public String getRandom() {
        return this.nameRepository.getRandom();
    }

    @Override
    public List<String> getAll() {
        return this.nameRepository.getAll();
    }
}
