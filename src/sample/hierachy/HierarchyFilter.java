package sample.hierachy;

import java.util.ArrayList;
import java.util.function.Predicate;

public class HierarchyFilter {

    public static Hierarchy filter(Predicate<Integer> predicate, Hierarchy forest) {
        int size = forest.size();
        var ids = new ArrayList<Integer>(size);
        var depths = new ArrayList<Integer>(size);
        for (int i = 0; i < size; i++) {
            int nodeId = forest.nodeId(i);
            if (predicate.test(nodeId)) {
                ids.add(nodeId);
                depths.add(forest.nodeDepth(i));
            } else {
                i = findNextBranch(i, forest);
            }
        }
        return new ArrayBasedHierarchy(
                ids.stream().mapToInt(i->i).toArray(),
                depths.stream().mapToInt(i->i).toArray()
        );
    }

    private static int findNextBranch(int baseIndex, Hierarchy forest) {
        int size = forest.size();
        int baseDepth = forest.nodeDepth(baseIndex);
        int endIndex = size;
        for (int i = baseIndex + 1; i < size && endIndex == size; i++) {
            if (forest.nodeDepth(i) <= baseDepth) {
                endIndex = i - 1;
            }
        }
        return endIndex;
    }
}
