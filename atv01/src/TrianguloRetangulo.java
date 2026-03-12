public class TrianguloRetangulo {
    double h, c1, c2;

    public TrianguloRetangulo(double c1, double c2) {
        this.c1 = c1;
        this.c2 = c2;
        this.h = CalculaHipotenusa(c1, c2);
    }

    public double CalculaHipotenusa(double c1, double c2) {
        double hCalculada = Math.sqrt(Math.pow(c1, 2) + Math.pow(c2, 2));
        return hCalculada;
    }

    public double CalculaArea(double c1, double c2) {
        double area = (c1 * c2) / 2.0;
        return area;
    }
}