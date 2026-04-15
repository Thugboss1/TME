// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.capabilities;

import forestry.core.tiles.TilePowered;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.common.Optional;
import buildcraft.api.tiles.IHasWork;

@Optional.Interface(iface = "buildcraft.api.tiles.IHasWork", modid = "buildcraftlib")
public class HasWorkWrapper implements IHasWork
{
    @CapabilityInject(IHasWork.class)
    public static Capability<IHasWork> CAPABILITY_HAS_WORK;
    private final TilePowered self;
    
    public HasWorkWrapper(final TilePowered self) {
        this.self = self;
    }
    
    public boolean hasWork() {
        return this.self.hasWork();
    }
}
