package festivos.aplicacion.servicios;

import java.util.List;
import java.util.Optional;

import festivos.core.servicios.IPaisServicio;
import festivos.dominio.entidades.Pais;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;
import festivos.repositorios.repositorios.IPaisRepositorio;

@Service
public class PaisServicio implements IPaisServicio {

    private final IPaisRepositorio repositorio;

    @Autowired
    public PaisServicio(IPaisRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Pais> listar() {
        return repositorio.findAll(Sort.by(Sort.Direction.ASC, "nombre"));
    }

    @Override
    public Pais obtener(int id) {
        Optional<Pais> pais = repositorio.findById(id);
        return pais.orElse(null);
    }

    @Override
    public List<Pais> buscar(String nombre) {
        return repositorio.buscar(nombre);
    }

    @Override
    public Pais agregar(Pais pais) {
        pais.setId(0);
        return repositorio.save(pais);
    }

    @Override
    public Pais modificar(Pais pais) {
        if (!repositorio.existsById(pais.getId())) {
            return null;
        }
        return repositorio.save(pais);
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