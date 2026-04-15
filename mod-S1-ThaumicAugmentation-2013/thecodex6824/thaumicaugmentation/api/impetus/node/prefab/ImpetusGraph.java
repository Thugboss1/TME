// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus.node.prefab;

import thecodex6824.thaumicaugmentation.api.graph.IGraph;
import thecodex6824.thaumicaugmentation.api.graph.INode;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusProvider;
import java.util.Iterator;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.ArrayDeque;
import java.util.Deque;
import javax.annotation.Nullable;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.HashMap;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import java.util.Map;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusGraph;

public class ImpetusGraph implements IImpetusGraph
{
    protected Map<DimensionalBlockPos, IImpetusNode> nodes;
    
    public ImpetusGraph() {
        this.nodes = new HashMap<DimensionalBlockPos, IImpetusNode>();
    }
    
    @Override
    public boolean addNode(final IImpetusNode node) {
        final IImpetusGraph graph = ((INode<IImpetusGraph, Self>)node).getGraph();
        if (graph != null && graph != this) {
            this.addAndMergeGraph(node);
            return true;
        }
        return this.nodes.put(node.getLocation(), node) == null;
    }
    
    @Override
    public boolean removeNode(final IImpetusNode node) {
        if (this.nodes.containsKey(node.getLocation())) {
            this.removeAndSplitGraph(node);
            return true;
        }
        return false;
    }
    
    @Override
    public int size() {
        return this.nodes.size();
    }
    
    @Override
    public Set<IImpetusNode> getNodes() {
        return (Set<IImpetusNode>)ImmutableSet.copyOf((Collection)this.nodes.values());
    }
    
    @Override
    public Set<IImpetusNode> getInputs(final IImpetusNode node) {
        return ((INode<Graph, IImpetusNode>)node).getInputs();
    }
    
    @Override
    public Set<IImpetusNode> getOutputs(final IImpetusNode node) {
        return ((INode<Graph, IImpetusNode>)node).getOutputs();
    }
    
    @Override
    public boolean addInput(final IImpetusNode node, final IImpetusNode input) {
        return ((INode<Graph, IImpetusNode>)node).addInput(input);
    }
    
    @Override
    public boolean addOutput(final IImpetusNode node, final IImpetusNode output) {
        return ((INode<Graph, IImpetusNode>)node).addOutput(output);
    }
    
    @Override
    public boolean removeInput(final IImpetusNode node, final IImpetusNode input) {
        return ((INode<Graph, IImpetusNode>)node).removeInput(input);
    }
    
    @Override
    public boolean removeOutput(final IImpetusNode node, final IImpetusNode output) {
        return ((INode<Graph, IImpetusNode>)node).removeOutput(output);
    }
    
    @Nullable
    @Override
    public IImpetusNode findNodeByPosition(final DimensionalBlockPos pos) {
        return this.nodes.get(pos);
    }
    
    @Nullable
    @Override
    public Deque<IImpetusNode> findPath(final IImpetusNode start, final IImpetusNode end) {
        if (start == end) {
            final ArrayDeque<IImpetusNode> ret = new ArrayDeque<IImpetusNode>(1);
            ret.add(start);
            return ret;
        }
        final Set<IImpetusNode> visited = Collections.newSetFromMap(new IdentityHashMap<IImpetusNode, Boolean>());
        final ArrayDeque<ArrayDeque<IImpetusNode>> toCheck = new ArrayDeque<ArrayDeque<IImpetusNode>>();
        final ArrayDeque<IImpetusNode> sPath = new ArrayDeque<IImpetusNode>();
        sPath.add(start);
        toCheck.add(sPath);
        visited.add(start);
        while (!toCheck.isEmpty()) {
            final ArrayDeque<IImpetusNode> currentPath = toCheck.poll();
            for (final IImpetusNode n : ((INode<Graph, IImpetusNode>)currentPath.getLast()).getOutputs()) {
                if (!visited.contains(n)) {
                    if (n == end) {
                        currentPath.add(n);
                        return currentPath;
                    }
                    final ArrayDeque<IImpetusNode> copy = new ArrayDeque<IImpetusNode>(currentPath);
                    copy.add(n);
                    toCheck.add(copy);
                    visited.add(n);
                }
            }
        }
        return null;
    }
    
