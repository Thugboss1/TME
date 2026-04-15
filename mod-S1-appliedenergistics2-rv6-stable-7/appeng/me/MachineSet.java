// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me;

import appeng.api.networking.IGridHost;
import appeng.api.networking.IMachineSet;
import appeng.api.networking.IGridNode;
import java.util.HashSet;

public class MachineSet extends HashSet<IGridNode> implements IMachineSet
{
    private static final long serialVersionUID = 3224660708327386933L;
    private final Class<? extends IGridHost> machine;
    
    MachineSet(final Class<? extends IGridHost> m) {
        this.machine = m;
    }
    
    @Override
    public Class<? extends IGridHost> getMachineClass() {
        return this.machine;
    }
}
