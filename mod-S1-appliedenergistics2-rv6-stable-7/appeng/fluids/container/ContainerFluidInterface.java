// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.container;

import appeng.api.storage.data.IAEFluidStack;
import java.util.Map;
import java.util.Collections;
import appeng.api.util.IConfigManager;
import net.minecraft.inventory.IContainerListener;
import appeng.util.Platform;
import appeng.api.config.SecurityPermissions;
import appeng.fluids.util.IAEFluidTank;
import appeng.fluids.helper.IFluidInterfaceHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.fluids.helper.FluidSyncHelper;
import appeng.fluids.helper.DualityFluidInterface;

public class ContainerFluidInterface extends ContainerFluidConfigurable
{
    private final DualityFluidInterface myDuality;
    private final FluidSyncHelper tankSync;
    
    public ContainerFluidInterface(final InventoryPlayer ip, final IFluidInterfaceHost te) {
        super(ip, te.getDualityFluidInterface().getHost());
        this.myDuality = te.getDualityFluidInterface();
        this.tankSync = new FluidSyncHelper(this.myDuality.getTanks(), 6);
    }
    
    @Override
    protected int getHeight() {
        return 231;
    }
    
    @Override
    public IAEFluidTank getFluidConfigInventory() {
        return this.myDuality.getConfig();
    }
    
    @Override
    public void func_75142_b() {
        this.verifyPermissions(SecurityPermissions.BUILD, false);
        if (Platform.isServer()) {
            this.tankSync.sendDiff(this.field_75149_d);
        }
        super.func_75142_b();
    }
    
    @Override
    protected void setupConfig() {
    }
    
    @Override
    protected void loadSettingsFromHost(final IConfigManager cm) {
    }
    
    @Override
    public void func_75132_a(final IContainerListener listener) {
        super.func_75132_a(listener);
        this.tankSync.sendFull(Collections.singleton(listener));
    }
    
    @Override
    public void receiveFluidSlots(final Map<Integer, IAEFluidStack> fluids) {
        super.receiveFluidSlots(fluids);
        this.tankSync.readPacket(fluids);
    }
    
    @Override
    protected boolean supportCapacity() {
        return false;
    }
    
    @Override
    public int availableUpgrades() {
        return 0;
    }
    
    @Override
    public boolean hasToolbox() {
        return false;
    }
}
