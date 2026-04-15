// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.container;

import appeng.fluids.util.IAEFluidTank;
import appeng.api.implementations.IUpgradeableHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.fluids.parts.PartSharedFluidBus;

public class ContainerFluidIO extends ContainerFluidConfigurable
{
    private final PartSharedFluidBus bus;
    
    public ContainerFluidIO(final InventoryPlayer ip, final PartSharedFluidBus te) {
        super(ip, te);
        this.bus = te;
    }
    
    @Override
    public IAEFluidTank getFluidConfigInventory() {
        return this.bus.getConfig();
    }
    
    @Override
    protected void setupConfig() {
        this.setupUpgrades();
    }
}
