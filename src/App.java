public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Por favor, introduzca hora del día (0-23): ");
        int diaSemana = Integer.parseInt(System.console().readLine());
        if (diaSemana >= 6 && diaSemana <= 12) {
            System.out.println("Buenas dias");           
        } else if (diaSemana >= 13 && diaSemana <= 20) {
            System.out.println("Buenas tardes");
        } else {
            System.out.println("Buenas noches");
        } 
}
}