// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.google.common.base.Preconditions;
import forestry.api.core.IErrorLogic;
import buildcraft.api.statements.ITriggerExternal;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import buildcraft.api.statements.ITriggerInternalSided;
import buildcraft.api.statements.IStatementContainer;
import buildcraft.api.statements.ITriggerInternal;
import java.util.Collection;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketTileStream;
import forestry.core.utils.NBTUtilForestry;
import javax.annotation.Nullable;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.core.inventory.FakeInventoryAdapter;
import forestry.core.utils.TickHelper;
import forestry.core.inventory.IInventoryAdapter;
import forestry.core.errors.ErrorLogic;
import net.minecraftforge.fml.common.Optional;
import buildcraft.api.statements.ITriggerProvider;
import net.minecraft.util.ITickable;
import forestry.core.gui.IGuiHandlerTile;
import forestry.api.core.ILocatable;
import net.minecraft.inventory.ISidedInventory;
import forestry.api.core.IErrorLogicSource;
import forestry.core.network.IStreamable;
import net.minecraft.tileentity.TileEntity;

@Optional.Interface(iface = "buildcraft.api.statements.ITriggerProvider", modid = "buildcraftlib")
public abstract class TileForestry extends TileEntity implements IStreamable, IErrorLogicSource, ISidedInventory, IFilterSlotDelegate, ITitled, ILocatable, IGuiHandlerTile, ITickable, ITriggerProvider
{
    private final ErrorLogic errorHandler;
    private final AdjacentTileCache tileCache;
    private IInventoryAdapter inventory;
    private final TickHelper tickHelper;
    private boolean needsNetworkUpdate;
    
    public TileForestry() {
        this.errorHandler = new ErrorLogic();
        this.tileCache = new AdjacentTileCache(this);
        this.inventory = FakeInventoryAdapter.instance();
        this.tickHelper = new TickHelper();
        this.needsNetworkUpdate = false;
    }
    
    protected AdjacentTileCache getTileCache() {
        return this.tileCache;
    }
    
    public void onNeighborTileChange(final World world, final BlockPos pos, final BlockPos neighbor) {
        this.tileCache.onNeighborChange();
    }
    
    public void func_145843_s() {
        this.tileCache.purge();
        super.func_145843_s();
    }
    
    public void func_145829_t() {
        this.tileCache.purge();
        super.func_145829_t();
    }
    
    public final void func_73660_a() {
        this.tickHelper.onTick();
        if (!this.field_145850_b.field_72995_K) {
            this.updateServerSide();
        }
        else {
            this.updateClientSide();
        }
        if (this.needsNetworkUpdate) {
            this.needsNetworkUpdate = false;
            this.sendNetworkUpdate();
        }
    }
    
    @SideOnly(Side.CLIENT)
    protected void updateClientSide() {
    }
    
    protected void updateServerSide() {
    }
    
