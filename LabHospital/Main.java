import controlador.HospitalManager;
import modelo.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HospitalManager manager = new HospitalManager();
        inicializarBaseDeDatos(manager);
        inicializarCitas(manager);

        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            mostrarMenu();
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
                
                try {
                    switch (opcion) {
                        case 1:
                            System.out.println(manager.generarReportePersonal());
                            break;
                        case 2:
                            System.out.println(manager.generarReportePagos());
                            break;
                        case 3:
                            editarPersonal(manager, scanner);
                            break;
                        case 4:
                            simularReagendamiento(manager, scanner);
                            break;
                        case 5:
                            System.out.println(manager.generarReporteCitas());
                            break;
                        case 6:
                            mostrarHistorial(manager, scanner);
                            break;
                        case 0:
                            System.out.println("Saliendo del sistema. Nos vemos!");
                            break;
                        default:
                            System.out.println("Opción inválida. Intente de nuevo, por favor.");
                    }
                } catch (Exception e) {
                    System.err.println("Hubo un error inesperado: " + e.getMessage());
                }
            } else {
                System.out.println("Entrada inválida. Por favor, ingrese un número.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }
    
    private static void mostrarMenu() {
        System.out.println("\nHospital Dr.Simi");
        System.out.println("1. Reporte de personal");
        System.out.println("2. Generar reporte de pagos");
        System.out.println("3. Editar base de datos del personal");
        System.out.println("4. Reagendamiento de cita");
        System.out.println("5. Reporte de citas");
        System.out.println("6. Mostrar historial de reagendamientos");
        System.out.println("0. Salir");
        System.out.print("Por favor, seleccione una opción: ");
    }

    private static void inicializarBaseDeDatos(HospitalManager manager) {
        DoctorGeneral doc1 = new DoctorGeneral("D001", "Dr. Lionel Messi", "Medicina Interna", 38, 50000.0, "Cardiología", 15, 500.0);
        doc1.setNumeroConsultasRealizadas(30);
        manager.agregarPersonal(doc1);
        
        DoctorGeneral doc2 = new DoctorGeneral("D002", "Dr. Cristiano Ronaldo", "Pediatría", 40, 45000.0, "Pediatría", 12, 450.0);
        doc2.setNumeroConsultasRealizadas(45);
        manager.agregarPersonal(doc2);

        Cirujano cir1 = new Cirujano("C001", "Dr. Robert Lewandowski", "Cirugía General", 37, 100000.0, "Laparoscópica", 8.0, 15000.0);
        cir1.setHorasCirugiaRealizadas(15.0);
        manager.agregarPersonal(cir1);

        Enfermero enf1 = new Enfermero("E001", "Enf. Kylian Mbappé", "Urgencias", 26, 30000.0, "Nocturno", "Nivel III");
        manager.agregarPersonal(enf1);

        Radiologo rad1 = new Radiologo("R001", "Rad. Lamine Yamal", "Radiología", 18, 40000.0, "TAC, RMN", 300.0);
        rad1.setEstudiosRealizados(120);
        manager.agregarPersonal(rad1);
        
        System.out.println("\nBase de Datos inicializada con 5 trabajadores");
    }

    private static void inicializarCitas(HospitalManager manager) {
        TrabajadorMedico messi = manager.buscarTrabajadorPorID("D001");
        TrabajadorMedico lewandoski = manager.buscarTrabajadorPorID("C001");
        
        manager.agregarCita(new CitaMedica("A001", "Paciente Madini", messi, "17-10-2025 10:00", "Consulta General"));
        manager.agregarCita(new CitaMedica("A002", "Paciente Nesta", messi, "17-10-2025 11:00", "Consulta General"));
        manager.agregarCita(new CitaMedica("B001", "Paciente Gerard", lewandoski, "17-10-2025 14:00", "Cirugía"));
        System.out.println("3 Citas iniciales creadas.");
    }

    private static void editarPersonal(HospitalManager manager, Scanner scanner) {
        System.out.println("\nEdición de personal");
        System.out.print("Ingrese ID del trabajador a editar (ej: D001, C001): ");
        String idEditar = scanner.nextLine();

        TrabajadorMedico t = manager.buscarTrabajadorPorID(idEditar);

        if (t != null) {
            System.out.println("Trabajador encontrado: " + t.getNombreCompleto());

            System.out.print("Ingrese el nuevo salario (Actual: " + t.getSalarioBase() + "): ");
            if (scanner.hasNextDouble()) {
                t.setSalarioBase(scanner.nextDouble());
                System.out.println("El salario se ha actualizado.");
            } else {
                System.out.println("Entrada de salario inválida.");
            }
            scanner.nextLine();

            if (t instanceof DoctorGeneral) {
                DoctorGeneral dg = (DoctorGeneral) t;
                System.out.print("Ingrese una nueva tarifa de Consulta (Actual: " + dg.getTarifaConsulta() + "): ");
                if (scanner.hasNextDouble()) {
                    dg.setTarifaConsulta(scanner.nextDouble());
                    System.out.println("La tarifa se ha actualizado.");
                }
                scanner.nextLine();
            } else if (t instanceof Cirujano) {
                Cirujano c = (Cirujano) t;
                System.out.print("Ingrese un nuevo bono (Actual: " + c.getBono() + "): ");
                if (scanner.hasNextDouble()) {
                    c.setBono(scanner.nextDouble());
                    System.out.println("El bono se ha actualizado.");
                }
                scanner.nextLine();
            }
            System.out.println("Edición completada");

        } else {
            System.out.println("Hubo un error, el trabajador con ID " + idEditar + " no se ha encontrado.");
        }
    }

    private static void simularReagendamiento(HospitalManager manager, Scanner scanner) {
        System.out.println("\nReagendamiento de cita por una emergencia");
        System.out.print("Ingrese el ID de la cita que desee reagendar (ej: A001): ");
        String idCita = scanner.nextLine();
        System.out.print("Ingrese una nueva fecha y hora (ej: 17-10-2025 08:00): ");
        String nuevaFecha = scanner.nextLine();

        String resultado = manager.reagendarCita(idCita, nuevaFecha);
        System.out.println(resultado);
    }

    private static void mostrarHistorial(HospitalManager manager, Scanner scanner) {
        System.out.println("\nHistorial de los cambios de citas");
        System.out.print("Ingrese ID de la cita para ver su historial: ");
        String idCita = scanner.nextLine();
        System.out.println(manager.generarHistorialReagendamientos(idCita));
    }
}