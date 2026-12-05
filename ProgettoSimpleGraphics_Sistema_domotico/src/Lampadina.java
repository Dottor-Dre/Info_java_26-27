import graphics.Color;
import graphics.Ellipse;

public class Lampadina {
    private int potenza;
    private int illuminazione;
    private String colore;
    private String nome;
    private String stato;
    private double x = Math.random()*878;
    private double y = Math.random()*934;

    public Lampadina(int potenza ){
        this.potenza = potenza;
        this.illuminazione = 50;
        this.colore = "bianco";
        this.nome = "";
        this.stato = "spento";
    }

    public Lampadina(Lampadina l){
        this.potenza = l.potenza;
        this.illuminazione = l.illuminazione;
        this.colore = l.colore;
        this.stato = l.stato;
        this.nome = l.nome;
    }

    public void accendi(){
        this.stato = "acceso";
    }
    public void spegni(){
        this.stato = "spento";
    }
    public String getNome() {
        return nome;
    }
    public int getPotenza() {
        return potenza;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setColore(String colore) {
        this.colore = colore;
    }
    public void setStato(String stato) {
        this.stato = stato;
    }
    public void setIlluminazione(int illuminazione) {
        this.illuminazione = illuminazione;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getIlluminazione() {
        return illuminazione;
    }

    public void disegna(){
        Ellipse e = new Ellipse(x, y, 50, 50);

            if (stato.equals("acceso")) {
                switch (colore.toLowerCase()) {
                    case "bianco":
                        e.setColor(Color.WHITE);
                        break;
                    case "rosso":
                        e.setColor(Color.RED);
                        break;
                    case "verde":
                        e.setColor(Color.GREEN);
                        break;
                    case "blu":
                        e.setColor(Color.BLUE);
                        break;
                    case "giallo":
                        e.setColor(Color.YELLOW);
                        break;
                    default:
                        e.setColor(Color.WHITE);
                }
            } else {
                e.setColor(Color.GRAY);
            }

            e.fill();
        }

    @Override
    public String toString() {
        return "Nome: " + this.nome + ", Potenza: " + this.potenza + " Watt, Stato: " + stato + ", Intensità: " + this.illuminazione + ", Colore: " + this.colore;
    }
}