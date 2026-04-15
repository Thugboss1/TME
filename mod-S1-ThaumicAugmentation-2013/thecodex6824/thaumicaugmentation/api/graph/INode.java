// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.graph;

import java.util.Set;

public interface INode<Graph extends IGraph<Self, ?>, Self>
{
    Graph getGraph();
    
    void setGraph(final Graph p0);
    
    int getNumInputs();
    
    int getNumOutputs();
    
    int getMaxInputs();
    
    int getMaxOutputs();
    
    default void onConnected(final Self other) {
    }
    
    default void onDisconnected(final Self other) {
    }
    
    Set<Self> getInputs();
    
    Set<Self> getOutputs();
    
    boolean hasInput(final Self p0);
    
    boolean hasOutput(final Self p0);
    
    boolean addInput(final Self p0);
    
    boolean addOutput(final Self p0);
    
    boolean removeInput(final Self p0);
    
    boolean removeOutput(final Self p0);
}
