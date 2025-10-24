public class Main {
    public static void main(String[] args) {

        int resultado = EjemploFuncion.sumar(3, 5);
        System.out.println("La suma es: " + resultado);

        Persona p = new Persona();
        p.nombre = "Ana";
        p.saludar();

        Cuenta cuenta = new Cuenta();
        cuenta.depositar(100);
        System.out.println("Saldo actual: " + cuenta.getSaldo());

        int numero = 5;
        EjemploPaso.cambiarNumero(numero);
        System.out.println("Número después: " + numero); // no cambia

        Persona persona = new Persona();
        persona.nombre = "Amy";
        EjemploPaso.cambiarNombre(persona);
        System.out.println("Nombre después: " + persona.nombre); // cambia

        Mensajeria m = new Mensajeria();
        m.enviarMensaje("Hola!");
        m.enviarMensaje("Hola!", "Carlos");

        int suma = Calculadora.sumar(4, 2);
        Calculadora calc = new Calculadora();
        int resta = calc.restar(9, 3);
        System.out.println("Suma (función): " + suma);
        System.out.println("Resta (método): " + resta);

        Persona2 p2 = new Persona2();
        p2.presentarse();
    }
}
