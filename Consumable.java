public class Consumable extends GearItem{
    public Consumable(String name, int weightGrams) {
        super(name, weightGrams);
    }
    @Override
    public String category() { 
        return "Consumable"; 
    }
    
}
