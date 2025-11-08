package festivos.repositorios.repositorios;

import java.util.List;

import festivos.dominio.entidades.Pais;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IPaisRepositorio extends JpaRepository<Pais, Integer> {

    @Query("SELECT p FROM Pais p WHERE p.nombre LIKE CONCAT('%', :nombre, '%') ORDER BY p.nombre ASC")
    List<Pais> buscar(@Param("nombre") String nombre);
}