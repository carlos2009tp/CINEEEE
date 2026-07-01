import java.util.ArrayList;
import java.util.Scanner;
import java.awt.print.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // ================= DATOS =================
    static String[] peliculas = {
            "Spiderman", "Jurassic World", "Lilo & Stitch", "Minecraft",
            "Como entrenar a tu dragon", "Mision Imposible", "El Conjuro", "F1"
    };

    static String[] horarios = {
            "10:00 AM","2:00 PM", "4:30 PM", "7:00 PM", "9:30 PM"
    };

    static String[] asientos = {
            "General", "Preferencial", "VIP"
    };

    static double[] preciosAsiento = {
            15.0, 25.0, 40.0
    };

    static String[] combos = {
            "Canchita pequeña", "Canchita grande", "Gaseosa",
            "Nachos", "Hot Dog", "Combo Familiar"
    };

    static double[] preciosCombos = {
            5.0, 10.0, 6.0, 12.0, 8.0, 25.0
    };

    static ArrayList<String> historial = new ArrayList<String>();

    public static void main(String[] args) {

        int opcion;

        System.out.println("==============================================================");
        System.out.println("    ██████╗ ██╗███╗   ██╗███████╗███╗   ███╗ █████╗ ██╗  ██╗  ");
        System.out.println("   ██╔════╝ ██║████╗  ██║██╔════╝████╗ ████║██╔══██╗╚██╗██╔╝  ");
        System.out.println("   ██║      ██║██╔██╗ ██║█████╗  ██╔████╔██║███████║ ╚███╔╝   ");
        System.out.println("   ██║      ██║██║╚██╗██║██╔══╝  ██║╚██╔╝██║██╔══██║ ██╔██╗   ");
        System.out.println("   ╚██████╗ ██║██║ ╚████║███████╗██║ ╚═╝ ██║██║  ██║██╔╝ ██╗  ");
        System.out.println("    ╚═════╝ ╚═╝╚═╝  ╚═══╝╚══════╝╚═╝     ╚═╝╚═╝  ╚═╝╚═╝  ╚═╝  ");
        System.out.println("--------------------------------------------------------------");
        System.out.println("             SISTEMA DE VENTA DE ENTRADAS");
        System.out.println("                  ¡BIENVENIDO A CINEMAX!");
        System.out.println("--------------------------------------------------------------");
        System.out.println(" Disfruta de los mejores estrenos y compra tus entradas");
        System.out.println("        de forma rápida, fácil y segura.");
        System.out.println("==============================================================");
        System.out.println("\n");

        do {
            System.out.println("================================================");
            System.out.println("=========        MENÚ PRINCIPAL        =========");
            System.out.println("================================================");
            System.out.println(" ");
            System.out.println("1. COMPRAR ENTRADAS-----------|");
            System.out.println("2. VER CARTELERA--------------|");
            System.out.println("3. VER HORARIOS---------------|");
            System.out.println("4. VER ASIENTOS---------------|");
            System.out.println("5. VER COMBOS-----------------|");
            System.out.println("6. VER HISTORIAL--------------|");
            System.out.println("7. ACERCA DEL CINE------------|");
            System.out.println("8. SALIR----------------------|");
            System.out.println(" ");
            System.out.println("================================================");

            System.out.print("Seleccione: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1: comprarEntradas(); break;
                case 2: verCartelera(); break;
                case 3: verHorarios(); break;
                case 4: verAsientos(); break;
                case 5: verCombos(); break;
                case 6: verHistorial(); break;
                case 7: acercaDe(); break;
                case 8: System.out.println("Gracias por usar Cinemax."); break;
                default: System.out.println("Opción inválida.");
            }

        } while (opcion != 8);
    }

// ================= FUNCIONES =================

    public static void verCartelera() {
        for (int i = 0; i < peliculas.length; i++) {
            System.out.println((i + 1) + ". " + peliculas[i]);
        }
    }

    public static void verHorarios() {
        for (int i = 0; i < horarios.length; i++) {
            System.out.println((i + 1) + ". " + horarios[i]);
        }
    }

    public static void verAsientos() {
        for (int i = 0; i < asientos.length; i++) {
            System.out.println((i + 1) + ". " + asientos[i] + " S/" + preciosAsiento[i]);
        }
    }

    public static void verCombos() {
        for (int i = 0; i < combos.length; i++) {
            System.out.println((i + 1) + ". " + combos[i] + " S/" + preciosCombos[i]);
        }
    }

    public static void acercaDe() {
        System.out.println("Sistema académico de cine en Java.");
    }

    public static void verHistorial() {
        if (historial.size() == 0) {
            System.out.println("No hay ventas.");
        } else {
            for (int i = 0; i < historial.size(); i++) {
                System.out.println(historial.get(i));
            }
        }
    }

