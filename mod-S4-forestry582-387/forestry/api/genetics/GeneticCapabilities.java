// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public class GeneticCapabilities
{
    @CapabilityInject(IFilterLogic.class)
    public static Capability<IFilterLogic> FILTER_LOGIC;
}
