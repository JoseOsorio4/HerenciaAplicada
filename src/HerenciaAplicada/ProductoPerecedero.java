package HerenciaAplicada;

public class ProductoPerecedero extends Producto {

    private String fechaVencimiento;

    public ProductoPerecedero(String nombre, String fecha) {
        super(nombre);
        this.fechaVencimiento = fecha;
    }

    public void estaVencido() {
        System.out.println("Verificar fecha: " + fechaVencimiento);
    }
}