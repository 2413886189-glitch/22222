import com.sun.xml.internal.ws.api.model.wsdl.WSDLOutput;

public class BuddyPair {
    public static void main(String[] args) {
        Buddy sunny = new Buddy("Sunny",7);
                Buddy cloud = new Buddy(" Cloud",4);
                System.out.println("Before:" + sunny.name + "=" + sunny.
                        energy + "," + cloud.name + "=" + cloud.energy);
        cloud.energy = sunny.energy + 3;
        System.out.println("Before:" + cloud.name + "=" + cloud.
                energy + "," + cloud.name + "=" + sunny.energy);
    }
}
class Buddy{
    String name;
    int energy;
    Buddy(String n,int e){
        this.name = n;
        this.energy = e;
    }
}