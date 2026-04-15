// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.parts;

import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.util.AECableType;
import appeng.api.AEApi;
import appeng.api.storage.channels.IFluidStorageChannel;
import appeng.fluids.util.IAEFluidTank;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import appeng.api.config.Upgrades;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import appeng.api.parts.IPartCollisionHelper;
import appeng.core.sync.GuiBridge;
import appeng.util.Platform;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import appeng.me.GridAccessException;
import appeng.api.config.RedstoneMode;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import appeng.fluids.util.IAEFluidInventory;
import net.minecraft.item.ItemStack;
import appeng.fluids.util.AEFluidInventory;
import appeng.api.networking.ticking.IGridTickable;
import appeng.parts.automation.PartUpgradeable;

public abstract class PartSharedFluidBus extends PartUpgradeable implements IGridTickable
{
    private final AEFluidInventory config;
    private boolean lastRedstone;
    
    public PartSharedFluidBus(final ItemStack is) {
        super(is);
        this.config = new AEFluidInventory(null, 9);
    }
    
    @Override
    public void upgradesChanged() {
        this.updateState();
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
    
    @Override
    public boolean onPartActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (Platform.isServer()) {
            Platform.openGUI(player, this.getHost().getTile(), this.getSide(), GuiBridge.GUI_BUS_FLUID);
        }
        return true;
    }
    
    @Override
    public void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(6.0, 6.0, 11.0, 10.0, 10.0, 13.0);
        bch.addBox(5.0, 5.0, 13.0, 11.0, 11.0, 14.0);
        bch.addBox(4.0, 4.0, 14.0, 12.0, 12.0, 16.0);
    }
    
    protected TileEntity getConnectedTE() {
        final TileEntity self = this.getHost().getTile();
        return this.getTileEntity(self, self.func_174877_v().func_177972_a(this.getSide().getFacing()));
    }
    
    private TileEntity getTileEntity(final TileEntity self, final BlockPos pos) {
        final World w = self.func_145831_w();
        if (w.func_72863_F().func_186026_b(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4) != null) {
            return w.func_175625_s(pos);
        }
        return null;
    }
    
    protected int calculateAmountToSend() {
        double amount = this.getChannel().transferFactor();
        switch (this.getInstalledUpgrades(Upgrades.SPEED)) {
            case 4: {
                amount *= 1.5;
            }
            case 3: {
                amount *= 2.0;
            }
            case 2: {
                amount *= 4.0;
            }
            case 1: {
                amount *= 8.0;
                break;
            }
        }
        return MathHelper.func_76128_c(amount);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound extra) {
        super.readFromNBT(extra);
        this.config.readFromNBT(extra, "config");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound extra) {
        super.writeToNBT(extra);
        this.config.writeToNBT(extra, "config");
    }
    
    public IAEFluidTank getConfig() {
        return this.config;
    }
    
    protected IFluidStorageChannel getChannel() {
        return AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class);
    }
    
    @Override
    public float getCableConnectionLength(final AECableType cable) {
        return 5.0f;
    }
    
    protected abstract TickRateModulation doBusWork();
    
    protected abstract boolean canDoBusWork();
}
