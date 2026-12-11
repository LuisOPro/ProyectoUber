public static void main(String[] args){
   // Car car = new Car("AMQ123", new Account("Luis Ortiz", "AND123"));
    //car.passenger = 4;
    //car.printDataCar();

    //Car car2 = new Car("QWE567", new Account("Eduardo Sanchez", "AND876"));
    //car2.passenger = 3;
    //car2.printDataCar();

    UberX uberX = new UberX("AMQ123", new Account("Andres Herrera", "AND123"), "Chevrolet", "Sonic");
    uberX.passenger = 4;
    uberX.printDataCar();

    UberPool uberPool = new UberPool("TYU567", new Account("Andrea Ferran", "AND765"), "Ford", "Fiesta");
    uberPool.passenger = 3;
    uberPool.printDataCar();

    // Marcas aceptadas: Marca -> (Modelo -> año minimo)
    Map<String, Map<String, Integer>> typeCarAccepted = Map.of(
            "Audi", Map.of("A6", 2018),
            "BMW", Map.of("Serie 5", 2019));

    ArrayList<String> seatsMaterial = new ArrayList<>(List.of("Piel", "Tela premium"));

}
//Proyecto primera version conectada