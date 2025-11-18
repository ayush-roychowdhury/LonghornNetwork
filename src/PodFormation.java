import java.util.*;

/**
 * Handles the formation of pods (small student groups) within the Longhorn Network.
 * A pod groups together students based on graph connectivity and can be used
 * for visualizations or further processing. This class does not compute connection
 * strengths itself, it only organizes students into pods using the StudentGraph.
 */
public class PodFormation {

    /**
     * Creates a new PodFormation instance using the provided student graph.
     *
     * @param graph the StudentGraph representing students and their weighted edges
     */
    public PodFormation(StudentGraph graph) {
        // Constructor
    }

    /**
     * Forms pods of the given size from the graph. The internal algorithm
     * is intentionally left unimplemented for this lab step.
     *
     * @param podSize the desired maximum number of students per pod
     */
    public void formPods(int podSize) {
        // Method signature only
    }
}
