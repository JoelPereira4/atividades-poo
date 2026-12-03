package br.com.poo.modelo;

import java.util.Objects;

public class Ponto2D {
    private double x;
    private double y;

    public Ponto2D() {
        this.x = 0.0;
        this.y = 0.0;
    }

    public Ponto2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Ponto2D(Ponto2D outro) {
        if (outro != null) {
            this.x = outro.x;
            this.y = outro.y;
        } else {
            this.x = 0.0;
            this.y = 0.0;
        }
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void mover() {
        this.x = 0.0;
        this.y = 0.0;
    }

    public void mover(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void mover(Ponto2D outro) {
        if (outro != null) {
            this.x = outro.x;
            this.y = outro.y;
        }
    }

    public double distancia(Ponto2D outro) {
        double dx = this.x - outro.x;
        double dy = this.y - outro.y;
        return Math.hypot(dx, dy);
    }

    public Ponto2D clonar() {
        return new Ponto2D(this.x, this.y);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ponto2D)) {
            return false;
        }
        Ponto2D outro = (Ponto2D) obj;
        return Double.compare(this.x, outro.x) == 0 && Double.compare(this.y, outro.y) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