    @Override
    public Set<IImpetusProvider> findDirectProviders(final IImpetusNode node) {
        final Set<IImpetusProvider> providers = Collections.newSetFromMap(new IdentityHashMap<IImpetusProvider, Boolean>());
        final Set<IImpetusNode> visited = Collections.newSetFromMap(new IdentityHashMap<IImpetusNode, Boolean>());
        final ArrayDeque<IImpetusNode> toCheck = new ArrayDeque<IImpetusNode>();
        toCheck.add(node);
        while (!toCheck.isEmpty()) {
            final IImpetusNode check = toCheck.pop();
            if (!visited.contains(check)) {
                visited.add(check);
                if (check != node && check instanceof IImpetusProvider) {
                    providers.add((IImpetusProvider)check);
                }
                else {
                    toCheck.addAll((Collection<?>)check.getInputs());
                }
            }
        }
        return providers;
    }
    
    protected void addAndMergeGraph(final IImpetusNode adding) {
        if (this.nodes.size() > ((INode<IImpetusGraph, Self>)adding).getGraph().size()) {
            final IImpetusGraph otherGraph = ((INode<IImpetusGraph, Self>)adding).getGraph();
            for (final IImpetusNode node : ((IGraph<IImpetusNode, Self>)otherGraph).getNodes()) {
                ((IGraph<IImpetusNode, Self>)otherGraph).removeNode(node);
                ((INode<ImpetusGraph, Self>)node).setGraph(this);
                this.nodes.put(node.getLocation(), node);
            }
        }
        else {
            final IImpetusGraph otherGraph = ((INode<IImpetusGraph, Self>)adding).getGraph();
            for (final IImpetusNode node : this.nodes.values()) {
                ((INode<IImpetusGraph, Self>)node).setGraph(otherGraph);
                ((IGraph<IImpetusNode, Self>)otherGraph).addNode(node);
            }
            this.nodes.clear();
        }
    }
    
    protected void removeAndSplitGraph(final IImpetusNode splitAt) {
        final Set<IImpetusNode> notify = Collections.newSetFromMap(new IdentityHashMap<IImpetusNode, Boolean>());
        notify.addAll(splitAt.getInputs());
        notify.addAll(splitAt.getOutputs());
        for (final IImpetusNode other : notify) {
            ((INode<Graph, IImpetusNode>)other).onDisconnected(splitAt);
        }
        this.nodes.remove(splitAt.getLocation());
        if (!this.nodes.isEmpty()) {
            final Map<IImpetusNode, Integer> tags = new IdentityHashMap<IImpetusNode, Integer>();
            int tag = 0;
            while (tags.size() < this.nodes.size()) {
                final ArrayDeque<IImpetusNode> toCheck = new ArrayDeque<IImpetusNode>();
                IImpetusNode node = null;
                toCheck.add(this.nodes.values().stream().filter(node -> !tags.containsKey(node)).findFirst().get());
                while (!toCheck.isEmpty()) {
                    node = toCheck.pop();
                    if (!tags.containsKey(node)) {
                        tags.put(node, tag);
                        toCheck.addAll((Collection<?>)node.getInputs());
                        toCheck.addAll((Collection<?>)node.getOutputs());
                    }
                }
                ++tag;
            }
            if (tag > 0) {
                for (int i = 0; i < tag; ++i) {
                    final int currentTag = i;
                    final ImpetusGraph newGraph = new ImpetusGraph();
                    tags.entrySet().removeIf(entry -> {
                        if (entry.getValue() == currentTag) {
                            newGraph.addNode((IImpetusNode)entry.getKey());
                            return true;
                        }
                        else {
                            return false;
                        }
                    });
                }
            }
        }
    }
}
