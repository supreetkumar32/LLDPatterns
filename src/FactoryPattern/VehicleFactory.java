package FactoryPattern;

class VehicleFactory {
    public static Vehicle getVehicle(String type) {
        if ("car".equalsIgnoreCase(type)) {
            return new Car();
        }

        if ("bike".equalsIgnoreCase(type)) {
            return new Bike();
        }

        throw new IllegalArgumentException("Unsupported vehicle type: " + type);
    }
}
