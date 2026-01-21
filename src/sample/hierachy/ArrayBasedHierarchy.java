package sample.hierachy;

public class ArrayBasedHierarchy implements Hierarchy {
    @Override
    public int size() {
        return myDepths.length;
    }

    @Override
    public int nodeId(int index) {
        return myNodeIds[index];
    }

    @Override
    public int nodeDepth(int index) {
        return myDepths[index];
    }

    private final int[] myNodeIds;
    private final int[] myDepths;

    public ArrayBasedHierarchy(int[] myNodeIds, int[] myDepths) {
        this.myNodeIds = myNodeIds;
        this.myDepths = myDepths;
    }
}
