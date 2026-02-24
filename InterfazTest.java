public class InterfazTest {

    public static void main(String[] args) {
        Interfaz interfaz = new Interfaz() {
            @Override
            public float sumar(float numero1, float numero2) {
                return numero1 + numero2;
            }

            @Override
            public float sumar(float numero1, float numero2, float numero3) {
                return numero1 + numero2 + numero3;
            }

            @Override
            public float restar(float numero1, float numero2) {
                return numero1 - numero2;
            }

            @Override
            public float multiplicar(float numero1, float numero2) {
                return numero1 * numero2;
            }

            @Override
            public float dividir(float numero1, float numero2) {
                if (numero2 == 0) {
                    throw new ArithmeticException("División por cero");
                }
                return numero1 / numero2;
            }

            @Override
            public double potencia(float numero1, float numero2) {
                return Math.pow(numero1, numero2);
            }

            @Override
            public double raiz(float numero1) {
                if (numero1 < 0) {
                    throw new ArithmeticException("Raíz de un número negativo");
                }
                return Math.sqrt(numero1);
            }
        };

        // Pruebas
        try {
            System.out.println("Prueba sumar(2.0, 3.0): " + (interfaz.sumar(2.0f, 3.0f) == 5.0f));
            System.out.println("Prueba sumar(1.0, 2.0, 3.0): " + (interfaz.sumar(1.0f, 2.0f, 3.0f) == 6.0f));
            System.out.println("Prueba restar(3.0, 2.0): " + (interfaz.restar(3.0f, 2.0f) == 1.0f));
            System.out.println("Prueba multiplicar(2.0, 3.0): " + (interfaz.multiplicar(2.0f, 3.0f) == 6.0f));
            System.out.println("Prueba dividir(6.0, 3.0): " + (interfaz.dividir(6.0f, 3.0f) == 2.0f));
            System.out.println("Prueba dividir por cero:");
            try {
                interfaz.dividir(6.0f, 0.0f);
                System.out.println("Fallo: No lanzó excepción");
            } catch (ArithmeticException e) {
                System.out.println("Éxito: Lanzó excepción " + e.getMessage());
            }
            System.out.println("Prueba potencia(2.0, 3.0): " + (interfaz.potencia(2.0f, 3.0f) == 8.0));
            System.out.println("Prueba raiz(9.0): " + (interfaz.raiz(9.0f) == 3.0));
            System.out.println("Prueba raiz de número negativo:");
            try {
                interfaz.raiz(-9.0f);
                System.out.println("Fallo: No lanzó excepción");
            } catch (ArithmeticException e) {
                System.out.println("Éxito: Lanzó excepción " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("Error durante las pruebas: " + e.getMessage());
        }
    }
}