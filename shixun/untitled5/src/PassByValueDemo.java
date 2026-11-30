import com.sun.xml.internal.ws.api.model.wsdl.WSDLOutput;

public class PassByValueDemo {
    public static void main(String[] args) {
        int energy = 7;
        System.out.println("Calling method energy=" + energy);
        changeNumber(energy);
        System.out.println("Calling method after call energy=" + energy);
        Creature demoCreature = new Creature("Demo", 5, 50);
        System.out.println("Calling method demo's energy=" + demoCreature.name);
        changeObject(demoCreature);
        System.out.println("Calling method after call energy=" + demoCreature.name);
        System.out.println("Calling method before rebind name=" + demoCreature.name);
        rebind(demoCreature);
        System.out.println("Calling method after rebind name=" + demoCreature.name);

    }


    static void changeNumber(int value){
        System.out.println("Inside received number=" + value);
        value = 99;
        System.out.println("Inside changed number=" + value);

    }

    static void changeObject(Creature value){
        System.out.println("Inside received creature name=" + value.name);
        value.name = "New Name";
        System.out.println("inside changed creature name=" + value.name);
    }

    static  void rebind(Creature value){
        System.out.println("Rebind original creature=" + value.name);
        value = new Creature("Completely Different Creature",99,99);
        System.out.println("Rebind new creature=" + value.name);
    }
}
