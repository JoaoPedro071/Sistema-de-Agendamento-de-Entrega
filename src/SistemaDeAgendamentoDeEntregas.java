import java.util.Scanner;
public class SistemaDeAgendamentoDeEntregas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String dia;
        boolean diaInvalido = true;
        String formatoHorario = "(09|1[0-7]):[0-5]\\d|18:00";
        do {
            System.out.println("Digite o melhor dia para entrega do produto: ");
            dia = sc.nextLine();
            switch (dia) {
                case "Domingo":
                    System.out.println("Não temos disponibilidade para entrega em final de semana!");
                    diaInvalido = true;
                    break;
                case "Segunda":
                    System.out.println("Disponibilidade de entrega das 09:00 às 18:00, digite o melhor horário para entrega:");
                    String horario = sc.nextLine();
                        if(!horario.matches(formatoHorario)) {
                            System.out.println("Horário inválido! Use o formato HH:MM (ex: 15:10):");
                            horario = sc.nextLine();
                        }
                    System.out.println("Entrega agendada para " + dia + " às " + horario);
                    diaInvalido = false;
                    break;
                case "Terça":
                    System.out.println("Disponibilidade de entrega das 09:00 às 18:00, digite o melhor horário para entrega:");
                    horario = sc.nextLine();
                        if(!horario.matches(formatoHorario)) {
                            System.out.println("Horário inválido! Use o formato HH:MM (ex: 15:10):");
                            horario = sc.nextLine();
                        }
                    System.out.println("Entrega agendada para " + dia + " às " + horario);
                    diaInvalido = false;
                    break;
                case "Quarta":
                    System.out.println("Disponibilidade de entrega das 09:00 às 18:00, digite o melhor horário para entrega:");
                    horario = sc.nextLine();
                        if(!horario.matches(formatoHorario)) {
                            System.out.println("Horário inválido! Use o formato HH:MM (ex: 15:10):");
                            horario = sc.nextLine();
                        }
                    System.out.println("Entrega agendada para " + dia + " às " + horario);
                    diaInvalido = false;
                    break;
                case "Quinta":
                    System.out.println("Disponibilidade de entrega das 09:00 às 18:00, digite o melhor horário para entrega:");
                    horario = sc.nextLine();
                        if(!horario.matches(formatoHorario)) {
                            System.out.println("Horário inválido! Use o formato HH:MM (ex: 15:10):");
                            horario = sc.nextLine();
                        }
                    System.out.println("Entrega agendada para " + dia + " às " + horario);
                    diaInvalido = false;
                    break;
                case "Sexta":
                    System.out.println("Disponibilidade de entrega das 09:00 às 18:00, digite o melhor horário para entrega:");
                    horario = sc.nextLine();
                        if(!horario.matches(formatoHorario)) {
                            System.out.println("Horário inválido! Use o formato HH:MM (ex: 15:10):");
                            horario = sc.nextLine();
                        }
                    System.out.println("Entrega agendada para " + dia + " às " + horario);
                    diaInvalido = false;
                    break;
                case "Sábado":
                    System.out.println("Final de semana!");
                    diaInvalido = true;
                    break;
                default:
                    System.out.println("Opção Inválida");
                    diaInvalido = true;
                    break;
            }
        } while (diaInvalido);
    }
}