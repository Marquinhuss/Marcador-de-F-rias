package marcus.marcador.marcaferias.Model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import marcus.marcador.marcaferias.Model.Enum.Funcao;

@Entity
@Data
@Table(name = "Funcionarios")
public class Funcionario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long funcionario_id;

    private String nome;

    private String email;

    private String senha;

    private Funcao funcao;

    @OneToMany(mappedBy = "funcionario")
    private List<Ferias> ferias;
}
