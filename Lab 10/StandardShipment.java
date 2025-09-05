public class StandardShipment implements Shipment{
    /*
     * Contrete Product: Standard Delivery (ค่าส่ง50)
     */
    @Override
    public String getInfo() {
        return "Standard Delivery";
    }

    @Override
    public double getCost() {
        return 50;
    }
}
