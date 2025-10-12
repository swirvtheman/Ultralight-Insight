public class Shelter extends GearItem {
    public Shelter(String name, int weightGrams) {
        super(name, weightGrams);
    }
    @Override
    public String category() { 
        return "Shelter"; 
    }   
    
}
