// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.graph;

import javax.annotation.Nullable;
import java.util.Deque;
import java.util.Set;

public interface IGraph<Node, Self>
{
    boolean addNode(final Node p0);
    
    boolean removeNode(final Node p0);
    
    int size();
    
    default boolean isEmpty() {
        return this.size() == 0;
    }
    
    Set<Node> getNodes();
    
    Set<Node> getInputs(final Node p0);
    
    Set<Node> getOutputs(final Node p0);
    
    boolean addInput(final Node p0, final Node p1);
    
    boolean addOutput(final Node p0, final Node p1);
    
    boolean removeInput(final Node p0, final Node p1);
    
    boolean removeOutput(final Node p0, final Node p1);
    
    @Nullable
    Deque<Node> findPath(final Node p0, final Node p1);
}
