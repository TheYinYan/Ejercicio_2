public class App {
    public static void main(String[] args) throws Exception {
        try {
        System.out.print("Por favor, introduzca hora del día (0-23): ");
        int diaSemana = Integer.parseInt(System.console().readLine());
        if (diaSemana >= 6 && diaSemana <= 12) {
            System.out.println("Buenas dias");           
        } else if (diaSemana >= 13 && diaSemana <= 20) {
            System.out.println("Buenas tardes");
        } else {
            System.out.println("Buenas noches");
        } 
        } catch (NumberFormatException e) {
        System.out.println("Introduce un numero entre 0-23");
        } catch (Exception e) {
        System.out.println("A habido un error inesperado");
        }
}
}