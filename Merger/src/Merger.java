import java.util.ArrayList;
import java.util.List;

public class Merger {

    public List<Integer> mergeSorted(List<Integer> list1, List<Integer> list2) throws IllegalArgumentException {
        validateStrictlySorted(list1);
        validateStrictlySorted(list2);

        List<Integer> result = new ArrayList<>();
        int i = 0;
        int j = 0;

        while (i < list1.size() && j < list2.size()) {
            int a = list1.get(i);
            int b = list2.get(j);

            if (a < b) {
                result.add(a);
                i++;
            } else if (b < a) {
                result.add(b);
                j++;
            } else {
                result.add(a);
                i++;
                j++;
            }
        }

        while (i < list1.size()) {
            result.add(list1.get(i++));
        }

        while (j < list2.size()) {
            result.add(list2.get(j++));
        }

        return result;
    }

    private void validateStrictlySorted(List<Integer> list) {
        if (list == null) {
            throw new IllegalArgumentException("List cannot be null");
        }
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) <= list.get(i - 1)) {
                throw new IllegalArgumentException("List must be strictly sorted without duplicates");
            }
        }
    }
}