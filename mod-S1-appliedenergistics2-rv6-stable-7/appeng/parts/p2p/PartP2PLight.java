// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.p2p;

import appeng.api.networking.ticking.TickRateModulation;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import appeng.me.GridAccessException;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkChannelsChanged;
import net.minecraft.item.ItemStack;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import java.util.List;
import appeng.api.networking.ticking.IGridTickable;

public class PartP2PLight extends PartP2PTunnel<PartP2PLight> implements IGridTickable
{
    private static final P2PModels MODELS;
    private int lastValue;
    private int opacity;
    
    @PartModels
    public static List<IPartModel> getModels() {
        return PartP2PLight.MODELS.getModels();
    }
    
    public PartP2PLight(final ItemStack is) {
        super(is);
        this.lastValue = 0;
        this.opacity = -1;
    }
    
    @Override
    public void chanRender(final MENetworkChannelsChanged c) {
        this.onTunnelNetworkChange();
        super.chanRender(c);
    }
    
    @Override
    public void powerRender(final MENetworkPowerStatusChange c) {
        this.onTunnelNetworkChange();
        super.powerRender(c);
    }
    
    @Override
    public void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        data.writeInt(this.isOutput() ? this.lastValue : 0);
        data.writeInt(this.opacity);
    }
    
    @Override
    public boolean readFromStream(final ByteBuf data) throws IOException {
        super.readFromStream(data);
        final int oldValue = this.lastValue;
        final int oldOpacity = this.opacity;
        this.lastValue = data.readInt();
        this.opacity = data.readInt();
        this.setOutput(this.lastValue > 0);
        return this.lastValue != oldValue || oldOpacity != this.opacity;
    }
    
    private boolean doWork() {
        if (this.isOutput()) {
            return false;
        }
        final TileEntity te = this.getTile();
        final World w = te.func_145831_w();
        final int newLevel = w.func_175671_l(te.func_174877_v().func_177972_a(this.getSide().getFacing()));
        if (this.lastValue != newLevel && this.getProxy().isActive()) {
            this.lastValue = newLevel;
            try {
                for (final PartP2PLight out : this.getOutputs()) {
                    out.setLightLevel(this.lastValue);
                }
            }
            catch (final GridAccessException ex) {}
            return true;
        }
        return false;
    }
    
    @Override
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
        if (this.isOutput() && pos.func_177972_a(this.getSide().getFacing()).equals((Object)neighbor)) {
            this.opacity = -1;
            this.getHost().markForUpdate();
        }
        else {
            this.doWork();
        }
    }
    
    @Override
    public int getLightLevel() {
        if (this.isOutput() && this.isPowered()) {
            return this.blockLight(this.lastValue);
        }
        return 0;
    }
    
    private void setLightLevel(final int out) {
        this.lastValue = out;
        this.getHost().markForUpdate();
    }
    
    private int blockLight(final int emit) {
        if (this.opacity < 0) {
            final TileEntity te = this.getTile();
            this.opacity = 255 - te.func_145831_w().getBlockLightOpacity(te.func_174877_v().func_177972_a(this.getSide().getFacing()));
        }
        return (int)(emit * (this.opacity / 255.0f));
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        super.readFromNBT(tag);
        this.lastValue = tag.func_74762_e("lastValue");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.func_74768_a("lastValue", this.lastValue);
    }
    
    @Override
    public void onTunnelConfigChange() {
        this.onTunnelNetworkChange();
    }
    
    @Override
    public void onTunnelNetworkChange() {
        if (this.isOutput()) {
            final PartP2PLight src = this.getInput();
            if (src != null && src.getProxy().isActive()) {
                this.setLightLevel(src.lastValue);
            }
            else {
                this.getHost().markForUpdate();
            }
        }
        else {
            this.doWork();
        }
    }
    
    @Override
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(TickRates.LightTunnel.getMin(), TickRates.LightTunnel.getMax(), false, false);
    }
    
    @Override
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        return this.doWork() ? TickRateModulation.URGENT : TickRateModulation.SLOWER;
    }
    
    public float getPowerDrainPerTick() {
        return 0.5f;
    }
    
    @Override
    public IPartModel getStaticModels() {
        return PartP2PLight.MODELS.getModel(this.isPowered(), this.isActive());
    }
    
    static {
        MODELS = new P2PModels("part/p2p/p2p_tunnel_light");
    }
}
