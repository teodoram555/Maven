import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class City {
    String name;
    Set<Intersection> intersections=new HashSet<>();
    List<Street>streets=new ArrayList<>();

    public void addIntersection(Intersection intersection){
        intersections.add(intersection);
    }
    public void addStreet(Street street){
        streets.add(street);
    }
}
