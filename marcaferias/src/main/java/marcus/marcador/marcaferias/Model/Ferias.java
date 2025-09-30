package marcus.marcador.marcaferias.Model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class PedidoDeFerias {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long ferias_id;

    private Date dataInicio;

    private Date dataFinal;

    private Integer quantidadeDias;

    @ManyToOne
    @JoinColumn(name = "funcionario_fk")
    private Funcionario funcionario;
}
