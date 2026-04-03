import java.util.Objects;
public class Intersection {
    String name;

    public Intersection(String name){
        this.name=name;
    }
    public String getName(){
        return this.name;
    }
    @Override
    public String toString(){
        return "Name "+this.name;
    }
    @Override
    public boolean equals(Object o){
        if(this==o)return true;
        if(o==null)return false;
        Intersection that=(Intersection) o;
        return Object.equals(name,that.name);
    }
    @Override
    public int hashCode(){
        return Objects.hash(name);
    }
}
