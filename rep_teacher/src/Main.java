import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean end = true;
        while (end) {
            try{
                int cod, ida;
                String hor, des="";
                double desc, total, tar=0;

                System.out.println("""
                        CÓDIGO      CIDADE          TARIFA     HORARIOS
                          1         Florianópolis   R$75,00    08:00, 14:00, 18:00
                          2         Porto Alegre    R$120,00   07:30, 13:00, 20:00
                          3         Curitiba        R$150,00   06:00, 12:00, 22:00
                          4         São Paulo       R$180,00   05:00, 11:00, 17:00, 23:00
                          5         Rio De Janeiro  R$220,00   06:30, 13:00, 19:00
                          6         Belo Horizonte  R$200,00   09:00, 12:00, 21:00
                        """);
                System.out.print("Digite o codigo do Destino\n: ");
                cod = sc.nextInt();
                sc.nextLine();
                System.out.print("Digite o horario desejado\n: ");
                hor = sc.nextLine();

                switch (cod){
                    case 1:
                        if(hor.equals("08:00")||hor.equals("14:00")||hor.equals("18:00")){
                            tar = 75.0;
                            des = "Florianópolis";
                        } else {
                            System.out.println("Horario Inválido");
                            return;
                        }
                        break;
                    case 2:
                        if(hor.equals("07:30")||hor.equals("13:00")||hor.equals("20:00")){
                            tar = 120.0;
                            des = "Porto Alegre";
                        } else {
                            System.out.println("Horario Inválido");
                            return;
                        }
                        break;
                    case 3:
                        if(hor.equals("06:00")||hor.equals("12:00")||hor.equals("22:00")){
                            tar = 150.0;
                            des = "Curitiba";
                        } else {
                            System.out.println("Horario Inválido");
                            return;
                        }
                        break;
                    case 4:
                        if(hor.equals("05:00")||hor.equals("11:00")||hor.equals("17:00")||hor.equals("23:00")) {
                            tar = 180.0;
                            des = "São Paulo";
                        } else {
                            System.out.println("Horario Inválido");
                            return;
                        }
                        break;
                    case 5:
                        if(hor.equals("06:30")||hor.equals("13:00")||hor.equals("19:00")){
                            tar = 220.0;
                            des = "Rio De Janeiro";
                        } else {
                            System.out.println("Horario Inválido");
                            return;
                        }
                        break;
                    case 6:
                        if(hor.equals("09:00")||hor.equals("12:00")||hor.equals("21:00")){
                            tar = 200.0;
                            des = "Belo Horizonte";
                        } else {
                            System.out.println("Horario Inválido");
                            return;
                        }
                        break;
                    default:
                        System.out.print("Destino inválido");
                        return;
                }
                System.out.print("Digite a idade do passageiro\n: ");
                ida = sc.nextInt();

                if (ida < 6){
                    desc = 1;
                } else if (ida >= 6 && ida <=17) {
                    desc = 0.5;
                } else if (ida >= 18 && ida <= 59) {
                    desc = 0.0;
                } else desc = 0.3;

                total = tar - (tar*desc);

                System.out.printf("""
                                      == Bilhete Rodoviaria ===================
                                      Destino: %s       Horario: %s
                                      Idade: %d
                                      Desconto Aplicado: %.0f%%
                                      Valor final: %.2f
                                      =========================================
                                      """
                        ,des,hor,ida,desc*100,total);
                System.out.print("Clique Enter para continuar...\n");
                sc.nextLine();
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Error as: "+e+"\n");
                sc.nextLine();
            }
        }
        sc.close();
    }
}
