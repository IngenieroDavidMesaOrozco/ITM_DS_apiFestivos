package festivos.repositorios.repositorios;

import java.util.List;

import festivos.dominio.entidades.Tipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ITipoRepositorio extends JpaRepository<Tipo, Integer> {

    @Query("SELECT t FROM Tipo t WHERE t.nombre LIKE CONCAT('%', :nombre, '%') ORDER BY t.nombre ASC")
    List<Tipo> buscar(@Param("nombre") String nombre);

    // JpaRepository ya provee: findAll(), findById(), save(), deleteById(), existsById()
}