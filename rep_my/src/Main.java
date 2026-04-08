import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean end = true;
        while (end) {
            try{
                double tarifa = 0;
                List<String> list_hor = new ArrayList<>();
                int ida, cod;
                String hor, porcentagem = "";
                String[] horarios = {
                        "1 / Florianopolis  -  R$75,00  - 08:00 | 14:00 | 18:00\n",
                        "2 / Porto Alegre   -  R$120,00 - 07:30 | 13:30 | 20:00\n",
                        "3 / Curitiba       -  R$150,00 - 06:00 | 12:00 | 22:00\n",
                        "4 / São Paulo      -  R$180,00 - 05:00 | 11:00 | 17:00 | 23:00\n",
                        "5 / Rio de Janeiro -  R$220,00 - 06:30 | 13:00 | 19:00\n",
                        "6 / Belo Horizonte -  R$200,00 - 09:00 | 15:00 | 21:00\n"
                };
                System.out.println("os destinos diponiveis são\n");
                for (String i: horarios){
                    System.out.print(i);
                }
                System.out.print("\nqual o cod do destino que deseja ir?\n: ");
                cod = sc.nextInt();
                switch (cod) {
                    case 1:
                        System.out.print(horarios[0].substring(22));
                        list_hor.addAll(List.of("08:00","14:00","18:00"));
                        tarifa = 75.00;
                        break;
                    case 2:
                        System.out.print(horarios[1].substring(22));
                        list_hor.addAll(List.of("07:30","13:00","20:00"));
                        tarifa = 120.00;
                        break;
                    case 3:
                        System.out.print(horarios[2].substring(22));
                        list_hor.addAll(List.of("06:00","12:00","22:00"));
                        tarifa = 150.00;
                        break;
                    case 4:
                        System.out.print(horarios[3].substring(22));
                        list_hor.addAll(List.of("05:00","11:00","17:00","23:00"));
                        tarifa = 180.00;
                        break;
                    case 5:
                        System.out.print(horarios[4].substring(22));
                        list_hor.addAll(List.of("06:30","13:00","19:00"));
                        tarifa = 220.00;
                        break;
                    case 6:
                        System.out.print(horarios[5].substring(22));
                        list_hor.addAll(List.of("09:00","15:00","21:00"));
                        tarifa = 200.00;
                        break;
                    default:
                        System.out.println("parece que o digito informado não esta no nosso banco de dados");
                        System.out.println("clique Enter para continuar");
                        sc.nextLine();
                        sc.nextLine();
                }
                System.out.print("\nSelecione um horario acima\n: ");
                hor = sc.next();
                if (list_hor.contains(hor)){
                    System.out.print("\nqual a sua idade?\n: ");
                    ida = sc.nextInt();
                    if (ida > 0){
                         if (ida < 6){
                            System.out.println("viagem com 50%");
                            double nd = tarifa * 0;
                            porcentagem = "100%";
                        } else if (ida >= 6 || ida <= 17 ) {
                            double nd = tarifa * 0.5;
                            porcentagem = "50%";
                        } else if (ida > 17 || ida <=59) {
                            double nd = tarifa * 1;
                            porcentagem = "0%";
                        } else if (ida > 59) {
                            double nd = tarifa * 0.7;
                            porcentagem = "30%";
                        }
                    } else {
                        System.out.println("!! idade invalida tente novamente !!");
                        System.out.println("Pressione Enter para continuar");
                        sc.nextLine();
                        sc.nextLine();
                    }
                    System.out.printf("""
                                      == Bilhete Rodoviaria ===================
                                      Destino: %s       Horario: %s
                                      Idade: %d
                                      Desconto Aplicado: %s
                                      Valor final: %.2f
                                      =========================================
                                      """
                                      ,horarios[cod-1].substring(3,18),hor,ida,porcentagem,tarifa);
                    end = false;
                } else {
                    System.out.println("!! horario invalido tente novamente !!\n\n");
                    System.out.println("Pressione Enter para continuar");
                    sc.nextLine();
                    sc.nextLine();
                }
            } catch (Exception e) {
                System.out.println("Error as: "+e);
                System.out.println("Pressione Enter para continuar");
                sc.nextLine();
                sc.nextLine();
            }
        }
        sc.close();
    }
}