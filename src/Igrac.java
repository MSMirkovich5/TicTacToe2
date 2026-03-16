public class Igrac {
    private String ime;
    private char znak;

    public Igrac(String ime, char znak) {
        this.ime = ime;
        this.znak = znak;
    }
    public String getIme() {
        return ime;
    }
    public void setIme(String ime) {
        this.ime = ime;
    }
    public char getZnak() {
        return znak;
    }
    public void setZnak(char znak){
        this.znak = znak;
    }
}
