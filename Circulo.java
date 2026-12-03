public class Circulo {
    private int raio;
    private Ponto origem;

    public Circulo(Ponto origem, int raio) {
        this.origem = origem;
        this.raio = raio;
    }
    

    public Circulo(int raio, int x, int y) {
        this.origem = new Ponto(x, y);
        this.raio = raio;
    }

    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    public double calcularCircunferencia() {
        return 2 * Math.PI * raio;
    }

    public int getRaio() {
        return raio;
    }

    public void setRaio(int raio) {
        this.raio = raio;
    }

    public Ponto getOrigem() {
        return origem;
    }

    public void setOrigem(Ponto origem) {
        this.origem = origem;
    }
}
