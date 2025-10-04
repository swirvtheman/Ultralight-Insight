import java.util.List;
import java.util.ArrayList;

public class GearList {
    private final ArrayList<GearItem> items;

    public GearList() {
        this.items = new ArrayList<>();
    }

    public void add(GearItem item) {
        if (item == null) {
            return;
        }
        items.add(item);
    }

    public int size() {
        return items.size();
    }

    public int totalWeight() {
        int total = 0;
        for (GearItem gi : items) {
            total += gi.getWeightGrams();
        }
        return total;

    }

    public List<GearItem> asListCopy() {
        return new ArrayList<>(items);
    }

    public String formatAll() {
        if (items.isEmpty()) {
            return "(no items)";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            sb.append(i + 1)
                    .append(". ")
                    .append(items.get(i).format());
            if (i < items.size() - 1) {
                sb.append(System.lineSeparator());
            }
        }
        return sb.toString();
    }

    public void sortByWeightAscending() {
        for (int i = 1; i < items.size(); i++) {
            GearItem key = items.get(i);
            int keyWeight = key.getWeightGrams();
            int j = i - 1;
            while (j >= 0 && items.get(j).getWeightGrams() > keyWeight) {
                items.set(j + 1, items.get(j));
                j--;

            }
            items.set(j + 1, key);
        }
    }

}
