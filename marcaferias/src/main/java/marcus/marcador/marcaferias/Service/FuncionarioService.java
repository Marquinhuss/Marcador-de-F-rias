package marcus.marcador.marcaferias.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import marcus.marcador.marcaferias.Model.Funcionario;
import marcus.marcador.marcaferias.Repository.FuncionarioRepository;

@Service
public class FuncionarioService {
    
    private final FuncionarioRepository funcionarioRepository;

    public FuncionarioService(FuncionarioRepository funcionarioRepository){
        this.funcionarioRepository = funcionarioRepository;
    }

    public List<Funcionario> getAllFuncionarios(){
        return funcionarioRepository.findAll();
    }

    public Optional<Funcionario> findFuncionario(Long id){
        return funcionarioRepository.findById(id);
    }

    public Funcionario saveFuncionario(Funcionario funcionario){
        return funcionarioRepository.save(funcionario);
    }

    public void deleteFuncionario(Long id){
        funcionarioRepository.deleteById(id);
    }
}

