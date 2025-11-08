package festivos.aplicacion.servicios;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// ESTAS IMPORTACIONES DEBEN ESTAR COMPLETAS Y EXPLÍCITAS
import festivos.core.servicios.IFestivoServicio;
import festivos.dominio.DTOs.FestivoDto;
import festivos.dominio.entidades.Festivo;
import festivos.dominio.entidades.Tipo;  // ← AÑADE ESTA
import festivos.repositorios.repositorios.IFestivoRepositorio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;
@Service
public class FestivoServicio implements IFestivoServicio {

    private final IFestivoRepositorio repositorio;

    @Autowired
    public FestivoServicio(IFestivoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Festivo> listar() {
        return repositorio.findAll(Sort.by(Sort.Direction.ASC, "nombre"));
    }

    @Override
    public Festivo obtener(int id) {
        Optional<Festivo> festivo = repositorio.findById(id);
        return festivo.orElse(null);
    }

    @Override
    public List<Festivo> buscar(String nombre) {
        return repositorio.buscar(nombre);
    }

    @Override
    public Festivo agregar(Festivo festivo) {
        festivo.setId(0);
        return repositorio.save(festivo);
    }

    @Override
    public Festivo modificar(Festivo festivo) {
        if (!repositorio.existsById(festivo.getId())) {
            return null;
        }
        return repositorio.save(festivo);
    }

    @Override
    public boolean eliminar(int id) {
        try {
            if (!repositorio.existsById(id)) {
                return false;
            }
            repositorio.deleteById(id);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    @Override
    public boolean verificar(int idPais, LocalDate fecha) {
        List<FestivoDto> fechasFestivos = getFechasFestivos(idPais, fecha.getYear());
        return fechasFestivos.stream().anyMatch(f -> f.getFecha().equals(fecha));
    }

    private List<FestivoDto> getFechasFestivos(int idPais, int año) {
        List<FestivoDto> fechasFestivos = new ArrayList<>();
        List<Festivo> festivos = repositorio.listarPorPais(idPais);

        for (Festivo festivo : festivos) {
            LocalDate fechaFestivo = null;

            switch (festivo.getTipo().getId()) {
                case 1: // Fijo
                    fechaFestivo = LocalDate.of(año, festivo.getMes(), festivo.getDia());
                    break;

                case 2: // Ley Puente Festivo (según Ley 51 de 1983)
                    fechaFestivo = ServicioFechas.siguienteLunes(
                            LocalDate.of(año, festivo.getMes(), festivo.getDia())
                    );
                    break;

                case 3: // Basado en Pascua
                    fechaFestivo = ServicioFechas.agregarDias(
                            ServicioFechas.getPascua(año),
                            festivo.getDiasPascua()
                    );
                    break;

                case 4: // Basado en Pascua + Lunes siguiente
                    fechaFestivo = ServicioFechas.siguienteLunes(
                            ServicioFechas.agregarDias(
                                    ServicioFechas.getPascua(año),
                                    festivo.getDiasPascua()
                            )
                    );
                    break;
            }

            if (fechaFestivo != null) {
                fechasFestivos.add(new FestivoDto(festivo.getNombre(), fechaFestivo));
            }
        }

        return fechasFestivos;
    }

    @Override
    public List<FestivoDto> listar(int idPais, int año) {
        return getFechasFestivos(idPais, año);
    }
}