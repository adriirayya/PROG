package EstacionRecargaElectrica;


public class VehiculoElectrico {
public static final int VOLTAJE = 400;
    //Formato de matrícula NNNN LLL, LL NNNN LL, y otros formatos internacionales
    private String matricula;

    //se mide en Ah y se va expresar en entero
    private int capacidadMaximaBateria;

    //se mide en kWh, existe fórmula que relaciona Ah con kWh
    private int energiaDisponible;
    
    public VehiculoElectrico() {
        
    }

    public VehiculoElectrico(String matricula, int capacidadMaximaBateria, int energiaDisponible) {
        this.matricula = matricula;
        this.capacidadMaximaBateria = capacidadMaximaBateria;
        this.energiaDisponible = energiaDisponible;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public int getCapacidadMaximaBateria() {
        return capacidadMaximaBateria;
    }

    public int getBatMaximaKWh () {
        return (this.capacidadMaximaBateria*VOLTAJE)/1000;
    }

    public void setCapacidadMaximaBateria(int capacidadMaximaBateria) {
        this.capacidadMaximaBateria = capacidadMaximaBateria;
    }

    public int getEnergiaDisponible() {
        return energiaDisponible;
    }

    public void setEnergiaDisponible(int energiaDisponible) {
        this.energiaDisponible = energiaDisponible;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((matricula == null) ? 0 : matricula.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        VehiculoElectrico other = (VehiculoElectrico) obj;
        if (matricula == null) {
            if (other.matricula != null)
                return false;
        } else if (!matricula.equals(other.matricula))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "VehiculoElectrico [matricula=" + matricula + ", capacidadMaximaBateria=" + capacidadMaximaBateria
                + ", energiaDisponible=" + energiaDisponible + "]";
    }

}
