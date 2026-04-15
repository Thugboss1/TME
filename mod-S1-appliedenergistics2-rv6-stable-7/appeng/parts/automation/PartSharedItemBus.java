// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import appeng.api.networking.ticking.TickRateModulation;
import appeng.me.GridAccessException;
import appeng.api.config.Upgrades;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import appeng.util.InventoryAdaptor;
import appeng.api.config.RedstoneMode;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.nbt.NBTTagCompound;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraft.item.ItemStack;
import appeng.tile.inventory.AppEngInternalAEInventory;
import appeng.api.networking.ticking.IGridTickable;

public abstract class PartSharedItemBus extends PartUpgradeable implements IGridTickable
{
    private final AppEngInternalAEInventory config;
    private boolean lastRedstone;
    
    public PartSharedItemBus(final ItemStack is) {
        super(is);
        this.config = new AppEngInternalAEInventory(this, 9);
        this.lastRedstone = false;
    }
    
    @Override
    public void upgradesChanged() {
        this.updateState();
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound extra) {
        super.readFromNBT(extra);
        this.getConfig().readFromNBT(extra, "config");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound extra) {
        super.writeToNBT(extra);
        this.getConfig().writeToNBT(extra, "config");
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        if (name.equals("config")) {
            return (IItemHandler)this.getConfig();
        }
        return super.getInventoryByName(name);
    }
    
    @Override
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
        this.updateState();
        if (this.lastRedstone != this.getHost().hasRedstone(this.getSide())) {
            this.lastRedstone = !this.lastRedstone;
            if (this.lastRedstone && this.getRSMode() == RedstoneMode.SIGNAL_PULSE) {
                this.doBusWork();
            }
        }
    }
    
    protected InventoryAdaptor getHandler() {
        final TileEntity self = this.getHost().getTile();
        final TileEntity target = this.getTileEntity(self, self.func_174877_v().func_177972_a(this.getSide().getFacing()));
        return InventoryAdaptor.getAdaptor(target, this.getSide().getFacing().func_176734_d());
    }
    
    private TileEntity getTileEntity(final TileEntity self, final BlockPos pos) {
        final World w = self.func_145831_w();
        if (w.func_72863_F().func_186026_b(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4) != null) {
            return w.func_175625_s(pos);
        }
        return null;
    }
    
    protected int availableSlots() {
        return Math.min(1 + this.getInstalledUpgrades(Upgrades.CAPACITY) * 4, this.getConfig().getSlots());
    }
    
    protected int calculateItemsToSend() {
        switch (this.getInstalledUpgrades(Upgrades.SPEED)) {
            default: {
                return 1;
            }
            case 1: {
                return 8;
            }
            case 2: {
                return 32;
            }
            case 3: {
                return 64;
            }
            case 4: {
                return 96;
            }
        }
    }
    
    protected boolean canDoBusWork() {
        final TileEntity self = this.getHost().getTile();
        final BlockPos selfPos = self.func_174877_v().func_177972_a(this.getSide().getFacing());
        final int xCoordinate = selfPos.func_177958_n();
        final int zCoordinate = selfPos.func_177952_p();
        final World world = self.func_145831_w();
        return world != null && world.func_72863_F().func_186026_b(xCoordinate >> 4, zCoordinate >> 4) != null;
    }
    
    private void updateState() {
        try {
            if (!this.isSleeping()) {
                this.getProxy().getTick().wakeDevice(this.getProxy().getNode());
            }
            else {
                this.getProxy().getTick().sleepDevice(this.getProxy().getNode());
            }
        }
        catch (final GridAccessException ex) {}
    }
    
    protected abstract TickRateModulation doBusWork();
    
    AppEngInternalAEInventory getConfig() {
        return this.config;
    }
}
