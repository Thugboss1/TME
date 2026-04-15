// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import mekanism.common.util.LangUtils;
import mekanism.common.util.StackUtils;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.api.TileNetworkList;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.EnumColor;
import mekanism.common.util.TransporterUtils;
import mekanism.common.util.InventoryUtils;
import mekanism.common.content.transporter.TransitRequest;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.base.ILogisticalTransporter;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import mekanism.api.Coord4D;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.items.ItemHandlerHelper;
import mekanism.common.item.ItemBlockBasic;
import mekanism.common.Mekanism;
import mekanism.common.tier.BaseTier;
import net.minecraft.item.ItemStack;
import mekanism.common.tier.BinTier;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.base.ITierUpgradeable;
import mekanism.api.IConfigurable;
import mekanism.common.base.IActiveState;
import net.minecraft.inventory.ISidedInventory;
import mekanism.common.tile.prefab.TileEntityBasicBlock;

public class TileEntityBin extends TileEntityBasicBlock implements ISidedInventory, IActiveState, IConfigurable, ITierUpgradeable, IComparatorSupport
{
    private static final int[] UPSLOTS;
    private static final int[] DOWNSLOTS;
    public final int MAX_DELAY = 10;
    public boolean isActive;
    public boolean clientActive;
    public int addTicks;
    public int delayTicks;
    public int cacheCount;
    public BinTier tier;
    public ItemStack itemType;
    public ItemStack topStack;
    public ItemStack bottomStack;
    public int prevCount;
    public int clientAmount;
    private BinItemHandler myItemHandler;
    
    public TileEntityBin() {
        this.addTicks = 0;
        this.tier = BinTier.BASIC;
        this.itemType = ItemStack.field_190927_a;
        this.topStack = ItemStack.field_190927_a;
        this.bottomStack = ItemStack.field_190927_a;
        this.myItemHandler = new BinItemHandler(this);
    }
    
    public boolean upgrade(final BaseTier upgradeTier) {
        if (upgradeTier.ordinal() != this.tier.ordinal() + 1) {
            return false;
        }
        this.tier = BinTier.values()[upgradeTier.ordinal()];
        Mekanism.packetHandler.sendUpdatePacket(this);
        this.func_70296_d();
        return true;
    }
    
    public void sortStacks() {
        if (this.getItemCount() == 0 || this.itemType.func_190926_b()) {
            this.itemType = ItemStack.field_190927_a;
            this.topStack = ItemStack.field_190927_a;
            this.bottomStack = ItemStack.field_190927_a;
            this.cacheCount = 0;
            return;
        }
        int count = this.getItemCount();
        final int remain = this.tier.getStorage() - count;
        if (remain >= this.itemType.func_77976_d()) {
            this.topStack = ItemStack.field_190927_a;
        }
        else {
            (this.topStack = this.itemType.func_77946_l()).func_190920_e(this.itemType.func_77976_d() - remain);
        }
        count -= this.topStack.func_190916_E();
        (this.bottomStack = this.itemType.func_77946_l()).func_190920_e(Math.min(this.itemType.func_77976_d(), count));
        count -= this.bottomStack.func_190916_E();
        this.cacheCount = count;
    }
    
    public boolean isValid(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_190916_E() > 0 && (!(stack.func_77973_b() instanceof ItemBlockBasic) || stack.func_77952_i() != 6) && (this.itemType.func_190926_b() || ItemHandlerHelper.canItemStacksStack(this.itemType, stack));
    }
    
