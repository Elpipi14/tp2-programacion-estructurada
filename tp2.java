import java.util.Scanner;

public class tp2 {

    // ======= "variable global" =======
    static double DESCUENTO_ESPECIAL = 0.10;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== TP2 - Programación Estructurada (Java) ===");
            System.out.println("1) Verificación de Año Bisiesto");
            System.out.println("2) Determinar el Mayor de Tres Números");
            System.out.println("3) Clasificación de Edad");
            System.out.println("4) Calculadora de Descuento según categoría (A/B/C)");
            System.out.println("5) Suma de Números Pares (while, termina con 0)");
            System.out.println("6) Contador de Positivos, Negativos y Ceros (for 10 números)");
            System.out.println("7) Validación de Nota entre 0 y 10 (do-while)");
            System.out.println("8) Precio Final (función con impuesto y descuento)");
            System.out.println("9) Costo de Envío y Total de Compra (composición de funciones)");
            System.out.println("10) Actualización de stock");
            System.out.println("11) Descuento especial (variable global + local)");
            System.out.println("12) Arrays: modificación y reimpresión");
            System.out.println("13) Recursividad: imprimir array antes y después de modificar");
            System.out.println("0) Salir");
            System.out.print("Elegí una opción: ");

            int op;
            try {
                op = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Opción inválida.");
                continue;
            }

            switch (op) {
                case 1 -> punto1_bisiesto(sc);
                case 2 -> punto2_mayorTres(sc);
                case 3 -> punto3_clasificacionEdad(sc);
                case 4 -> punto4_descuentoCategoria(sc);
                case 5 -> punto5_sumaPares(sc);
                case 6 -> punto6_contadorPNC(sc);
                case 7 -> punto7_validacionNota(sc);
                case 8 -> punto8_precioFinal(sc);
                case 9 -> punto9_envioYTotal(sc);
                case 10 -> punto10_actualizarStock(sc);
                case 11 -> punto11_descuentoEspecial(sc);
                case 12 -> punto12_arraysModificacion();
                case 13 -> punto13_recursivo();
                case 0 -> {
                    System.out.println("¡Listo! Éxitos con la facu.");
                    sc.close();
                    return;
                }
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    // ======= 1. Verificación de Año Bisiesto =======
    static void punto1_bisiesto(Scanner sc) {
        System.out.print("Ingrese un año: ");
        int anio = Integer.parseInt(sc.nextLine().trim());
        boolean esBisiesto = (anio % 400 == 0) || (anio % 4 == 0 && anio % 100 != 0);
        if (esBisiesto) System.out.println("El año " + anio + " es bisiesto.");
        else System.out.println("El año " + anio + " no es bisiesto.");
    }

    // ======= 2. Mayor de tres números =======
    static void punto2_mayorTres(Scanner sc) {
        System.out.print("Ingrese el primer número: ");
        int a = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Ingrese el segundo número: ");
        int b = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Ingrese el tercer número: ");
        int c = Integer.parseInt(sc.nextLine().trim());
        int mayor = Math.max(a, Math.max(b, c));
        System.out.println("El mayor es: " + mayor);
    }

    // ======= 3. Clasificación de Edad =======
    static void punto3_clasificacionEdad(Scanner sc) {
        System.out.print("Ingrese su edad: ");
        int edad = Integer.parseInt(sc.nextLine().trim());
        String categoria;
        if (edad < 12) categoria = "Niño";
        else if (edad <= 17) categoria = "Adolescente";
        else if (edad <= 59) categoria = "Adulto";
        else categoria = "Adulto mayor";
        System.out.println("Eres un " + categoria + ".");
    }

    // ======= 4. Descuento por categoría =======
    static void punto4_descuentoCategoria(Scanner sc) {
        System.out.print("Ingrese el precio del producto: ");
        double precio = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Ingrese la categoría del producto (A, B o C): ");
        String cat = sc.nextLine().trim().toUpperCase();

        double descPorc;
        switch (cat) {
            case "A" -> descPorc = 10;
            case "B" -> descPorc = 15;
            case "C" -> descPorc = 20;
            default -> {
                System.out.println("Categoría inválida.");
                return;
            }
        }

        double descuento = precio * (descPorc / 100.0);
        double finalPrecio = precio - descuento;

        System.out.println("Descuento aplicado: " + descPorc + "%");
        System.out.println("Precio final: " + finalPrecio);
    }

    // ======= 5. Suma de números pares (while, termina con 0) =======
    static void punto5_sumaPares(Scanner sc) {
        int suma = 0;
        while (true) {
            System.out.print("Ingrese un número (0 para terminar): ");
            int n = Integer.parseInt(sc.nextLine().trim());
            if (n == 0) break;
            if (n % 2 == 0) suma += n;
        }
        System.out.println("La suma de los números pares es: " + suma);
    }

    // ======= 6. Contador de positivos, negativos y ceros (for 10 números) =======
    static void punto6_contadorPNC(Scanner sc) {
        int pos = 0, neg = 0, ceros = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            int n = Integer.parseInt(sc.nextLine().trim());
            if (n > 0) pos++;
            else if (n < 0) neg++;
            else ceros++;
        }
        System.out.println("Resultados:");
        System.out.println("Positivos: " + pos);
        System.out.println("Negativos: " + neg);
        System.out.println("Ceros: " + ceros);
    }

