package festivos.aplicacion.servicios;

import java.util.List;
import java.util.Optional;

import festivos.core.servicios.ITipoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;
import festivos.repositorios.repositorios.ITipoRepositorio;
import festivos.dominio.entidades.Tipo;
@Service
public class TipoServicio implements ITipoServicio {

    private final ITipoRepositorio repositorio;

    @Autowired
    public TipoServicio(ITipoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Tipo> listar() {
        return repositorio.findAll(Sort.by(Sort.Direction.ASC, "nombre"));
    }

    @Override
    public Tipo obtener(int id) {
        Optional<Tipo> tipo = repositorio.findById(id);
        return tipo.orElse(null);
    }

    @Override
    public List<Tipo> buscar(String nombre) {
        return repositorio.buscar(nombre);
    }

    @Override
    public Tipo agregar(Tipo tipo) {
        tipo.setId(0);
        return repositorio.save(tipo);
    }

    @Override
    public Tipo modificar(Tipo tipo) {
        if (!repositorio.existsById(tipo.getId())) {
            return null;
        }
        return repositorio.save(tipo);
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
}