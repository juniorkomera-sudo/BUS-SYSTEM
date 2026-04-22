package corestructure;

public class BusFactory {

    public static BusManager createBus(String type) {

        switch (type.toLowerCase()) {


            case "city":
                return new CityBus(
                        "1", 40,"CityBus",
                        "Diesel", "Kigali",
                        "Active", "John",
                        "CB123", "Route1",
                        true
                );


            case "electric":
                return new ElectricBus(
                        "2", 30,"ElectricBus",
                        "Electric", "Kigali", "Active",
                        "Mike", "EB456", "Route2",
                        500
                );


            case "express":
                return new ExpressBus(
                        "3", 45,"ExpressBus",
                        "Diesel", "Kigali", "Active",
                        "Daniel", "EX789",
                        "Route3",
                        120
                );


            case "luxury":
                return new LuxuryBus(
                        "4", 35,"LuxuryBus",
                        "Diesel", "Kigali", "Active", "Chris",
                        "LX321", "Route4",
                        true
                );


            case "school":
                return new SchoolBus(
                        "5", 50,"SchoolBus",
                        "Diesel", "Kigali", "Active",
                        "Paul", "SC654",
                        "Route5", "Green Hills School"
                );


            case "tourist":
                return new TouristBus(
                        "6", 38,"TouristBus",
                        "Diesel", "Kigali", "Active",
                        "Eric", "TR987",
                        "Route6",
                        true
                );


            default:
                throw new IllegalArgumentException("Invalid bus type! Choose: city, electric, express, luxury, school, tourist");
        }
    }
}

