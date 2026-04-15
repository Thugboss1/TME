// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile;

import java.util.HashMap;
import appeng.util.IWorldCallable;
import appeng.hooks.TickHandler;
import net.minecraft.nbt.NBTBase;
import java.util.List;
import net.minecraftforge.items.IItemHandler;
import appeng.api.util.IConfigManager;
import appeng.util.inv.IAEAppEngInventory;
import appeng.tile.inventory.AppEngInternalAEInventory;
import appeng.api.implementations.tiles.ISegmentedInventory;
import appeng.helpers.IPriorityHost;
import appeng.api.util.IConfigurableObject;
import appeng.util.SettingsFrom;
import net.minecraft.entity.player.EntityPlayer;
import appeng.util.Platform;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import appeng.core.AELog;
import io.netty.buffer.Unpooled;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import appeng.core.features.IStackSrc;
import java.util.Map;
import java.lang.ref.WeakReference;
import appeng.helpers.ICustomNameObject;
import appeng.api.util.ICommonTile;
import appeng.api.util.IOrientable;
import net.minecraft.tileentity.TileEntity;

public class AEBaseTile extends TileEntity implements IOrientable, ICommonTile, ICustomNameObject
{
    private static final ThreadLocal<WeakReference<AEBaseTile>> DROP_NO_ITEMS;
    private static final Map<Class<? extends TileEntity>, IStackSrc> ITEM_STACKS;
    private int renderFragment;
    @Nullable
    private String customName;
    private EnumFacing forward;
    private EnumFacing up;
    private IBlockState state;
    private boolean markDirtyQueued;
    
    public AEBaseTile() {
        this.renderFragment = 0;
        this.forward = null;
        this.up = null;
        this.markDirtyQueued = false;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return newSate.func_177230_c() != oldState.func_177230_c();
    }
    
    public static void registerTileItem(final Class<? extends TileEntity> c, final IStackSrc wat) {
        AEBaseTile.ITEM_STACKS.put(c, wat);
    }
    
    public boolean dropItems() {
        final WeakReference<AEBaseTile> what = AEBaseTile.DROP_NO_ITEMS.get();
        return what == null || what.get() != this;
    }
    
    public boolean notLoaded() {
        return !this.field_145850_b.func_175667_e(this.field_174879_c);
    }
    
    @Nonnull
    public TileEntity getTile() {
        return this;
    }
    
    @Nullable
    protected ItemStack getItemFromTile(final Object obj) {
        final IStackSrc src = AEBaseTile.ITEM_STACKS.get(obj.getClass());
        if (src == null) {
            return ItemStack.field_190927_a;
        }
        return src.stack(1);
    }
    
