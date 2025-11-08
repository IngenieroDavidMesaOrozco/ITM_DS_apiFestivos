package festivos.presentacion.controladores;

import java.util.List;

import festivos.dominio.entidades.Pais;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import festivos.core.servicios.IPaisServicio;

@RestController
@RequestMapping("/api/paises")
public class PaisControlador {

    private final IPaisServicio servicio;

    @Autowired
    public PaisControlador(IPaisServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/listar")
    public List<Pais> listar() {
        return servicio.listar();
    }

    @GetMapping("/obtener/{id}")
    public Pais obtener(@PathVariable int id) {
        return servicio.obtener(id);
    }

    @GetMapping("/buscar/{nombre}")
    public List<Pais> buscar(@PathVariable String nombre) {
        return servicio.buscar(nombre);
    }

    @PostMapping("/agregar")
    public Pais agregar(@RequestBody Pais pais) {
        return servicio.agregar(pais);
    }

    @PutMapping("/modificar")
    public Pais modificar(@RequestBody Pais pais) {
        return servicio.modificar(pais);
    }

    @DeleteMapping("/eliminar/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }
}