    public ItemStack add(final ItemStack stack, final boolean simulate) {
        if (this.isValid(stack) && (this.tier == BinTier.CREATIVE || this.getItemCount() != this.tier.getStorage())) {
            if (this.itemType.func_190926_b() && !simulate) {
                this.setItemType(stack);
            }
            if (this.tier != BinTier.CREATIVE) {
                if (this.getItemCount() + stack.func_190916_E() <= this.tier.getStorage()) {
                    if (!simulate) {
                        this.setItemCount(this.getItemCount() + stack.func_190916_E());
                    }
                    return ItemStack.field_190927_a;
                }
                final ItemStack rejects = stack.func_77946_l();
                rejects.func_190920_e(this.getItemCount() + stack.func_190916_E() - this.tier.getStorage());
                if (!simulate) {
                    this.setItemCount(this.tier.getStorage());
                }
                return rejects;
            }
            else if (!simulate) {
                this.setItemCount(Integer.MAX_VALUE);
            }
        }
        return stack;
    }
    
    public ItemStack add(final ItemStack stack) {
        return this.add(stack, false);
    }
    
    public ItemStack removeStack() {
        if (this.getItemCount() == 0) {
            return ItemStack.field_190927_a;
        }
        return this.remove(this.bottomStack.func_190916_E());
    }
    
    public ItemStack remove(final int amount, final boolean simulate) {
        if (this.getItemCount() == 0) {
            return ItemStack.field_190927_a;
        }
        final ItemStack ret = this.itemType.func_77946_l();
        ret.func_190920_e(Math.min(Math.min(amount, this.itemType.func_77976_d()), this.getItemCount()));
        if (this.tier != BinTier.CREATIVE && !simulate) {
            this.setItemCount(this.getItemCount() - ret.func_190916_E());
        }
        return ret;
    }
    
    public ItemStack remove(final int amount) {
        return this.remove(amount, false);
    }
    
    public int getItemCount() {
        return this.bottomStack.func_190916_E() + this.cacheCount + this.topStack.func_190916_E();
    }
    
    public void setItemCount(final int count) {
        this.cacheCount = Math.max(0, count);
        this.topStack = ItemStack.field_190927_a;
        this.bottomStack = ItemStack.field_190927_a;
        if (count == 0) {
            this.setItemType(ItemStack.field_190927_a);
        }
        this.func_70296_d();
    }
    
