import graphics.Color;
import graphics.Ellipse;

public class Lampadina {
    private int potenza;
    private int illuminazione;
    private String colore;
    private String nome;
    private String stato;
    private double x;
    private double y;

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

    public void posizionaDaNome() {
        if (this.nome == null) {
            return;
        }

        String stanza = this.nome.trim().toLowerCase();
        double xMin, xMax, yMin, yMax;

        if (stanza.startsWith("cucina") || stanza.startsWith("zona giorno")) {
            xMin = 145; xMax = 385;
            yMin = 50;  yMax = 450;
        } else if (stanza.startsWith("camera")) {
            xMin = 450; xMax = 680;
            yMin = 50;  yMax = 310;
        } else if (stanza.startsWith("bagno")) {
            xMin = 510; xMax = 685;
            yMin = 350; yMax = 485;
        } else if (stanza.startsWith("ingresso") || stanza.startsWith("corridoio")) {
            xMin = 135; xMax = 420;
            yMin = 360; yMax = 485;
        } else {
            return; // lascia le coordinate casuali iniziali se il nome non è riconosciuto
        }

        // Riduce i massimi di 50 così il cerchio 50x50 resta dentro il riquadro
        double maxX = Math.max(xMin, xMax - 50);
        double maxY = Math.max(yMin, yMax - 50);

        this.x = xMin + Math.random() * (maxX - xMin);
        this.y = yMin + Math.random() * (maxY - yMin);
    }

    @Override
    public String toString() {
        return "Nome: " + this.nome + ", Potenza: " + this.potenza + " Watt, Stato: " + stato + ", Intensità: " + this.illuminazione + ", Colore: " + this.colore;
    }
}