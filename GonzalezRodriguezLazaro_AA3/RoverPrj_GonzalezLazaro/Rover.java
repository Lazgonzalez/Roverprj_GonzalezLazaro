import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Rover
{
    private String nombreRover;
    private String codigoRover;
    private double potenciainicial;
    private double potenciaDisponible;

    private int posicionInicialY;
    private int posicionInicialX;
    private int posicionActualY;
    private int posicionActualX;

    private ArrayList<ArrayList<String>> movimientosExitosos;
    private ArrayList<ArrayList<String>> movimientosFallidos;

    private int cantidadRecargasRealizadas;
    private int cantidadDeteccionesRealizadas;

    private double costoDeteccion;
    private int recargasMaximas;
    private double costoMovimiento;

    private static int cantidadRoversCreados;
    private static ArrayList<Rover> todosLosRovers = new ArrayList<Rover>();

    public Rover(String nombreRover)
    {
        this(nombreRover, 100);
    }

    public Rover(String nombreRover, double potenciainicial)
    {
        this.nombreRover = nombreRover;
        this.potenciainicial = potenciainicial;
        this.potenciaDisponible = potenciainicial;

        posicionInicialY = 0;
        posicionInicialX = 0;
        posicionActualY = 0;
        posicionActualX = 0;

        movimientosExitosos = new ArrayList<ArrayList<String>>();
        movimientosFallidos = new ArrayList<ArrayList<String>>();

        cantidadRecargasRealizadas = 0;
        cantidadDeteccionesRealizadas = 0;

        costoDeteccion = 0.25;
        recargasMaximas = 5;
        costoMovimiento = 0.5;
        cantidadRoversCreados++;
        codigoRover = generarCodigoRover();
        todosLosRovers.add(this);
    }
    
    private String generarCodigoRover(){
    
        return "Rover" + cantidadRoversCreados;
    }
    
    public String consultarPosicionActual(){
    
        return "(" + posicionActualX + "," + posicionActualY + ")";
    }
    
    public double getPotenciaDisponible(){
    
        return potenciaDisponible;
    }
    
    public static int getCantidadRoversCreados(){
    
        return cantidadRoversCreados;
    }
    
    public static String getInformacionTodosLosRovers()
    {
        String informacion = "";
    
        for (Rover rover : todosLosRovers)
        {
            informacion = informacion + rover.toString() + "\n";
        }
        return informacion;
    }
    
    public String toString(){
        return "Codigo Rover: " + codigoRover +
               " | Nombre Rover: " + nombreRover +
               " | Potencia Inicial: " + potenciainicial +
               " | Potencia Disponible: " + potenciaDisponible +
               " | Posicion Inicial: (" + posicionInicialX + "," + posicionInicialY + ")" +
               " | Posicion Actual: (" + posicionActualX + "," + posicionActualY + ")" +
               " | Recargas Realizadas: " + cantidadRecargasRealizadas +
               " | Detecciones Realizadas: " + cantidadDeteccionesRealizadas;
        }
        
    private boolean validarPotenciaRequerida(){
        double potenciaNecesaria = costoMovimiento + costoDeteccion;
        if (potenciaDisponible >= potenciaNecesaria){
            return true;
        }
        
        return false;
    }
    
    private boolean validarRecarga(){
        if (cantidadRecargasRealizadas < recargasMaximas)
        {
            return true;
        }
    
        return false;
        }
    
    private String determinarFechaHoraActual(){
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return ahora.format(formato);
    }
    
    private void registrarMovimiento(String tipoMovimiento, String estadoMovimiento){
        ArrayList<String> movimiento = new ArrayList<String>();
    
        movimiento.add(determinarFechaHoraActual());
        movimiento.add(tipoMovimiento);
        movimiento.add(estadoMovimiento);
    
        if (estadoMovimiento.equals("Exitoso"))
        {
            movimientosExitosos.add(movimiento);
        }
        else
        {
            movimientosFallidos.add(movimiento);
        }
    }
    
    private boolean detectarFuga(){
        cantidadDeteccionesRealizadas++;
        potenciaDisponible = potenciaDisponible - costoDeteccion;
    
        double numeroAleatorio = Math.random();
    
        if (numeroAleatorio >= 0.5)
        {
            return true;
        }
    
        return false;
    }
    
    public void moverIzquierda(){
        if (!validarPotenciaRequerida())
        {
            registrarMovimiento("Mover Izquierda", "Fallido");
            return;
        }
    
        if (detectarFuga())
        {
            registrarMovimiento("Mover Izquierda", "Fallido");
            return;
        }
    
        posicionActualX--;
        potenciaDisponible -= costoMovimiento;
    
        registrarMovimiento("Mover Izquierda", "Exitoso");
    }
    
    public void moverDerecha(){
        if (!validarPotenciaRequerida())
        {
            registrarMovimiento("Mover Derecha", "Fallido");
            return;
        }
    
        if (detectarFuga())
        {
            registrarMovimiento("Mover Derecha", "Fallido");
            return;
        }
    
        posicionActualX++;
        potenciaDisponible -= costoMovimiento;
    
        registrarMovimiento("Mover Derecha", "Exitoso");
    }
    
    public void moverAdelante(){
        if (!validarPotenciaRequerida())
        {
            registrarMovimiento("Mover Adelante", "Fallido");
            return;
        }
    
        if (detectarFuga())
        {
            registrarMovimiento("Mover Adelante", "Fallido");
            return;
        }
    
        posicionActualY++;
        potenciaDisponible -= costoMovimiento;
    
        registrarMovimiento("Mover Adelante", "Exitoso");
    }
    
    public void moverAtras(){
        if (!validarPotenciaRequerida())
        {
            registrarMovimiento("Mover Atras", "Fallido");
            return;
        }
    
        if (detectarFuga())
        {
            registrarMovimiento("Mover Atras", "Fallido");
            return;
        }
    
        posicionActualY--;
        potenciaDisponible -= costoMovimiento;
    
        registrarMovimiento("Mover Atras", "Exitoso");
    }
    
    public void recargarUnidadesPotencia(double unidades){
        if (!validarRecarga())
        {
            return;
        }
    
        potenciaDisponible += unidades;
        cantidadRecargasRealizadas++;
    }
}

    