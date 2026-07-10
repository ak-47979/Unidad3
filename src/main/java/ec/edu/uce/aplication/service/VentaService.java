package ec.edu.uce.aplication.service;

import java.util.List;

import ec.edu.uce.domain.model.Venta;
import ec.edu.uce.infraestructure.repository.VentaRespositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
@ApplicationScoped
@Transactional
public class VentaService {
    @Inject
    private VentaRespositoryImpl respositoryImpl;

    @MedirTiempo
    public void guardar(Venta venta) {
        Thread hilo = Thread.currentThread();
        String nombreHilo = hilo.getName();
        System.out.println("Nombre del hilo ventaServiceTarea:" + nombreHilo);
        Long Id = hilo.threadId();
        System.out.println("ID del hilo ventaServiceTarea:" + Id);

        this.respositoryImpl.persist(venta);
    }

    @Auditar
    public void guardarList(List<Venta> venta) {
        Thread hilo = Thread.currentThread();
        String nombrehilo = hilo.getName();
        Long Id = hilo.threadId();
        System.out.println("Nombre del hilo ventaServiceTarea:" + nombrehilo);
        System.out.println("ID del hilo ventaServiceTarea:" + Id);
        this.respositoryImpl.persist(venta);
    }

    @Auditar
    public void buscarporId(Integer id) {
        Venta.findById(id);
    }
}
