package ec.edu.uce.aplication.service;

import java.util.List;

import ec.edu.uce.domain.model.Venta;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VentaServiceTarea implements Runnable{
    private Venta venta;

    @Inject
    private VentaService serviceventa;

    private List<Venta> ventas;

    
    @Override
    public void run() {
        String nombrehilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo"+ nombrehilo);
        System.out.println(this.serviceventa);
        this.serviceventa.guardarList(ventas);
    }
    public Venta getVenta() {
        return venta;
    }
    public void setVenta(Venta venta) {
        this.venta = venta;
    }
    public VentaService getServiceventa() {
        return serviceventa;
    }
    public void setServiceventa(VentaService serviceventa) {
        this.serviceventa = serviceventa;
    }
    public List<Venta> getVentas() {
        return ventas;
    }
    public void setVentas(List<Venta> ventas) {
        this.ventas = ventas;
    }
    
}
