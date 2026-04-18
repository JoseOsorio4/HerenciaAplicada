package HerenciaAplicada;

public class Main {

    public static void main(String[] args) {

        System.out.println("1 PERSONA");
        Persona p = new Persona("Jose", 26);
        Docente d = new Docente("Carlos", 40, "Matemática");
        Estudiante e = new Estudiante("Ana", 20, "2025-01");

        p.mostrar();
        d.mostrar();
        e.mostrar();

        System.out.println("\n2 CUENTA");
        CuentaCorriente cc = new CuentaCorriente(100, 50);
        cc.retirar(120); // permitido
        cc.retirar(200); // excede

        System.out.println("\n3 PRODUCTO");
        ProductoPerecedero prod = new ProductoPerecedero("Leche", "2026-01-01");
        prod.estaVencido();

        System.out.println("\n4 TRANSPORTE");
        Bus bus = new Bus(40, "Ruta 5");
        bus.descripcion();

        System.out.println("\n5 EMPLEADO");
        Gerente g = new Gerente("Luis", 3000, 500);
        System.out.println("Salario gerente: " + g.calcularSalario());

        System.out.println("\n6 ANIMAL");
        Perro perro = new Perro();
        perro.hacerSonido();

        System.out.println("\n7 VEHICULO");
        Moto moto = new Moto("Yamaha", 120, 250);
        moto.mostrarInfo();

        System.out.println("\n8 FIGURAS");
        Rectangulo r = new Rectangulo(5, 3);
        Circulo c = new Circulo(2.5);

        System.out.println("Área rectángulo: " + r.calcularArea());
        System.out.println("Área círculo: " + c.calcularArea());

        System.out.println("\n9 LIBRO");
        LibroDigital ld = new LibroDigital("Java Pro", "Autor X", 15.5);
        ld.mostrarInfo();

        System.out.println("\n10 FACTURACIÓN");
        Cliente cliente = new Cliente("Jose", "12345");

        FacturaContado fc = new FacturaContado(1, cliente, 500, 50);
        fc.mostrar();

        System.out.println("--");

        FacturaCredito fcr = new FacturaCredito(2, cliente, 500, 100, 6);
        fcr.mostrar();
        fcr.mostrarCuotas();
    }
}