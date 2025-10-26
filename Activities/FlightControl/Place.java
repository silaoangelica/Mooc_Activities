package FlightControl;

public class Place {
    
    private Airplane airplane;
    private String departureAirportId;
    private String targetAirportId;

    public Place(String departureAirportId, String targetAirportId, Airplane airplane ){
        this.departureAirportId = departureAirportId;
        this.targetAirportId = targetAirportId;
        this.airplane = airplane;
    }

    public Airplane getAirplane(){
        return airplane;
    }

    public String getDepartureAirportId(){
        return departureAirportId;
    }

    public String getTargetAirportId(){
        return targetAirportId;
    }

    public String printPlaceInfo(){
        return airplane.getId() + " (" + airplane.getCapacity() + " capacity) " + "(" + departureAirportId + "-" + targetAirportId + ")";
    }

}
