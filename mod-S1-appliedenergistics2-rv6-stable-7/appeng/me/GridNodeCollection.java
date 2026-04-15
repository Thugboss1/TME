// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me;

import java.util.Set;
import java.util.Iterator;
import appeng.api.networking.IGridHost;
import java.util.Map;
import appeng.api.networking.IGridNode;
import appeng.api.util.IReadOnlyCollection;

public class GridNodeCollection implements IReadOnlyCollection<IGridNode>
{
    private final Map<Class<? extends IGridHost>, MachineSet> machines;
    
    public GridNodeCollection(final Map<Class<? extends IGridHost>, MachineSet> machines) {
        this.machines = machines;
    }
    
    @Override
    public Iterator<IGridNode> iterator() {
        return new GridNodeIterator(this.machines);
    }
    
    @Override
    public int size() {
        int size = 0;
        for (final Set<IGridNode> o : this.machines.values()) {
            size += o.size();
        }
        return size;
    }
    
    @Override
    public boolean isEmpty() {
        for (final Set<IGridNode> o : this.machines.values()) {
            if (!o.isEmpty()) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean contains(final Object maybeGridNode) {
        boolean doesContainNode;
        if (maybeGridNode instanceof IGridNode) {
            final IGridNode node = (IGridNode)maybeGridNode;
            final IGridHost machine = node.getMachine();
            final Class<? extends IGridHost> machineClass = machine.getClass();
            final MachineSet machineSet = this.machines.get(machineClass);
            doesContainNode = (machineSet != null && machineSet.contains(maybeGridNode));
        }
        else {
            doesContainNode = false;
        }
        return doesContainNode;
    }
}
