public class GearItem {

    private String name;
    private int weightGrams;

    public GearItem(String name, int weightGrams) {
        if (name == null || name.trim().isEmpty()) {
            this.name = "Unnamed";
        } else {
            this.name = name.trim();
        }

        if (weightGrams < 0) {
            this.weightGrams = 1;
        } else {
            this.weightGrams = weightGrams;
        }
    }

    public String getName() {
        return name;
    }

    public int getWeightGrams() {
        return weightGrams;
    }

    public String category() {
        return "General";
    }

    public String format() {
        return "[" + category() + "] " + name + " (" + weightGrams + " g)";
    }

    @Override
    public String toString() {
        return format();
    }
}
