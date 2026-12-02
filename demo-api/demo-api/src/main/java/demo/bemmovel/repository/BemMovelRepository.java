package demo.bemmovel.repository;

import org.springframework.data.repository.CrudRepository;

import demo.bemmovel.model.BemMovel;

public interface BemMovelRepository extends CrudRepository<BemMovel, Integer> {
}