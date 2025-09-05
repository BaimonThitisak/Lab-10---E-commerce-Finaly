public class ExpressShipment implements Shipment{
    /*
     * Contrete Product: Express Deliver (ค่าส่ง150)
     */
    @Override
    public String getInfo() {
        return "Express Deliver";
    }

    @Override
    public double getCost() {
        return 150;
    }
}
