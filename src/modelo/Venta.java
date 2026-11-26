package modelo;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
public class Venta {
   private int codventa;
    private String numserie;
    private LocalDate fechaventa;
    private String estado;
    private String tipoPago;
    private Cliente cliente;
    private Empleado empleado;
    private ArrayList<VentaProducto> listdetalleprod = new ArrayList<>();
    public Venta() {
    }
    public Venta(String numserie, LocalDate fechaventa, String estado,
            String tipoPago, Cliente cliente, Empleado empleado) {
        this.numserie = numserie;
        this.fechaventa = fechaventa;
        this.estado = estado;
        this.tipoPago = tipoPago;
        this.cliente = cliente;
        this.empleado = empleado;
    }

    public Venta(int codventa, String numserie, LocalDate fechaventa,
            String estado, String tipoPago, Cliente cliente, Empleado empleado) {
        this.codventa = codventa;
        this.numserie = numserie;
        this.fechaventa = fechaventa;
        this.estado = estado;
        this.tipoPago = tipoPago;
        this.cliente = cliente;
        this.empleado = empleado;
    }
    public int getCodventa() {
        return codventa;
    }
    public void setCodventa(int codventa) {
        this.codventa = codventa;
    }
    public String getNumserie() {
        return numserie;
    }
    public void setNumserie(String numserie) {
        this.numserie = numserie;
    }
    public LocalDate getFechaventa() {
        return fechaventa;
    }
    public void setFechaventa(LocalDate fechaventa) {
        this.fechaventa = fechaventa;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public String getTipoPago() {
        return tipoPago;
    }
    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public Empleado getEmpleado() {
        return empleado;
    }
    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public ArrayList<VentaProducto> getListdetalleprod() {
        return listdetalleprod;
    }

    public void setListdetalleprod(ArrayList<VentaProducto> listdetalleprod) {
        this.listdetalleprod = listdetalleprod;
    }
    public boolean agregarProducto(VentaProducto nuevo) 
    {
        if (nuevo.getCantidad() > nuevo.getProducto().getStockActual()) {
              return false;
          }
          for (VentaProducto factprod : listdetalleprod) {

              if (factprod.getProducto().getCodProducto() == nuevo.getProducto().getCodProducto()) {

                  int nuevaCantidad = factprod.getCantidad() + nuevo.getCantidad();

                  if (nuevaCantidad > nuevo.getProducto().getStockActual()) 
                  {
                      return false;
                  }

                  factprod.setCantidad(nuevaCantidad);
                  return true;
              }
          }
          nuevo.setVenta(this);
          listdetalleprod.add(nuevo);
          return true;
    }
    public double Total() 
    {
        double total = 0;
        for (VentaProducto detalle : listdetalleprod) 
        {
            total += detalle.getCantidad() * detalle.getPrecioUnitario();
        }
        return total;
    }
    public DefaultTableModel mostrar()
    {
        String[] titulos = {"N°serie", "Nombre", "Precio", "Cantidad", "Sub Total"};

        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        for (VentaProducto detalle : listdetalleprod) {
            modelo.addRow(detalle.DatosTabla());
        }
        return modelo;
    }
        public boolean eliminarProducto(int fila) {
        if (fila < 0 || fila >= listdetalleprod.size()) {
            return false;
        }

        listdetalleprod.remove(fila);
        return true;
    }
}
