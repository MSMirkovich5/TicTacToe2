import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Ploca p = new Ploca();
        Igrac prvi = new Igrac("Križić", 'X');
        Igrac drugi = new Igrac("Kružić", 'O');
        Igrac trenutni = prvi;

        Scanner input = new Scanner(System.in);

        while(true){
            p.printPloca();
            System.out.println();
            System.out.println(trenutni.getIme() + " je na redu!");
            System.out.print("Izaberi redak (1,2,3): ");
            int redak = input.nextInt()-1;
            System.out.print("Izaberi stupac (1,2,3): ");
            int stupac = input.nextInt()-1;

            if (p.postaviZnak(redak,stupac, trenutni.getZnak())==true){
                if (p.checkWinner(trenutni.getZnak())==true){
                    p.printPloca();
                    System.out.println(trenutni.getIme() + " je pobijednik!");
                    break;
                }
                if (p.checkDraw()){
                    p.printPloca();
                    System.out.println("NERIJEŠENO!");
                    break;
                }

                if (trenutni==prvi){
                    trenutni=drugi;
                }
                else{
                    trenutni=prvi;
                }
            }
            else{
                System.out.println("Polje je okupirano!");
            }
        }
    }
}