// ================= COMPRA =================

    public static void comprarEntradas() {

        sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        String dni;
        do {
            System.out.print("DNI (8 dígitos): ");
            dni = sc.next();
        } while (dni.length() != 8);

        int opP;
        do {
            verCartelera();
            System.out.print("Película: ");
            opP = sc.nextInt();
        } while (opP < 1 || opP > peliculas.length);

        int opH;
        do {
            verHorarios();
            System.out.print("Horario: ");
            opH = sc.nextInt();
        } while (opH < 1 || opH > horarios.length);

        int opA;
        do {
            verAsientos();
            System.out.print("Asiento: ");
            opA = sc.nextInt();
        } while (opA < 1 || opA > asientos.length);

        int cantidad;
        do {
            System.out.print("Cantidad: ");
            cantidad = sc.nextInt();
        } while (cantidad <= 0);

        double precioEntrada = preciosAsiento[opA - 1];

        // COMBOS
        double totalCombos = 0;
        String detalleCombos = "";

        System.out.print("¿Desea agregar combos? (SI/NO): ");
        String dc = sc.next().toUpperCase();

        if (dc.equals("SI")) {

            String seguir;

            do {

                int opc;

                do {
                    verCombos();

                    System.out.print("Seleccione un combo: ");
                    opc = sc.nextInt();

                    if (opc < 1 || opc > combos.length) {
                        System.out.println("Opción inválida. Intente nuevamente.");
                    }

                } while (opc < 1 || opc > combos.length);

                System.out.print("Cantidad del combo: ");
                int cc = sc.nextInt();

                if (cc > 0) {
                    totalCombos += preciosCombos[opc - 1] * cc;
                    detalleCombos += combos[opc - 1] + " x" + cc + "\n";
                } else {
                    System.out.println("La cantidad debe ser mayor que cero.");
                }

                do {
                    System.out.print("¿Desea agregar otro combo? (SI/NO): ");
                    seguir = sc.next().toUpperCase();

                    if (!seguir.equals("SI") && !seguir.equals("NO")) {
                        System.out.println("Respuesta inválida. Escriba SI o NO.");
                    }

                } while (!seguir.equals("SI") && !seguir.equals("NO"));

            } while (seguir.equals("SI"));
        }

        // CÁLCULOS
        double subtotal = (cantidad * precioEntrada) + totalCombos;
        double igv = subtotal * 0.18;
        double descuento = (cantidad > 5) ? subtotal * 0.10 : 0;
        double total = subtotal + igv - descuento;

        // RESUMEN
        System.out.println("\nTOTAL: S/" + total);

        System.out.println("1. Confirmar");
        System.out.println("2. Cancelar");

        int conf = sc.nextInt();

        if (conf == 1) {

            String boleta = "";
            boleta += "\n================ CINEMAX ================\n";
            boleta += "Cliente: " + nombre + "\n";
            boleta += "DNI: " + dni + "\n";
            boleta += "Película: " + peliculas[opP - 1] + "\n";
            boleta += "Horario: " + horarios[opH - 1] + "\n";
            boleta += "Asiento: " + asientos[opA - 1] + "\n";
            boleta += "Cantidad: " + cantidad + "\n";
            boleta += "----------------------------------------\n";
            boleta += "Entrada: S/" + (cantidad * precioEntrada) + "\n";
            boleta += detalleCombos;
            boleta += "----------------------------------------\n";
            boleta += "Subtotal: " + subtotal + "\n";
            boleta += "IGV: " + igv + "\n";
            boleta += "Descuento: " + descuento + "\n";
            boleta += "TOTAL: " + total + "\n";
            boleta += "========================================\n";

            System.out.println(boleta);

            historial.add(boleta);

            // 🔥 IMPRESIÓN REAL
            imprimirTicket(boleta);

        } else {
            System.out.println("Compra cancelada.");
        }
    }

// ================= IMPRESIÓN =================

    public static void imprimirTicket(final String texto) {

        PrinterJob job = PrinterJob.getPrinterJob();

        job.setPrintable(new Printable() {

            public int print(java.awt.Graphics g, PageFormat pf, int pageIndex) {

                if (pageIndex > 0) return NO_SUCH_PAGE;

                int y = 100;
                String[] lineas = texto.split("\n");

                for (int i = 0; i < lineas.length; i++) {
                    g.drawString(lineas[i], 100, y);
                    y += 15;
                }

                return PAGE_EXISTS;
            }
        });

        try {
            job.print();
        } catch (Exception e) {
            System.out.println("No se pudo imprimir.");
        }
    }

}