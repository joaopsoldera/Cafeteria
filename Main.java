import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("O'que deseja tomar hoje? ");
        String B = sc.nextLine();
        Bebida bebida;

        switch(B.toUpperCase()){
            case "CAFÉ EXPRESSO":
                bebida = new CafeExpresso();
                break;
            case "CAPPUCCINO":
                bebida = new Cappuccino();
                break;
            case "CHÁ":
                bebida = new Cha();
                break;
            default:
                System.out.println("Como nenhuma bebida válida foi selecionada, então o seu pedido será Café Expresso.");
                bebida = new CafeExpresso();
        }

        String opp;
        System.out.println("Deseja adicionar Canela (S ou N)? (2 reais)");
        opp = sc.nextLine();

        if (opp.equals("S")){
            bebida = new Canela(bebida);
        }

        System.out.println("Deseja adicionar Leite (S ou N)? (2 reais)");
        opp = sc.nextLine();

        if (opp.equals("S")){
            bebida = new Leite(bebida);
        }
        
        System.out.println("Deseja adicionar Chantilly (S ou N)? (5 reais)");
        opp = sc.nextLine();

        if (opp.equals("S")){
            bebida = new Chantilly(bebida);
        }

        System.out.println("Deseja adicionar Calda de Chocolate (S ou N)? (5 reais)");
        opp = sc.nextLine();

        if (opp.equals("S")){
            bebida = new CaldaChocolate(bebida);
        }

        System.out.printf("Preço final da sua bebida: %.2f%n", bebida.getPreco());

        sc.close();
    }
}
