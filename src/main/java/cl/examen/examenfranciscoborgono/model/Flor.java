package cl.examen.examenfranciscoborgono.model;

public class Flor extends Planta{
    private static final int RECARGO = 2;
    private static final int PRECIO_BASE = 3500;
    private boolean deTemporada;
    private String color;


    public Flor(String codigo, String nombre, int stock, boolean deTemporada, String color) {
        super(codigo, nombre, stock);
        setColor(color);
        setDeTemporada(deTemporada);

    }

    public boolean isDeTemporada() {
        return deTemporada;
    }

    public void setDeTemporada(boolean deTemporada) {
        this.deTemporada = deTemporada;
    }

    public String getColor() {

        return color;
    }

    public void setColor(String color) {
        if (color == null || color.isBlank()){
            throw new IllegalArgumentException("El color no puede ser nulo ni estar vacio.");
        }
        this.color = color;
    }

    //en el caso de flores quiero que se duplique el valor si es de temporada.
    @Override
    public double calcularCosto() {
        if(this.deTemporada){
            return PRECIO_BASE *RECARGO;
        }

        return PRECIO_BASE;

    }
}
