// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.reporting;

import appeng.api.parts.IPartModel;
import net.minecraft.util.math.MathHelper;
import appeng.api.util.AEPartLocation;
import net.minecraft.tileentity.TileEntity;
import appeng.util.Platform;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import java.io.IOException;
import appeng.me.GridAccessException;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkBootingStatusChange;
import appeng.api.networking.GridFlags;
import net.minecraft.item.ItemStack;
import appeng.api.implementations.IPowerChannelState;
import appeng.api.implementations.parts.IPartMonitor;
import appeng.parts.AEBasePart;

public abstract class AbstractPartReporting extends AEBasePart implements IPartMonitor, IPowerChannelState
{
    protected static final int POWERED_FLAG = 4;
    protected static final int CHANNEL_FLAG = 16;
    private static final int BOOTING_FLAG = 8;
    private byte spin;
    private int clientFlags;
    private int opacity;
    
    public AbstractPartReporting(final ItemStack is) {
        this(is, false);
    }
    
    protected AbstractPartReporting(final ItemStack is, final boolean requireChannel) {
        super(is);
        this.spin = 0;
        this.clientFlags = 0;
        this.opacity = -1;
        if (requireChannel) {
            this.getProxy().setFlags(GridFlags.REQUIRE_CHANNEL);
            this.getProxy().setIdlePowerUsage(0.5);
        }
        else {
            this.getProxy().setIdlePowerUsage(0.0625);
        }
    }
    
    @MENetworkEventSubscribe
    public final void bootingRender(final MENetworkBootingStatusChange c) {
        if (!this.isLightSource()) {
            this.getHost().markForUpdate();
        }
    }
    
    @MENetworkEventSubscribe
    public final void powerRender(final MENetworkPowerStatusChange c) {
        this.getHost().markForUpdate();
    }
    
    @Override
    public final void getBoxes(final IPartCollisionHelper bch) {
        bch.addBox(2.0, 2.0, 14.0, 14.0, 14.0, 16.0);
        bch.addBox(4.0, 4.0, 13.0, 12.0, 12.0, 14.0);
    }
    
    @Override
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
        if (pos.func_177972_a(this.getSide().getFacing()).equals((Object)neighbor)) {
            this.opacity = -1;
            this.getHost().markForUpdate();
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.spin = data.func_74771_c("spin");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        data.func_74774_a("spin", this.getSpin());
    }
    
    @Override
    public void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        this.clientFlags = (this.getSpin() & 0x3);
        try {
            if (this.getProxy().getEnergy().isNetworkPowered()) {
                this.clientFlags = (this.getClientFlags() | 0x4);
            }
            if (this.getProxy().getPath().isNetworkBooting()) {
                this.clientFlags = (this.getClientFlags() | 0x8);
            }
            if (this.getProxy().getNode().meetsChannelRequirements()) {
                this.clientFlags = (this.getClientFlags() | 0x10);
            }
        }
        catch (final GridAccessException ex) {}
        data.writeByte((int)(byte)this.getClientFlags());
        data.writeInt(this.opacity);
    }
    
    @Override
    public boolean readFromStream(final ByteBuf data) throws IOException {
        super.readFromStream(data);
        final int oldFlags = this.getClientFlags();
        final int oldOpacity = this.opacity;
        this.clientFlags = data.readByte();
        this.opacity = data.readInt();
        this.spin = (byte)(this.getClientFlags() & 0x3);
        return this.getClientFlags() != oldFlags || this.opacity != oldOpacity;
    }
    
    @Override
    public final int getLightLevel() {
        return this.blockLight(this.isPowered() ? (this.isLightSource() ? 15 : 9) : 0);
    }
    
    @Override
    public boolean onPartActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        final TileEntity te = this.getTile();
        if (Platform.isWrench(player, player.field_71071_by.func_70448_g(), te.func_174877_v())) {
            if (Platform.isServer()) {
                if (this.getSpin() > 3) {
                    this.spin = 0;
                }
                switch (this.getSpin()) {
                    case 0: {
                        this.spin = 1;
                        break;
                    }
                    case 1: {
                        this.spin = 3;
                        break;
                    }
                    case 2: {
                        this.spin = 0;
                        break;
                    }
                    case 3: {
                        this.spin = 2;
                        break;
                    }
                }
                this.getHost().markForUpdate();
                this.saveChanges();
            }
            return true;
        }
        return super.onPartActivate(player, hand, pos);
    }
    
    @Override
    public final void onPlacement(final EntityPlayer player, final EnumHand hand, final ItemStack held, final AEPartLocation side) {
        super.onPlacement(player, hand, held, side);
        final byte rotation = (byte)(MathHelper.func_76128_c(player.field_70177_z * 4.0f / 360.0f + 2.5) & 0x3);
        if (side == AEPartLocation.UP) {
            this.spin = rotation;
        }
        else if (side == AEPartLocation.DOWN) {
            this.spin = rotation;
        }
    }
    
    private final int blockLight(final int emit) {
        if (this.opacity < 0) {
            final TileEntity te = this.getTile();
            this.opacity = 255 - te.func_145831_w().getBlockLightOpacity(te.func_174877_v().func_177972_a(this.getSide().getFacing()));
        }
        return (int)(emit * (this.opacity / 255.0f));
    }
    
    @Override
    public final boolean isPowered() {
        try {
            if (Platform.isServer()) {
                return this.getProxy().getEnergy().isNetworkPowered();
            }
            return (this.getClientFlags() & 0x4) == 0x4;
        }
        catch (final GridAccessException e) {
            return false;
        }
    }
    
    @Override
    public final boolean isActive() {
        if (!this.isLightSource()) {
            return (this.getClientFlags() & 0x14) == 0x14;
        }
        return this.isPowered();
    }
    
    protected IPartModel selectModel(final IPartModel offModels, final IPartModel onModels, final IPartModel hasChannelModels) {
        if (this.isActive()) {
            return hasChannelModels;
        }
        if (this.isPowered()) {
            return onModels;
        }
        return offModels;
    }
    
    public final int getClientFlags() {
        return this.clientFlags;
    }
    
    public final byte getSpin() {
        return this.spin;
    }
    
    public abstract boolean isLightSource();
}
