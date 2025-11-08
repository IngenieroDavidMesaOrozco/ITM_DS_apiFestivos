package festivos.presentacion.controladores;

import java.util.List;

import festivos.dominio.entidades.Tipo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import festivos.core.servicios.ITipoServicio;

@RestController
@RequestMapping("/api/tipos")
public class TipoControlador {

    private final ITipoServicio servicio;

    @Autowired
    public TipoControlador(ITipoServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/listar")
    public List<Tipo> listar() {
        return servicio.listar();
    }

    @GetMapping("/obtener/{id}")
    public Tipo obtener(@PathVariable int id) {
        return servicio.obtener(id);
    }

    @GetMapping("/buscar/{nombre}")
    public List<Tipo> buscar(@PathVariable String nombre) {
        return servicio.buscar(nombre);
    }

    @PostMapping("/agregar")
    public Tipo agregar(@RequestBody Tipo tipo) {
        return servicio.agregar(tipo);
    }

    @PutMapping("/modificar")
    public Tipo modificar(@RequestBody Tipo tipo) {
        return servicio.modificar(tipo);
    }

    @DeleteMapping("/eliminar/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }
}