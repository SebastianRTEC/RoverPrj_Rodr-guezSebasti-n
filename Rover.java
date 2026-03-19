import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Rover {
  private String nombrePila;
  private int potenciaActual;
  private int potenciaInicial;
  private int posicionInicialEjeX;
  private int posicionInicialEjeY;
  private int posicionActualX;
  private int posicionActualY;
  private String codigoRover;
  private int deteccionesRealizadas;
  private int recargasDisponibles;
  private ArrayList<String> listaMandatosFallidos;
  private ArrayList<String> listaMandatosExitosos;
  private double costoDesplazamiento;
  private int recargasMaximas;
  private double costoDeteccion;

  public Rover(String pNombrePila, int pPotencia) {
    nombrePila = pNombrePila;
    potenciaActual = pPotencia;
    potenciaInicial = pPotencia;
    posicionInicialEjeX = 0;
    posicionInicialEjeY = 0;
    posicionActualX = 0;
    posicionActualY = 0;
    codigoRover = "RV-" + Math.abs((pNombrePila + System.nanoTime()).hashCode());
    deteccionesRealizadas = 0;
    recargasMaximas = 5;
    recargasDisponibles = recargasMaximas;
    listaMandatosFallidos = new ArrayList<>();
    listaMandatosExitosos = new ArrayList<>();
    costoDesplazamiento = 1.0;
    costoDeteccion = 1.0;
  }

  public Rover(String pNombrePila) {
    this(pNombrePila, 100);
  }

  public void desplazarDerecha() {
    if (validarDesplazamiento()) {
      posicionActualX++;
      potenciaActual -= (int) costoDesplazamiento;
      listaMandatosExitosos.add(
          "Desplazar derecha - " + determinarFechaHoraActual());
    } else {
      listaMandatosFallidos.add(
          "Desplazar derecha - " + determinarFechaHoraActual());
    }
  }

  public void desplazarIzquierda() {
    if (validarDesplazamiento()) {
      posicionActualX--;
      potenciaActual -= (int) costoDesplazamiento;
      listaMandatosExitosos.add(
          "Desplazar izquierda - " + determinarFechaHoraActual());
    } else {
      listaMandatosFallidos.add(
          "Desplazar izquierda - " + determinarFechaHoraActual());
    }
  }

  public void desplazarAbajo() {
    if (validarDesplazamiento()) {
      posicionActualY--;
      potenciaActual -= (int) costoDesplazamiento;
      listaMandatosExitosos.add(
          "Desplazar abajo - " + determinarFechaHoraActual());
    } else {
      listaMandatosFallidos.add(
          "Desplazar abajo - " + determinarFechaHoraActual());
    }
  }

  public void desplazarArriba() {
    if (validarDesplazamiento()) {
      posicionActualY++;
      potenciaActual -= (int) costoDesplazamiento;
      listaMandatosExitosos.add(
          "Desplazar arriba - " + determinarFechaHoraActual());
    } else {
      listaMandatosFallidos.add(
          "Desplazar arriba - " + determinarFechaHoraActual());
    }
  }

  public int getPotenciaDisponible() {
    return potenciaActual;
  }

  @Override
  public String toString() {
    return "Rover{"
        + "nombrePila='"
        + nombrePila
        + '\''
        + ", potenciaActual="
        + potenciaActual
        + ", potenciaInicial="
        + potenciaInicial
        + ", posicionInicial=("
        + posicionInicialEjeX
        + ", "
        + posicionInicialEjeY
        + ")"
        + ", posicionActual=("
        + posicionActualX
        + ", "
        + posicionActualY
        + ")"
        + ", codigoRover='"
        + codigoRover
        + '\''
        + ", deteccionesRealizadas="
        + deteccionesRealizadas
        + ", recargasDisponibles="
        + recargasDisponibles
        + ", listaMandatosFallidos="
        + listaMandatosFallidos
        + ", listaMandatosExitosos="
        + listaMandatosExitosos
        + ", costoDesplazamiento="
        + costoDesplazamiento
        + ", recargasMaximas="
        + recargasMaximas
        + ", costoDeteccion="
        + costoDeteccion
        + '}';
  }

  public int getPotenciaInicial() {
    return potenciaInicial;
  }

  public int getRecargasDisponibles() {
    return recargasDisponibles;
  }

  public int getCantidadDeteccionesRealizadas() {
    return deteccionesRealizadas;
  }

  public int getPosicionInicialX() {
    return posicionInicialEjeX;
  }

  public int getPosicionInicialY() {
    return posicionInicialEjeY;
  }

  public int getPosicionActualX() {
    return posicionActualX;
  }

  public int getPosicionActualY() {
    return posicionActualY;
  }

  public void recargarPotencia() {
    if (recargasDisponibles > 0) {
      potenciaActual = potenciaInicial;
      recargasDisponibles--;
      listaMandatosExitosos.add(
          "Recargar potencia - " + determinarFechaHoraActual());
    } else {
      listaMandatosFallidos.add(
          "Recargar potencia - " + determinarFechaHoraActual());
    }
  }

  public boolean validarDesplazamiento() {
    return potenciaActual >= (int) costoDesplazamiento;
  }

  public boolean detectarFuga() {
    if (potenciaActual >= (int) costoDeteccion) {
      potenciaActual -= (int) costoDeteccion;
      deteccionesRealizadas++;
      listaMandatosExitosos.add(
          "Detectar fuga - " + determinarFechaHoraActual());
      return true;
    }

    listaMandatosFallidos.add(
        "Detectar fuga - " + determinarFechaHoraActual());
    return false;
  }

  public boolean verificarPotencia() {
    return potenciaActual > 0;
  }

  public String determinarFechaHoraActual() {
    LocalDateTime fechaHoraActual = LocalDateTime.now();
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    return fechaHoraActual.format(formato);
  }
}