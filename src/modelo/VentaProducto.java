package modelo;
public class VentaProducto {
    private Producto producto;
    private Venta venta;
    private int cantidad;
    private double precioUnitario;
    private double valorTotal;
    public VentaProducto() {
    }
    public VentaProducto(Producto producto, int cantidad) {
        this.producto = producto;
        this.precioUnitario = producto.getPrecioUnitario();
        setCantidad(cantidad);
    }
    public VentaProducto(Producto producto, Venta factura,
            int cantidad, double precioUnitario) {
        this.producto = producto;
        this.venta = factura;
        this.precioUnitario = precioUnitario;
        setCantidad(cantidad);
    }
    public Producto getProducto() {
        return producto;
    }
    public void setProducto(Producto producto) {
        this.producto = producto;

        if (producto != null) {
            this.precioUnitario = producto.getPrecioUnitario();
            calcularSubtotal();
        }
    }
    public Venta getVenta() {
        return venta;
    }
    public void setVenta(Venta venta) {
        this.venta = venta;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        calcularSubtotal();
    }
    public double getPrecioUnitario() {
        return precioUnitario;
    }
    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
        calcularSubtotal();
    }
    public double getValorTotal() {
        return valorTotal;
    }
    private void calcularSubtotal() {
        this.valorTotal = precioUnitario * cantidad;
    }
    public Object[] DatosTabla() {
        return new Object[]{
            producto.getNumSerie(),
            producto.getNomProd(),
            precioUnitario,
            cantidad,
            valorTotal
        };
    }
}
