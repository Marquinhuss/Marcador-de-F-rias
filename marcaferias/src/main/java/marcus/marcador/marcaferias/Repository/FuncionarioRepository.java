package marcus.marcador.marcaferias.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import marcus.marcador.marcaferias.Model.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long>{
	
}
