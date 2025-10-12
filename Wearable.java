public class Wearable extends GearItem{
    public Wearable(String name, int weightGrams) {
        super(name, weightGrams);
    }
    @Override
    public String category() { 
        return "Wearable"; 
    }
    
}
