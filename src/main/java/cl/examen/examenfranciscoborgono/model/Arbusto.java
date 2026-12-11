package cl.examen.examenfranciscoborgono.model;

public class Arbusto extends Planta implements Transportable{


    private static final int PRECIO_BASE = 15000;
    private static final double RECARGO_PESO = 1.2;
    private static final double RECARGO_TRANSPORTE = 1.3;
    private boolean necesitaTransporte;
    private String ubicacion;
    private double peso;

    public Arbusto(String codigo, String nombre, int stock, String ubicacion, double peso) {
        super(codigo, nombre, stock);
        setPeso(peso);
        setUbicacion(ubicacion);
    }


    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        if (ubicacion == null || ubicacion.isBlank()){
            throw new IllegalArgumentException("La ubicacion no puede ser nula ni estar vacia.");
        }
        this.ubicacion = ubicacion;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if(peso<0 || peso > 40){
            throw new IllegalArgumentException("El peso debe ser mayor a 0 y menor a 40.");
        }
        this.peso = peso;
    }

    @Override
    public double calcularCosto() {
        if (necesitaTransporte){
            if(this.peso >10){
                return (PRECIO_BASE* RECARGO_TRANSPORTE) * RECARGO_PESO;
            }
            return PRECIO_BASE * RECARGO_TRANSPORTE;
        }

        return PRECIO_BASE;
    }

    @Override
    public boolean requiereTransporte() {
        return this.necesitaTransporte;
    }

    @Override
    public void activarTransporte() {
        this.necesitaTransporte = true;

    }
}
