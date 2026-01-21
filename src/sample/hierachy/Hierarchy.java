package sample.hierachy;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public interface Hierarchy {
    int size();

    int nodeId(int index);

    int nodeDepth(int index);

    default String formatString() {
        return IntStream.range(0, size()).mapToObj(i -> "%s:%s".formatted(nodeId(i), nodeDepth(i)))
                .collect(Collectors.joining(", ", "[", "]"));
    }
}
