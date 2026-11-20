package modelo;
import java.time.LocalDate;
public class Factura {
    private int codVenta;
    private LocalDate fechaVenta;
    private String tipoPag;
    private String estado;
    private Venta factura ;

    public Factura() {}
    public Factura(int codVenta, LocalDate fechaVenta, String tipoPag, Venta factura) {
        this.codVenta = codVenta;
        this.fechaVenta = fechaVenta;
        this.tipoPag = tipoPag;
        this.factura = factura;
    }
    public Factura(LocalDate fechaVenta, String tipoPag, Venta factura) {
        this.fechaVenta = fechaVenta;
        this.tipoPag = tipoPag;
        this.factura = factura;
    }
    public int getCodVenta() {
        return codVenta;
    }
    public void setCodVenta(int codVenta) {
        this.codVenta = codVenta;
    }
    public LocalDate getFechaVenta() {
        return fechaVenta;
    }
    public void setFechaVenta(LocalDate fechaVenta) {
        this.fechaVenta = fechaVenta;
    }
    public String getTipoPag() {
        return tipoPag;
    }
    public void setTipoPag(String tipoPag) {
        this.tipoPag = tipoPag;
    }
    public Venta getFactura() {
        return factura;
    }
    public void setFactura(Venta factura) {
        this.factura = factura;
    }
}
