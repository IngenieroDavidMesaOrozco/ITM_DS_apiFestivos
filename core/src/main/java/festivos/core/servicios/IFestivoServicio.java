package festivos.core.servicios;

import festivos.dominio.DTOs.FestivoDto;
import festivos.dominio.entidades.Festivo;

import java.time.LocalDate;
import java.util.List;

public interface IFestivoServicio {

    public List<Festivo> listar();

    public Festivo obtener(int id);

    public List<Festivo> buscar(String nombre);

    public Festivo agregar(Festivo festivo);

    public Festivo modificar(Festivo festivo);

    public boolean eliminar(int id);

    public boolean verificar(int idPais, LocalDate fecha);

    public List<FestivoDto> listar(int idPais, int año);

}
