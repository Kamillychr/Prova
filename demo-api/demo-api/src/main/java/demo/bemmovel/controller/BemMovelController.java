package demo.bemmovel.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import demo.bemmovel.dto.BemMovelDTO;
import demo.bemmovel.model.BemMovel;
import demo.bemmovel.repository.BemMovelRepository;
import demo.bemmovel.service.BemMovelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.log4j.Log4j2;

@Tag(name = "demo-api", description = "API para manter bens móveis.")
@Log4j2
@CrossOrigin(origins = "http://localhost:5176")
@RequestMapping(path = "/demo-api")
@RestController

public class BemMovelController {

    @Autowired
    private BemMovelService bemMovelService;

    @Autowired
    private BemMovelRepository bemMovelRepository;

    @Operation(summary = "Criar bem móvel com objeto.", description = "Retorna o objeto criado.")
    @PostMapping(path = "/bem-moveis")
    public ResponseEntity<BemMovelDTO> create(@Valid @RequestBody BemMovelDTO bemMovelDTO) {
        log.info("create( " + bemMovelDTO + " )");
        try {
            BemMovel b = bemMovelService.save(new BemMovel(bemMovelDTO.getDescricao(), bemMovelDTO.getValor(), bemMovelDTO.getClassificacao()));
            return new ResponseEntity<>(BemMovelDTO.from(b), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Atualizar bem móvel com objeto.", description = "Retorna uma mensagem. O Id deve existir.")
    @PutMapping("/bem-moveis/{id}")
    public ResponseEntity<String> update(@Valid @RequestBody BemMovelDTO bemMovelDTO, @PathVariable Integer id) {
        log.info("update( " + bemMovelDTO + ", Id " + id + " )");
        Optional<BemMovel> bemData = bemMovelService.findById(id);

        try {
            if (bemData.isPresent()) {
                BemMovel b = new BemMovel(id, bemMovelDTO.getDescricao(), bemMovelDTO.getValor(), bemMovelDTO.getClassificacao());
                bemMovelService.save(b);
                return ResponseEntity.ok("Bem móvel alterado com sucesso!");
            } else {
                return new ResponseEntity<>("Bem móvel não cadastrado!", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>("Ocorreu um erro inesperado!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Exclui um bem móvel por Id.", description = "Retorna uma mensagem. O Id deve existir.")
    @DeleteMapping("/bem-moveis/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        log.info("delete( Id " + id + " )");
        try {
            Optional<BemMovel> bemData = bemMovelService.findById(id);
            if (bemData.isPresent()) {
                bemMovelService.deleteById(id);
            } else {
                return new ResponseEntity<>("Bem móvel não cadastrado!", HttpStatus.NOT_FOUND);
            }
            return ResponseEntity.ok("Bem móvel excluído com sucesso!");
        } catch (Exception e) {
            return new ResponseEntity<>("Ocorreu um erro inesperado!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Recuperar bens móveis.", description = "Retorna uma coleção de bens móveis.")
    @GetMapping("/bem-moveis")
    public @ResponseBody Iterable<BemMovel> getAll() {
        log.info("getAll()");
        return bemMovelRepository.findAll();
    }
}