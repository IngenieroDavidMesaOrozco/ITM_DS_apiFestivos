package festivos.presentacion.controladores;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.List;

import festivos.dominio.DTOs.FestivoDto;
import festivos.dominio.entidades.Festivo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import festivos.core.servicios.IFestivoServicio;

@RestController
@RequestMapping("/api/festivos")
public class FestivoControlador {

    private final IFestivoServicio servicio;

    @Autowired
    public FestivoControlador(IFestivoServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/listar")
    public List<Festivo> listar() {
        return servicio.listar();
    }

    @GetMapping("/obtener/{id}")
    public Festivo obtener(@PathVariable int id) {
        return servicio.obtener(id);
    }

    @GetMapping("/buscar/{nombre}")
    public List<Festivo> buscar(@PathVariable String nombre) {
        return servicio.buscar(nombre);
    }

    @PostMapping("/agregar")
    public Festivo agregar(@RequestBody Festivo festivo) {
        return servicio.agregar(festivo);
    }

    @PutMapping("/modificar")
    public Festivo modificar(@RequestBody Festivo festivo) {
        return servicio.modificar(festivo);
    }

    @DeleteMapping("/eliminar/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }

    @GetMapping("/verificar/{idPais}/{año}/{mes}/{dia}")
    public ResponseEntity<?> verificar(
            @PathVariable int idPais,
            @PathVariable int año,
            @PathVariable int mes,
            @PathVariable int dia) {
        try {
            LocalDate fecha = LocalDate.of(año, mes, dia);
            boolean esFestivo = servicio.verificar(idPais, fecha);
            return ResponseEntity.ok(esFestivo);
        } catch (DateTimeException e) {
            return ResponseEntity.badRequest().body("Fecha inválida: " + e.getMessage());
        }
    }

    @GetMapping("/listar/{idPais}/{año}")
    public List<FestivoDto> listarPorPaisYAño(
            @PathVariable int idPais,
            @PathVariable int año) {
        return servicio.listar(idPais, año);
    }
}