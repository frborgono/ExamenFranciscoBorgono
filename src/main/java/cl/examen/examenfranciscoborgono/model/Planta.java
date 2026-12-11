package cl.examen.examenfranciscoborgono.model;

public abstract class Planta {
    //Este caso es basado en un vivero, esta es la clase abstracta de todas las planntas que se venden

    //Atributos basicos de cada planta

    private String codigo;
    private String nombre;
    private int stock;

    public Planta(String codigo,String nombre, int stock){
        setCodigo(codigo);
        setNombre(nombre);
        setStock(stock);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()){
            throw new IllegalArgumentException("El codigo no puede ser nulo ni estar vacio.");
        };
        this.codigo= codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede ser nulo ni vacio.");
        }
        this.nombre = nombre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0){
            throw new IllegalArgumentException("el Stock no puede ser negativo.");
        }
        this.stock = stock;
    }

    public abstract double calcularCosto();
    public String getTipo(){
        return getClass().getSimpleName();
    }
}