    @Override
    public void onUpdate() {
        if (!this.field_145850_b.field_72995_K) {
            this.addTicks = Math.max(0, this.addTicks - 1);
            this.delayTicks = Math.max(0, this.delayTicks - 1);
            this.sortStacks();
            if (this.getItemCount() != this.prevCount) {
                this.func_70296_d();
                MekanismUtils.saveChunk(this);
            }
            if (this.delayTicks == 0) {
                if (!this.bottomStack.func_190926_b() && this.isActive) {
                    final TileEntity tile = Coord4D.get(this).offset(EnumFacing.DOWN).getTileEntity((IBlockAccess)this.field_145850_b);
                    final ILogisticalTransporter transporter = CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY, EnumFacing.UP);
                    TransitRequest.TransitResponse response;
                    if (transporter == null) {
                        response = InventoryUtils.putStackInInventory(tile, TransitRequest.getFromStack(this.bottomStack), EnumFacing.DOWN, false);
                    }
                    else {
                        response = TransporterUtils.insert(this, transporter, TransitRequest.getFromStack(this.bottomStack), null, true, 0);
                    }
                    if (!response.isEmpty() && this.tier != BinTier.CREATIVE) {
                        this.bottomStack.func_190918_g(response.getSendingAmount());
                        this.func_70299_a(0, this.bottomStack);
                    }
                    this.delayTicks = 10;
                }
            }
            else {
                --this.delayTicks;
            }
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74757_a("isActive", this.isActive);
        nbtTags.func_74768_a("itemCount", this.cacheCount);
        nbtTags.func_74768_a("tier", this.tier.ordinal());
        if (!this.bottomStack.func_190926_b()) {
            nbtTags.func_74782_a("bottomStack", (NBTBase)this.bottomStack.func_77955_b(new NBTTagCompound()));
        }
        if (!this.topStack.func_190926_b()) {
            nbtTags.func_74782_a("topStack", (NBTBase)this.topStack.func_77955_b(new NBTTagCompound()));
        }
        if (this.getItemCount() > 0) {
            nbtTags.func_74782_a("itemType", (NBTBase)this.itemType.func_77955_b(new NBTTagCompound()));
        }
        return nbtTags;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        final boolean func_74767_n = nbtTags.func_74767_n("isActive");
        this.isActive = func_74767_n;
        this.clientActive = func_74767_n;
        this.cacheCount = nbtTags.func_74762_e("itemCount");
        this.tier = BinTier.values()[nbtTags.func_74762_e("tier")];
        this.bottomStack = new ItemStack(nbtTags.func_74775_l("bottomStack"));
        this.topStack = new ItemStack(nbtTags.func_74775_l("topStack"));
        if (this.getItemCount() > 0) {
            this.itemType = new ItemStack(nbtTags.func_74775_l("itemType"));
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.isActive);
        data.add((Object)this.getItemCount());
        data.add((Object)this.tier.ordinal());
        if (this.getItemCount() > 0) {
            data.add((Object)this.itemType);
        }
        return data;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final boolean boolean1 = dataStream.readBoolean();
            this.isActive = boolean1;
            this.clientActive = boolean1;
            this.clientAmount = dataStream.readInt();
            this.tier = BinTier.values()[dataStream.readInt()];
            if (this.clientAmount > 0) {
                this.itemType = PacketHandler.readStack(dataStream);
            }
            else {
                this.itemType = ItemStack.field_190927_a;
            }
            MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
        }
    }
    
    @Nonnull
    public ItemStack func_70301_a(final int slotID) {
        if (slotID == 1) {
            return this.topStack;
        }
        return this.bottomStack;
    }
    
    @Nonnull
    public ItemStack func_70298_a(final int slotID, final int amount) {
        if (slotID == 1) {
            return ItemStack.field_190927_a;
        }
        if (slotID == 0) {
            final int toRemove = Math.min(this.getItemCount(), amount);
            if (toRemove > 0) {
                final ItemStack ret = this.itemType.func_77946_l();
                ret.func_190920_e(toRemove);
                this.setItemCount(this.getItemCount() - toRemove);
                return ret;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Nonnull
    public ItemStack func_70304_b(final int slotID) {
        return this.func_70301_a(slotID);
    }
    
    public int func_70302_i_() {
        return 2;
    }
    
    public void func_70299_a(final int i, @Nonnull final ItemStack itemstack) {
        if (i == 0) {
            if (this.getItemCount() == 0) {
                return;
            }
            if (this.tier != BinTier.CREATIVE) {
                if (itemstack.func_190926_b()) {
                    this.setItemCount(this.getItemCount() - this.bottomStack.func_190916_E());
                }
                else {
                    this.setItemCount(this.getItemCount() - (this.bottomStack.func_190916_E() - itemstack.func_190916_E()));
                }
            }
        }
        else if (i == 1) {
            if (itemstack.func_190926_b()) {
                this.topStack = ItemStack.field_190927_a;
            }
            else if (this.isValid(itemstack) && itemstack.func_190916_E() > this.topStack.func_190916_E() && this.tier != BinTier.CREATIVE) {
                this.add(StackUtils.size(itemstack, itemstack.func_190916_E() - this.topStack.func_190916_E()));
            }
        }
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        if (!this.field_145850_b.field_72995_K) {
            MekanismUtils.saveChunk(this);
            Mekanism.packetHandler.sendUpdatePacket(this);
            this.prevCount = this.getItemCount();
            this.sortStacks();
        }
    }
    
    public void setItemType(final ItemStack stack) {
        if (stack.func_190926_b()) {
            this.itemType = ItemStack.field_190927_a;
            this.cacheCount = 0;
            this.topStack = ItemStack.field_190927_a;
            this.bottomStack = ItemStack.field_190927_a;
            return;
        }
        final ItemStack ret = stack.func_77946_l();
        ret.func_190920_e(1);
        this.itemType = ret;
    }
    
    @Nonnull
    public String func_70005_c_() {
        return LangUtils.localize(this.func_145838_q().func_149739_a() + ".Bin" + this.tier.getBaseTier().getSimpleName() + ".name");
    }
    
    public boolean func_145818_k_() {
        return true;
    }
    
    @Nonnull
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_70300_a(@Nonnull final EntityPlayer entityplayer) {
        return true;
    }
    
    public void func_174889_b(@Nonnull final EntityPlayer player) {
    }
    
    public void func_174886_c(@Nonnull final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int i, @Nonnull final ItemStack itemstack) {
        return i == 1 && this.isValid(itemstack);
    }
    
    public boolean func_191420_l() {
        return this.getItemCount() == 0;
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public void func_174888_l() {
    }
    
    @Nonnull
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        if (side == EnumFacing.UP) {
            return TileEntityBin.UPSLOTS;
        }
        if (side == EnumFacing.DOWN) {
            return TileEntityBin.DOWNSLOTS;
        }
        return InventoryUtils.EMPTY;
    }
    
    public boolean func_180462_a(final int i, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        return this.func_94041_b(i, itemstack);
    }
    
    public boolean func_180461_b(final int i, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        return i == 0 && this.isValid(itemstack);
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    public boolean getActive() {
        return this.isActive;
    }
    
    public void setActive(final boolean active) {
        this.isActive = active;
        if (this.clientActive != active) {
            Mekanism.packetHandler.sendUpdatePacket(this);
            this.clientActive = active;
        }
    }
    
    public boolean renderUpdate() {
        return true;
    }
    
    public boolean lightUpdate() {
        return true;
    }
    
    public int getRedstoneLevel() {
        return MekanismUtils.redstoneLevelFromContents(this.getItemCount(), this.getMaxStoredCount());
    }
    
    public int getMaxStoredCount() {
        return this.tier.getStorage();
    }
    
    public EnumActionResult onSneakRightClick(final EntityPlayer player, final EnumFacing side) {
        this.setActive(!this.getActive());
        this.field_145850_b.func_184148_a((EntityPlayer)null, (double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), SoundEvents.field_187909_gi, SoundCategory.BLOCKS, 0.3f, 1.0f);
        return EnumActionResult.SUCCESS;
    }
    
    public EnumActionResult onRightClick(final EntityPlayer player, final EnumFacing side) {
        return EnumActionResult.PASS;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.CONFIGURABLE_CAPABILITY || capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.CONFIGURABLE_CAPABILITY) {
            return (T)Capabilities.CONFIGURABLE_CAPABILITY.cast((Object)this);
        }
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.myItemHandler);
        }
        return super.getCapability(capability, side);
    }
    
    static {
        UPSLOTS = new int[] { 1 };
        DOWNSLOTS = new int[] { 0 };
    }
    
    private class BinItemHandler implements IItemHandler
    {
        private TileEntityBin tileEntityBin;
        
        public BinItemHandler(final TileEntityBin tileEntityBin) {
            this.tileEntityBin = tileEntityBin;
        }
        
        public int getSlotLimit(final int slot) {
            if (slot != 0) {
                return 0;
            }
            return TileEntityBin.this.tier.getStorage();
        }
        
        public int getSlots() {
            return 1;
        }
        
        public boolean isItemValid(final int slot, @Nonnull final ItemStack stack) {
            return slot == 0;
        }
        
        @Nonnull
        public ItemStack getStackInSlot(final int slot) {
            if (slot != 0 || this.tileEntityBin.itemType.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
            return StackUtils.size(this.tileEntityBin.itemType, this.tileEntityBin.getItemCount());
        }
        
        @Nonnull
        public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
            return (slot != 0) ? ItemStack.field_190927_a : this.tileEntityBin.add(stack, simulate);
        }
        
        @Nonnull
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            return (slot != 0) ? ItemStack.field_190927_a : this.tileEntityBin.remove(amount, simulate);
        }
    }
}
