package EstacionRecargaElectrica;

import java.util.UUID;


public class EstacionRecarga {

  
    private int id; // 1, 2, 3
      //Identificador universal
    private UUID uuid = UUID.randomUUID();
    //kWh
    private int energiaDisponible;
    
    private double preciokWh;

     public EstacionRecarga() {
        
    }

    public EstacionRecarga(int id, UUID uuid, int energiaDisponible, double preciokWh) {
      this.id = id;
      this.uuid = uuid;
      this.energiaDisponible = energiaDisponible;
      this.preciokWh = preciokWh;
    }

    public int getId() {
      return id;
    }

    public void setId(int id) {
      this.id = id;
    }

    public UUID getUuid() {
      return uuid;
    }

    public void setUuid(UUID uuid) {
      this.uuid = uuid;
    }

    public int getEnergiaDisponible() {
      return energiaDisponible;
    }

    public void setEnergiaDisponible(int energiaDisponible) {
      this.energiaDisponible = energiaDisponible;
    }

    public double getPreciokWh() {
      return preciokWh;
    }

    public void setPreciokWh(double preciokWh) {
      this.preciokWh = preciokWh;
    }

    @Override
    public int hashCode() {
      final int prime = 31;
      int result = 1;
      result = prime * result + ((uuid == null) ? 0 : uuid.hashCode());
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
      EstacionRecarga other = (EstacionRecarga) obj;
      if (uuid == null) {
        if (other.uuid != null)
          return false;
      } else if (!uuid.equals(other.uuid))
        return false;
      return true;
    }

    @Override
    public String toString() {
      return "EstacionRecarga [id=" + id + ", uuid=" + uuid + ", energiaDisponible=" + energiaDisponible
          + ", preciokWh=" + preciokWh + "]";
    }

    public void cargar(VehiculoElectrico vehiculoElectrico, int kWhCarga) {

      System.out.println("Cargando " + kWhCarga + " en " + vehiculoElectrico + "...");
      //Ah
      int capacidadMaximaVehiculo = vehiculoElectrico.getCapacidadMaximaBateria();
      int capacidadMaximaVehiculoKWh = vehiculoElectrico.getBatMaximaKWh();

      //kWh
      int energiaDisponibleVehiculo = vehiculoElectrico.getEnergiaDisponible();

      if (kWhCarga > this.energiaDisponible) {
        System.out.println(kWhCarga + " está por encima de la energía disponible " + this.energiaDisponible);
        kWhCarga = this.energiaDisponible;
      }

      int cargaRestanteVehiculo = capacidadMaximaVehiculo - energiaDisponibleVehiculo;
      if ( kWhCarga > cargaRestanteVehiculo) {
        System.out.println(kWhCarga + " determinada es superior a la carga restante en el vehículo " + cargaRestanteVehiculo);
        kWhCarga = cargaRestanteVehiculo;

      }

      this.energiaDisponible -= kWhCarga;
      vehiculoElectrico.setEnergiaDisponible(vehiculoElectrico.getEnergiaDisponible() + kWhCarga);

    }
    
}
