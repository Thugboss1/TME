// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.p2p;

import java.util.Iterator;
import appeng.me.GridAccessException;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkChannelsChanged;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import appeng.util.Platform;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkBootingStatusChange;
import net.minecraft.item.ItemStack;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import java.util.List;

public class PartP2PRedstone extends PartP2PTunnel<PartP2PRedstone>
{
    private static final P2PModels MODELS;
    private int power;
    private boolean recursive;
    
    @PartModels
    public static List<IPartModel> getModels() {
        return PartP2PRedstone.MODELS.getModels();
    }
    
    public PartP2PRedstone(final ItemStack is) {
        super(is);
        this.recursive = false;
    }
    
    @MENetworkEventSubscribe
    public void changeStateA(final MENetworkBootingStatusChange bs) {
        this.setNetworkReady();
    }
    
    private void setNetworkReady() {
        if (this.isOutput()) {
            final PartP2PRedstone in = this.getInput();
            if (in != null) {
                this.putInput(in.power);
            }
        }
    }
    
    private void putInput(final Object o) {
        if (this.recursive) {
            return;
        }
        this.recursive = true;
        if (this.isOutput() && this.getProxy().isActive()) {
            final int newPower = (int)o;
            if (this.power != newPower) {
                this.power = newPower;
                this.notifyNeighbors();
            }
        }
        this.recursive = false;
    }
    
    private void notifyNeighbors() {
        final World world = this.getTile().func_145831_w();
        Platform.notifyBlocksOfNeighbors(world, this.getTile().func_174877_v());
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            Platform.notifyBlocksOfNeighbors(world, this.getTile().func_174877_v().func_177972_a(face));
        }
    }
    
    @MENetworkEventSubscribe
    public void changeStateB(final MENetworkChannelsChanged bs) {
        this.setNetworkReady();
    }
    
    @MENetworkEventSubscribe
    public void changeStateC(final MENetworkPowerStatusChange bs) {
        this.setNetworkReady();
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        super.readFromNBT(tag);
        this.power = tag.func_74762_e("power");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.func_74768_a("power", this.power);
    }
    
    @Override
    public void onTunnelNetworkChange() {
        this.setNetworkReady();
    }
    
    public float getPowerDrainPerTick() {
        return 0.5f;
    }
    
    @Override
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
        if (!this.isOutput()) {
            final BlockPos target = this.getTile().func_174877_v().func_177972_a(this.getSide().getFacing());
            final IBlockState state = this.getTile().func_145831_w().func_180495_p(target);
            final Block b = state.func_177230_c();
            if (b != null && !this.isOutput()) {
                EnumFacing srcSide = this.getSide().getFacing();
                if (b instanceof BlockRedstoneWire) {
                    srcSide = EnumFacing.UP;
                }
                this.power = b.func_180656_a(state, (IBlockAccess)this.getTile().func_145831_w(), target, srcSide);
                this.sendToOutput(this.power = Math.max(this.power, b.func_180656_a(state, (IBlockAccess)this.getTile().func_145831_w(), target, srcSide)));
            }
            else {
                this.sendToOutput(0);
            }
        }
    }
    
    @Override
    public boolean canConnectRedstone() {
        return true;
    }
    
    @Override
    public int isProvidingStrongPower() {
        return this.isOutput() ? this.power : 0;
    }
    
    @Override
    public int isProvidingWeakPower() {
        return this.isOutput() ? this.power : 0;
    }
    
    private void sendToOutput(final int power) {
        try {
            for (final PartP2PRedstone rs : this.getOutputs()) {
                rs.putInput(power);
            }
        }
        catch (final GridAccessException ex) {}
    }
    
    @Override
    public IPartModel getStaticModels() {
        return PartP2PRedstone.MODELS.getModel(this.isPowered(), this.isActive());
    }
    
    static {
        MODELS = new P2PModels("part/p2p/p2p_tunnel_redstone");
    }
}