    protected final boolean updateOnInterval(final int tickInterval) {
        return this.tickHelper.updateOnInterval(tickInterval);
    }
    
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.inventory.readFromNBT(data);
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound data) {
        data = super.func_189515_b(data);
        this.inventory.writeToNBT(data);
        return data;
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 0, this.func_189517_E_());
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189517_E_();
        return NBTUtilForestry.writeStreamableToNbt(this, tag);
    }
    
    @SideOnly(Side.CLIENT)
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        NBTUtilForestry.readStreamableFromNbt(this, tag);
    }
    
    protected final void sendNetworkUpdate() {
        final PacketTileStream packet = new PacketTileStream((T)this);
        NetworkUtil.sendNetworkPacket(packet, this.field_174879_c, this.field_145850_b);
    }
    
    public void writeData(final PacketBufferForestry data) {
    }
    
    @SideOnly(Side.CLIENT)
    public void readData(final PacketBufferForestry data) throws IOException {
    }
    
    public void onRemoval() {
    }
    
    public World getWorldObj() {
        return this.field_145850_b;
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addInternalTriggers(final Collection<ITriggerInternal> triggers, final IStatementContainer container) {
    }
    
    public void addInternalSidedTriggers(final Collection<ITriggerInternalSided> triggers, final IStatementContainer container, @Nonnull final EnumFacing side) {
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addExternalTriggers(final Collection<ITriggerExternal> triggers, @Nonnull final EnumFacing side, final TileEntity tile) {
    }
    
    protected boolean isRedstoneActivated() {
        return this.field_145850_b.func_175687_A(this.func_174877_v()) > 0;
    }
    
    protected final void setNeedsNetworkUpdate() {
        this.needsNetworkUpdate = true;
    }
    
    public final IErrorLogic getErrorLogic() {
        return this.errorHandler;
    }
    
    public String getUnlocalizedTitle() {
        final String blockUnlocalizedName = this.func_145838_q().func_149739_a();
        return blockUnlocalizedName + '.' + this.func_145832_p() + ".name";
    }
    
    public IInventoryAdapter getInternalInventory() {
        return this.inventory;
    }
    
    protected final void setInternalInventory(final IInventoryAdapter inv) {
        Preconditions.checkNotNull((Object)inv);
        this.inventory = inv;
    }
    
    public boolean func_191420_l() {
        return this.getInternalInventory().func_191420_l();
    }
    
    public final int func_70302_i_() {
        return this.getInternalInventory().func_70302_i_();
    }
    
    public final ItemStack func_70301_a(final int slotIndex) {
        return this.getInternalInventory().func_70301_a(slotIndex);
    }
    
    public ItemStack func_70298_a(final int slotIndex, final int amount) {
        return this.getInternalInventory().func_70298_a(slotIndex, amount);
    }
    
    public ItemStack func_70304_b(final int slotIndex) {
        return this.getInternalInventory().func_70304_b(slotIndex);
    }
    
    public void func_70299_a(final int slotIndex, final ItemStack itemstack) {
        this.getInternalInventory().func_70299_a(slotIndex, itemstack);
    }
    
    public final int func_70297_j_() {
        return this.getInternalInventory().func_70297_j_();
    }
    
    public final void func_174889_b(final EntityPlayer player) {
        this.getInternalInventory().func_174889_b(player);
    }
    
    public final void func_174886_c(final EntityPlayer player) {
        this.getInternalInventory().func_174886_c(player);
    }
    
    public String func_70005_c_() {
        return this.getUnlocalizedTitle();
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentTranslation(this.getUnlocalizedTitle(), new Object[0]);
    }
    
    public final boolean func_70300_a(final EntityPlayer player) {
        return this.getInternalInventory().func_70300_a(player);
    }
    
    public boolean func_145818_k_() {
        return this.getInternalInventory().func_145818_k_();
    }
    
    public final boolean func_94041_b(final int slotIndex, final ItemStack itemStack) {
        return this.getInternalInventory().func_94041_b(slotIndex, itemStack);
    }
    
    public final boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return this.getInternalInventory().canSlotAccept(slotIndex, itemStack);
    }
    
    public boolean isLocked(final int slotIndex) {
        return this.getInternalInventory().isLocked(slotIndex);
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return this.getInternalInventory().func_180463_a(side);
    }
    
    public final boolean func_180462_a(final int slotIndex, final ItemStack itemStack, final EnumFacing side) {
        return this.getInternalInventory().func_180462_a(slotIndex, itemStack, side);
    }
    
    public final boolean func_180461_b(final int slotIndex, final ItemStack itemStack, final EnumFacing side) {
        return this.getInternalInventory().func_180461_b(slotIndex, itemStack, side);
    }
    
    public final BlockPos getCoordinates() {
        return this.func_174877_v();
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public void func_174888_l() {
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)super.getCapability((Capability)capability, facing);
        }
        if (facing != null) {
            final SidedInvWrapper sidedInvWrapper = new SidedInvWrapper((ISidedInventory)this.getInternalInventory(), facing);
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)sidedInvWrapper);
        }
        final InvWrapper invWrapper = new InvWrapper((IInventory)this.getInternalInventory());
        return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)invWrapper);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
}
