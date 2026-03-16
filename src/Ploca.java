public class Ploca {
    private char[][] ploca = new char[3][3];

    public Ploca(){
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                ploca[i][j] = '-';
            }
        }
    }

    public void printPloca(){
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(ploca[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean postaviZnak(int redak, int stupac, char znak){
        if (ploca[redak][stupac] == '-') {
            ploca[redak][stupac] = znak;
            return true;
        }
        return false;
    }

    public boolean checkWinner(char znak){
        for (int i = 0; i < 3; i++) {
            if (ploca[i][0]==znak && ploca[i][1]==znak && ploca[i][2]==znak){
                return true;
            }
            if (ploca[0][i]==znak && ploca[1][i]==znak && ploca[2][i]==znak){
                return true;
            }
        }
        if (ploca[0][0]==znak && ploca[1][1]==znak && ploca[2][2]==znak){
            return true;
        }
        if (ploca[0][2]==znak && ploca[1][1]==znak && ploca[2][0]==znak){
            return true;
        }
        return false;
    }

    public boolean checkDraw(){
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (ploca[i][j] == '-') {
                    return false;
                }
            }
        }
        return true;
    }
}
