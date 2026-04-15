// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.block.tile;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.ISidedInventory;

public abstract class TileSimpleInventory extends TileMod implements ISidedInventory
{
    protected NonNullList<ItemStack> inventorySlots;
    private String name;
    
    public TileSimpleInventory() {
        this.inventorySlots = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a);
        this.name = null;
    }
    
    @Override
    public void readSharedNBT(final NBTTagCompound par1NBTTagCompound) {
        if (!this.needsToSyncInventory()) {
            return;
        }
        final NBTTagList var2 = par1NBTTagCompound.func_150295_c("Items", 10);
        this.func_174888_l();
        for (int var3 = 0; var3 < var2.func_74745_c(); ++var3) {
            final NBTTagCompound var4 = var2.func_150305_b(var3);
            final byte var5 = var4.func_74771_c("Slot");
            if (var5 >= 0 && var5 < this.inventorySlots.size()) {
                this.inventorySlots.set((int)var5, (Object)new ItemStack(var4));
            }
        }
    }
    
    @Override
    public void writeSharedNBT(final NBTTagCompound par1NBTTagCompound) {
        if (!this.needsToSyncInventory()) {
            return;
        }
        final NBTTagList var2 = new NBTTagList();
        for (int var3 = 0; var3 < this.inventorySlots.size(); ++var3) {
            if (!((ItemStack)this.inventorySlots.get(var3)).func_190926_b()) {
                final NBTTagCompound var4 = new NBTTagCompound();
                var4.func_74774_a("Slot", (byte)var3);
                ((ItemStack)this.inventorySlots.get(var3)).func_77955_b(var4);
                var2.func_74742_a((NBTBase)var4);
            }
        }
        par1NBTTagCompound.func_74782_a("Items", (NBTBase)var2);
    }
    
    protected boolean needsToSyncInventory() {
        return true;
    }
    
    @Nonnull
    public ItemStack func_70301_a(final int i) {
        return (ItemStack)this.inventorySlots.get(i);
    }
    
    @Nonnull
    public ItemStack func_70298_a(final int i, final int j) {
        if (((ItemStack)this.inventorySlots.get(i)).func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (((ItemStack)this.inventorySlots.get(i)).func_190916_E() <= j) {
            final ItemStack stackAt = (ItemStack)this.inventorySlots.get(i);
            this.inventorySlots.set(i, (Object)ItemStack.field_190927_a);
            this.inventoryChanged(i);
            return stackAt;
        }
        final ItemStack stackAt = ((ItemStack)this.inventorySlots.get(i)).func_77979_a(j);
        if (((ItemStack)this.inventorySlots.get(i)).func_190916_E() == 0) {
            this.inventorySlots.set(i, (Object)ItemStack.field_190927_a);
        }
        this.inventoryChanged(i);
        return stackAt;
    }
    
    @Nonnull
    public ItemStack func_70304_b(final int i) {
        final ItemStack stack = this.func_70301_a(i);
        this.func_70299_a(i, ItemStack.field_190927_a);
        this.inventoryChanged(i);
        return stack;
    }
    
    public void func_70299_a(final int i, @Nonnull final ItemStack itemstack) {
        this.inventorySlots.set(i, (Object)itemstack);
        this.inventoryChanged(i);
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_191420_l() {
        for (int i = 0; i < this.func_70302_i_(); ++i) {
            final ItemStack stack = this.func_70301_a(i);
            if (!stack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public boolean func_70300_a(@Nonnull final EntityPlayer entityplayer) {
        return this.func_145831_w().func_175625_s(this.func_174877_v()) == this && entityplayer.func_70092_e(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5) <= 64.0;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)new SidedInvWrapper((ISidedInventory)this, facing));
        }
        return null;
    }
    
    public boolean func_94041_b(final int i, @Nonnull final ItemStack itemstack) {
        return true;
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public void func_174889_b(@Nonnull final EntityPlayer player) {
    }
    
    public void func_174886_c(@Nonnull final EntityPlayer player) {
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
        this.inventorySlots = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a);
    }
    
    @Nonnull
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentTranslation(this.func_70005_c_(), new Object[0]);
    }
    
    @Nonnull
    public String func_70005_c_() {
        if (this.name == null) {
            this.name = new ItemStack(this.field_145850_b.func_180495_p(this.func_174877_v()).func_177230_c()).func_77977_a() + ".name";
        }
        return this.name;
    }
    
    public void inventoryChanged(final int i) {
    }
    
    public boolean isAutomationEnabled() {
        return true;
    }
    
    public boolean func_180461_b(final int index, @Nonnull final ItemStack stack, @Nonnull final EnumFacing direction) {
        return this.isAutomationEnabled();
    }
    
    public boolean func_180462_a(final int index, @Nonnull final ItemStack itemStackIn, @Nonnull final EnumFacing direction) {
        return this.isAutomationEnabled();
    }
    
    @Nonnull
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        if (this.isAutomationEnabled()) {
            final int[] slots = new int[this.func_70302_i_()];
            for (int i = 0; i < slots.length; ++i) {
                slots[i] = i;
            }
            return slots;
        }
        return new int[0];
    }
}
