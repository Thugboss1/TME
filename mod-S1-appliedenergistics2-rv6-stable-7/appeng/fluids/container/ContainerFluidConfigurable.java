// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.container;

import java.util.Map;
import java.util.Collections;
import net.minecraft.inventory.IContainerListener;
import appeng.util.Platform;
import appeng.api.config.Upgrades;
import appeng.api.storage.data.IAEFluidStack;
import net.minecraftforge.fluids.FluidStack;
import appeng.fluids.util.AEFluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import appeng.fluids.util.IAEFluidTank;
import appeng.api.implementations.IUpgradeableHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.fluids.helper.FluidSyncHelper;
import appeng.container.implementations.ContainerUpgradeable;

public abstract class ContainerFluidConfigurable extends ContainerUpgradeable implements IFluidSyncContainer
{
    private FluidSyncHelper sync;
    
    public ContainerFluidConfigurable(final InventoryPlayer ip, final IUpgradeableHost te) {
        super(ip, te);
        this.sync = null;
    }
    
    public abstract IAEFluidTank getFluidConfigInventory();
    
    private FluidSyncHelper getSynchHelper() {
        if (this.sync == null) {
            this.sync = new FluidSyncHelper(this.getFluidConfigInventory(), 0);
        }
        return this.sync;
    }
    
    @Override
    protected ItemStack transferStackToContainer(final ItemStack input) {
        final FluidStack fs = FluidUtil.getFluidContained(input);
        if (fs != null) {
            final IAEFluidTank t = this.getFluidConfigInventory();
            final IAEFluidStack stack = AEFluidStack.fromFluidStack(fs);
            for (int i = 0; i < t.getSlots(); ++i) {
                if (t.getFluidInSlot(i) == null && this.isValidForConfig(i, stack)) {
                    t.setFluidInSlot(i, stack);
                    break;
                }
            }
        }
        return input;
    }
    
    protected boolean isValidForConfig(final int slot, final IAEFluidStack fs) {
        if (this.supportCapacity()) {
            final int upgrades = this.getUpgradeable().getInstalledUpgrades(Upgrades.CAPACITY);
            if (slot > 0 && upgrades < 1) {
                return false;
            }
            if (slot > 4 && upgrades < 2) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    protected void standardDetectAndSendChanges() {
        if (Platform.isServer()) {
            this.getSynchHelper().sendDiff(this.field_75149_d);
            final IAEFluidTank t = this.getFluidConfigInventory();
            for (int i = 0; i < t.getSlots(); ++i) {
                if (t.getFluidInSlot(i) != null && !this.isValidForConfig(i, t.getFluidInSlot(i))) {
                    t.setFluidInSlot(i, null);
                }
            }
        }
        super.standardDetectAndSendChanges();
    }
    
    public void func_75132_a(final IContainerListener listener) {
        super.func_75132_a(listener);
        this.getSynchHelper().sendFull(Collections.singleton(listener));
    }
    
    @Override
    public void receiveFluidSlots(final Map<Integer, IAEFluidStack> fluids) {
        this.getSynchHelper().readPacket(fluids);
    }
}
