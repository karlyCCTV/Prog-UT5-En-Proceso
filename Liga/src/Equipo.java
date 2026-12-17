public class Equipo {
    private final int NUMMAXJUGADORES = 22;

    private String nombre;
    private String ciudad;
    private Jugador[] listaJugadores;

    public Equipo(String nombre, String ciudad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.listaJugadores = new Jugador[NUMMAXJUGADORES];
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public int getNumJugadores() {
        int i;
        for(i = 0;i<NUMMAXJUGADORES;i++) {
            if(listaJugadores[i] == null) {
                return i;
            }
        }
        i++;
        return i;
    }

    public void mostrarListaJugadores() {
        for (Jugador i: listaJugadores) {
            System.out.println(i.getNombre());
        }
    }

    public void adquirirJugador(Jugador jugador) {
        int i = getNumJugadores();
        if(i==NUMMAXJUGADORES) {
            System.out.println("El equipo esta lleno");
            return;
        }
        listaJugadores[i] = jugador;
    }

    public void venderJugador(String nombreJugador) {
        for(int i = 0; i<getNumJugadores(); i++) {
            if (listaJugadores[i].getNombre().equalsIgnoreCase(nombreJugador)) {
                listaJugadores[i] = null;
            }
        }
    }
}
