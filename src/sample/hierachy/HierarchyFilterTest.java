package sample.hierachy;

import org.junit.jupiter.api.Test;

import static java.util.Objects.requireNonNull;
import static org.assertj.core.api.Assertions.assertThat;
import static sample.hierachy.HierarchyFilter.filter;

class HierarchyFilterTest {

    @Test
    void testFilter() {
        // given
        var input = new ArrayBasedHierarchy(
                new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11},
                new int[]{0, 1, 2, 3, 1, 0, 1, 0, 1, 1, 2}
        );
        // when
        var result = filter(nodeId -> nodeId % 3 != 0 ,input);
        // then
        assertThat(result.formatString()).isEqualTo(new ArrayBasedHierarchy(
                new int[]{1, 2, 5, 8, 10, 11},
                new int[]{0, 1, 1, 0, 1, 2}
        ).formatString());
    }

    @Test
    void filter_allRoots() {
        // given
        var input = new ArrayBasedHierarchy(
                new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11},
                new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
        );
        // when
        var result = filter(nodeId -> nodeId % 3 != 0 ,input);
        // then
        assertThat(result.formatString()).isEqualTo(new ArrayBasedHierarchy(
                new int[]{1, 2, 4, 5, 7, 8, 10, 11},
                new int[]{0, 0, 0, 0, 0, 0, 0, 0}
        ).formatString());
    }

    @Test
    void filter_allChildren() {
        // given
        var input = new ArrayBasedHierarchy(
                new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11},
                new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10}
        );
        // when
        var result = filter(nodeId -> nodeId % 3 != 0 ,input);
        // then
        assertThat(result.formatString()).isEqualTo(new ArrayBasedHierarchy(
                new int[]{1, 2},
                new int[]{0, 1}
        ).formatString());
    }

    @Test
    void filter_allChildrenFirstDoesntMatch_emptyOutput() {
        // given
        var input = new ArrayBasedHierarchy(
                new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11},
                new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10}
        );
        // when
        var result = filter(nodeId -> nodeId != 1 ,input);
        // then
        assertThat(result.formatString()).isEqualTo(new ArrayBasedHierarchy(new int[]{}, new int[]{}).formatString());
    }

    @Test
    void filter_allMatches_same() {
        // given
        var input = new ArrayBasedHierarchy(
                new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11},
                new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10}
        );
        // when
        var result = filter(nodeId -> true, input);
        // then
        assertThat(result.formatString()).isEqualTo(input.formatString());
    }

    @Test
    void filter_noMatches_empty() {
        // given
        var input = new ArrayBasedHierarchy(
                new int[]{1, 2, 4, 5, 7, 8, 10, 11, 13, 14, 16},
                new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10}
        );
        // when
        var result = filter(nodeId -> false, input);
        // then
        assertThat(result.formatString()).isEqualTo(new ArrayBasedHierarchy(new int[]{}, new int[]{}).formatString());
    }

    @Test
    void filter_emptyInput_emptyOutput() {
        // given
        var input = new ArrayBasedHierarchy(
                new int[]{},
                new int[]{}
        );
        // when
        var result = filter(nodeId -> requireNonNull(nodeId) == 1, input);
        // then
        assertThat(result.formatString()).isEqualTo(input.formatString());
    }
}