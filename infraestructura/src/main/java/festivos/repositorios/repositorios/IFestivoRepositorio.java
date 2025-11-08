package festivos.repositorios.repositorios;

import java.util.List;

import festivos.dominio.entidades.Festivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IFestivoRepositorio extends JpaRepository<Festivo, Integer> {

    @Query("SELECT f FROM Festivo f WHERE f.nombre LIKE CONCAT('%', :nombre, '%') ORDER BY f.nombre ASC")
    List<Festivo> buscar(@Param("nombre") String nombre);

    @Query("SELECT f FROM Festivo f WHERE f.pais.id = :idPais ORDER BY f.nombre ASC")
    List<Festivo> listarPorPais(@Param("idPais") int idPais);
}