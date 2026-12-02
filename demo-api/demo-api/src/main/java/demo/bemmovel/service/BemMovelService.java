package demo.bemmovel.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import demo.bemmovel.model.BemMovel;
import demo.bemmovel.repository.BemMovelRepository;

@Service
public class BemMovelService {

    @Autowired
    private BemMovelRepository bemMovelRepository;

    public Iterable<BemMovel> getAll() {
        return bemMovelRepository.findAll();
    }

    public BemMovel save(BemMovel b) {
        return bemMovelRepository.save(b);
    }

    public Optional<BemMovel> findById(Integer id) {
        return bemMovelRepository.findById(id);
    }

    public void deleteById(Integer id) {
        bemMovelRepository.deleteById(id);
    }
}