    // ======= 7. Validación de nota 0..10 (do-while) =======
    static void punto7_validacionNota(Scanner sc) {
        int nota;
        do {
            System.out.print("Ingrese una nota (0-10): ");
            nota = Integer.parseInt(sc.nextLine().trim());
            if (nota < 0 || nota > 10) {
                System.out.println("Error: Nota inválida. Ingrese una nota entre 0 y 10.");
            }
        } while (nota < 0 || nota > 10);
        System.out.println("Nota guardada correctamente.");
    }

    // ======= 8. Función: precio final con impuesto y descuento =======
    static void punto8_precioFinal(Scanner sc) {
        System.out.print("Ingrese el precio base del producto: ");
        double base = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Ingrese el impuesto en % (ej: 10 para 10%): ");
        double imp = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Ingrese el descuento en % (ej: 5 para 5%): ");
        double desc = Double.parseDouble(sc.nextLine().trim());

        double precioFinal = calcularPrecioFinal(base, imp / 100.0, desc / 100.0);
        System.out.println("El precio final del producto es: " + precioFinal);
    }

    static double calcularPrecioFinal(double precioBase, double impuesto, double descuento) {
        // PrecioFinal = PrecioBase + (PrecioBase*Impuesto) - (PrecioBase*Descuento)
        return precioBase + (precioBase * impuesto) - (precioBase * descuento);
    }

    // ======= 9. Composición de funciones: costo de envío + total =======
    static void punto9_envioYTotal(Scanner sc) {
        System.out.print("Ingrese el precio del producto: ");
        double precio = Double.parseDouble(sc.nextLine().trim());

        System.out.print("Ingrese el peso del paquete en kg: ");
        double peso = Double.parseDouble(sc.nextLine().trim());

        System.out.print("Ingrese la zona de envío (Nacional/Internacional): ");
        String zona = sc.nextLine().trim();

        double costoEnvio = calcularCostoEnvio(peso, zona);
        if (costoEnvio < 0) {
            System.out.println("Zona inválida.");
            return;
        }
        double total = calcularTotalCompra(precio, costoEnvio);

        System.out.println("El costo de envío es: " + costoEnvio);
        System.out.println("El total a pagar es: " + total);
    }

    static double calcularCostoEnvio(double peso, String zona) {
        if (zona.equalsIgnoreCase("Nacional")) return 5 * peso;
        if (zona.equalsIgnoreCase("Internacional")) return 10 * peso;
        return -1; // inválido
    }

    static double calcularTotalCompra(double precioProducto, double costoEnvio) {
        return precioProducto + costoEnvio;
    }

    // ======= 10. Actualización de stock =======
    static void punto10_actualizarStock(Scanner sc) {
        System.out.print("Ingrese el stock actual del producto: ");
        int stockActual = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Ingrese la cantidad vendida: ");
        int cantVendida = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Ingrese la cantidad recibida: ");
        int cantRecibida = Integer.parseInt(sc.nextLine().trim());

        int nuevoStock = actualizarStock(stockActual, cantVendida, cantRecibida);
        System.out.println("El nuevo stock del producto es: " + nuevoStock);
    }

    static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida) {
        // Correcto: NuevoStock = StockActual − CantidadVendida + CantidadRecibida
        return stockActual - cantidadVendida + cantidadRecibida;
    }

    // ======= 11. Descuento especial usando variable "global" =======
    static void punto11_descuentoEspecial(Scanner sc) {
        System.out.print("Ingrese el precio del producto: ");
        double precio = Double.parseDouble(sc.nextLine().trim());
        calcularDescuentoEspecial(precio);
    }

    static void calcularDescuentoEspecial(double precio) {
        double descuentoAplicado = precio * DESCUENTO_ESPECIAL; // variable local
        double finalConDescuento = precio - descuentoAplicado;
        System.out.println("El descuento especial aplicado es: " + descuentoAplicado);
        System.out.println("El precio final con descuento es: " + finalConDescuento);
    }

    // ======= 12. Arrays: modificación y reimpresión =======
    static void punto12_arraysModificacion() {
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        System.out.println("Precios originales:");
        for (double p : precios) System.out.println("Precio: $" + p);

        // Modificamos el 3er elemento (índice 2) a 129.99
        precios[2] = 129.99;

        System.out.println("Precios modificados:");
        for (double p : precios) System.out.println("Precio: $" + p);
    }

    // ======= 13. Recursividad: imprimir array antes y después de modificar =======
    static void punto13_recursivo() {
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        System.out.println("Precios originales:");
        imprimirRecursivo(precios, 0);

        // Modificar el 3er elemento (índice 2)
        precios[2] = 129.99;

        System.out.println("Precios modificados:");
        imprimirRecursivo(precios, 0);
    }

    static void imprimirRecursivo(double[] arr, int idx) {
        if (idx >= arr.length) return; // caso base
        System.out.println("Precio: $" + arr[idx]);
        imprimirRecursivo(arr, idx + 1); // paso recursivo
    }
}
