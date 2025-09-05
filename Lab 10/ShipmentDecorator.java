

/*
 * Abstract Decorator สำหรับห่อหุ้ม Shipment
 */
public abstract class ShipmentDecorator implements Shipment{
    protected Shipment wrappedShipment;

    public ShipmentDecorator(Shipment wrawrappedShipment){
        this.wrappedShipment = wrawrappedShipment;
    }
    
    @Override
    public String getInfo() {
        return wrappedShipment.getInfo();
    }

    @Override 
    public double getCost() {
        return wrappedShipment.getCost();
    }
}
