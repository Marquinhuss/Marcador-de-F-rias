package marcus.marcador.marcaferias.Controller;

import java.util.List;
import java.util.Optional;

import marcus.marcador.marcaferias.Model.Funcionario;
import marcus.marcador.marcaferias.Service.FuncionarioService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/trt")
public class FuncionarioController {
    
    private final FuncionarioService funcionarioService;

    public FuncionarioController(FuncionarioService service){
        this.funcionarioService = service;
    }

    @GetMapping("/funcionarios")
    public List<Funcionario> getAllFuncionarios(){
        return funcionarioService.getAllFuncionarios();
    }

    @GetMapping("/id/{id}")
    public Optional<Funcionario> findFuncionario(@PathVariable Long id){
        return funcionarioService.findFuncionario(id);
    }

    @PostMapping("/funcionario")
    public Funcionario saveFuncionario(@RequestBody Funcionario funcionario){
        return funcionarioService.saveFuncionario(funcionario);
    }

    @DeleteMapping("/id/{id}")
    public void deleteFuncionario(@PathVariable Long id){
        funcionarioService.deleteFuncionario(id);
    }
}