    @Nonnull
    public IBlockState getBlockState() {
        if (this.state == null) {
            this.state = this.field_145850_b.func_180495_p(this.func_174877_v());
        }
        return this.state;
    }
    
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        if (data.func_74764_b("customName")) {
            this.customName = data.func_74779_i("customName");
        }
        else {
            this.customName = null;
        }
        try {
            if (this.canBeRotated()) {
                this.forward = EnumFacing.valueOf(data.func_74779_i("forward"));
                this.up = EnumFacing.valueOf(data.func_74779_i("up"));
            }
        }
        catch (final IllegalArgumentException ex) {}
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        if (this.canBeRotated()) {
            data.func_74778_a("forward", this.getForward().name());
            data.func_74778_a("up", this.getUp().name());
        }
        if (this.customName != null) {
            data.func_74778_a("customName", this.customName);
        }
        return data;
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 64, this.func_189517_E_());
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        if (pkt.func_148853_f() == 64) {
            this.handleUpdateTag(pkt.func_148857_g());
        }
    }
    
    public void onReady() {
    }
    
    private NBTTagCompound writeUpdateData() {
        final NBTTagCompound data = new NBTTagCompound();
        final ByteBuf stream = Unpooled.buffer();
        try {
            this.writeToStream(stream);
            if (stream.readableBytes() == 0) {
                return null;
            }
        }
        catch (final Throwable t) {
            AELog.debug(t);
        }
        stream.capacity(stream.readableBytes());
        data.func_74773_a("X", stream.array());
        return data;
    }
    
    private boolean readUpdateData(final ByteBuf stream) {
        boolean output = false;
        try {
            this.renderFragment = 100;
            output = this.readFromStream(stream);
            if ((this.renderFragment & 0x1) == 0x1) {
                output = true;
            }
            this.renderFragment = 0;
        }
        catch (final Throwable t) {
            AELog.debug(t);
        }
        return output;
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound data = this.writeUpdateData();
        if (data == null) {
            return new NBTTagCompound();
        }
        data.func_74768_a("x", this.field_174879_c.func_177958_n());
        data.func_74768_a("y", this.field_174879_c.func_177956_o());
        data.func_74768_a("z", this.field_174879_c.func_177952_p());
        return data;
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        final ByteBuf stream = Unpooled.copiedBuffer(tag.func_74770_j("X"));
        if (this.readUpdateData(stream)) {
            this.markForUpdate();
        }
    }
    
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        if (this.canBeRotated()) {
            final EnumFacing old_Forward = this.forward;
            final EnumFacing old_Up = this.up;
            final byte orientation = data.readByte();
            this.forward = EnumFacing.field_82609_l[orientation & 0x7];
            this.up = EnumFacing.field_82609_l[orientation >> 3];
            return this.forward != old_Forward || this.up != old_Up;
        }
        return false;
    }
    
    protected void writeToStream(final ByteBuf data) throws IOException {
        if (this.canBeRotated()) {
            final byte orientation = (byte)(this.up.ordinal() << 3 | this.forward.ordinal());
            data.writeByte((int)orientation);
        }
    }
    
    public void markForUpdate() {
        if (this.renderFragment > 0) {
            this.renderFragment |= 0x1;
        }
        else if (this.field_145850_b != null) {
            AELog.blockUpdate(this.field_174879_c, this);
            this.field_145850_b.func_184138_a(this.field_174879_c, this.getBlockState(), this.getBlockState(), 3);
        }
    }
    
    public boolean canBeRotated() {
        return true;
    }
    
    public EnumFacing getForward() {
        if (this.forward == null) {
            return EnumFacing.NORTH;
        }
        return this.forward;
    }
    
    public EnumFacing getUp() {
        if (this.up == null) {
            return EnumFacing.UP;
        }
        return this.up;
    }
    
    public void setOrientation(final EnumFacing inForward, final EnumFacing inUp) {
        this.forward = inForward;
        this.up = inUp;
        this.markForUpdate();
        Platform.notifyBlocksOfNeighbors(this.field_145850_b, this.field_174879_c);
    }
    
    public void onPlacement(final ItemStack stack, final EntityPlayer player, final EnumFacing side) {
        if (stack.func_77942_o()) {
            this.uploadSettings(SettingsFrom.DISMANTLE_ITEM, stack.func_77978_p());
        }
    }
    
    public void uploadSettings(final SettingsFrom from, final NBTTagCompound compound) {
        if (compound != null && this instanceof IConfigurableObject) {
            final IConfigManager cm = ((IConfigurableObject)this).getConfigManager();
            if (cm != null) {
                cm.readFromNBT(compound);
            }
        }
        if (this instanceof IPriorityHost) {
            final IPriorityHost pHost = (IPriorityHost)this;
            pHost.setPriority(compound.func_74762_e("priority"));
        }
        if (this instanceof ISegmentedInventory) {
            final IItemHandler inv = ((ISegmentedInventory)this).getInventoryByName("config");
            if (inv instanceof AppEngInternalAEInventory) {
                final AppEngInternalAEInventory target = (AppEngInternalAEInventory)inv;
                final AppEngInternalAEInventory tmp = new AppEngInternalAEInventory(null, target.getSlots());
                tmp.readFromNBT(compound, "config");
                for (int x = 0; x < tmp.getSlots(); ++x) {
                    target.setStackInSlot(x, tmp.getStackInSlot(x));
                }
            }
        }
    }
    
    public void getDrops(final World w, final BlockPos pos, final List<ItemStack> drops) {
    }
    
    public void getNoDrops(final World w, final BlockPos pos, final List<ItemStack> drops) {
    }
    
    public NBTTagCompound downloadSettings(final SettingsFrom from) {
        final NBTTagCompound output = new NBTTagCompound();
        if (this.hasCustomInventoryName()) {
            final NBTTagCompound dsp = new NBTTagCompound();
            dsp.func_74778_a("Name", this.getCustomInventoryName());
            output.func_74782_a("display", (NBTBase)dsp);
        }
        if (this instanceof IConfigurableObject) {
            final IConfigManager cm = ((IConfigurableObject)this).getConfigManager();
            if (cm != null) {
                cm.writeToNBT(output);
            }
        }
        if (this instanceof IPriorityHost) {
            final IPriorityHost pHost = (IPriorityHost)this;
            output.func_74768_a("priority", pHost.getPriority());
        }
        if (this instanceof ISegmentedInventory) {
            final IItemHandler inv = ((ISegmentedInventory)this).getInventoryByName("config");
            if (inv instanceof AppEngInternalAEInventory) {
                ((AppEngInternalAEInventory)inv).writeToNBT(output, "config");
            }
        }
        return output.func_82582_d() ? null : output;
    }
    
    public String getCustomInventoryName() {
        return this.hasCustomInventoryName() ? this.customName : this.getClass().getSimpleName();
    }
    
    public boolean hasCustomInventoryName() {
        return this.customName != null && this.customName.length() > 0;
    }
    
    public void securityBreak() {
        this.field_145850_b.func_175655_b(this.field_174879_c, true);
        this.disableDrops();
    }
    
    public void disableDrops() {
        AEBaseTile.DROP_NO_ITEMS.set(new WeakReference<AEBaseTile>(this));
    }
    
    public void saveChanges() {
        if (this.field_145850_b != null) {
            this.field_145850_b.func_175646_b(this.field_174879_c, (TileEntity)this);
            if (!this.markDirtyQueued) {
                TickHandler.INSTANCE.addCallable(null, this::markDirtyAtEndOfTick);
                this.markDirtyQueued = true;
            }
        }
    }
    
    private Object markDirtyAtEndOfTick(final World w) {
        this.func_70296_d();
        this.markDirtyQueued = false;
        return null;
    }
    
    public boolean requiresTESR() {
        return false;
    }
    
    public void setName(final String name) {
        this.customName = name;
    }
    
    static {
        DROP_NO_ITEMS = new ThreadLocal<WeakReference<AEBaseTile>>();
        ITEM_STACKS = new HashMap<Class<? extends TileEntity>, IStackSrc>();
    }
}
