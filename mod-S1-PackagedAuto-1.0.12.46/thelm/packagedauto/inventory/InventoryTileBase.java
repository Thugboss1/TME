// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.inventory;

import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraft.inventory.ItemStackHelper;
import java.util.Iterator;
import java.util.stream.IntStream;
import java.util.IdentityHashMap;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import thelm.packagedauto.tile.TileBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.ISidedInventory;

public class InventoryTileBase implements ISidedInventory
{
    public final NonNullList<ItemStack> stacks;
    public final TileBase tile;
    public int[] slots;
    protected Map<EnumFacing, IItemHandlerModifiable> wrapperMap;
    
    public InventoryTileBase(final TileBase tile, final int size) {
        this.wrapperMap = new IdentityHashMap<EnumFacing, IItemHandlerModifiable>(7);
        this.tile = tile;
        this.stacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
        this.slots = IntStream.range(0, size).toArray();
    }
    
    public int func_70302_i_() {
        return this.stacks.size();
    }
    
    public boolean func_191420_l() {
        for (final ItemStack stack : this.stacks) {
            if (!stack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public ItemStack func_70301_a(final int index) {
        return (ItemStack)((index >= 0 && index < this.stacks.size()) ? this.stacks.get(index) : ItemStack.field_190927_a);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack stack = ItemStackHelper.func_188382_a((List)this.stacks, index, count);
        this.func_70296_d();
        return stack;
    }
    
    public ItemStack func_70304_b(final int index) {
        final ItemStack stack = ItemStackHelper.func_188383_a((List)this.stacks, index);
        this.func_70296_d();
        return stack;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        if (index >= 0 && index < this.stacks.size()) {
            this.stacks.set(index, (Object)stack);
        }
        this.func_70296_d();
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public void func_70296_d() {
        if (this.tile != null) {
            this.tile.func_70296_d();
        }
    }
    
    public void syncTile(final boolean rerender) {
        if (this.tile != null) {
            this.tile.syncTile(rerender);
        }
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return this.tile != null && player.func_70092_e(this.tile.func_174877_v().func_177958_n() + 0.5, this.tile.func_174877_v().func_177956_o() + 0.5, this.tile.func_174877_v().func_177952_p() + 0.5) <= 64.0;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return true;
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
        this.stacks.clear();
    }
    
    public String func_70005_c_() {
        return (this.tile != null) ? this.tile.func_70005_c_() : "[null]";
    }
    
    public boolean func_145818_k_() {
        return this.tile != null && this.tile.func_145818_k_();
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)((this.tile != null) ? this.tile.func_145748_c_() : new TextComponentString("[null]"));
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return this.slots;
    }
    
    public boolean func_180462_a(final int index, final ItemStack itemStackIn, final EnumFacing direction) {
        return true;
    }
    
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return true;
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.stacks.clear();
        ItemStackHelper.func_191283_b(nbt, (NonNullList)this.stacks);
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        return ItemStackHelper.func_191282_a(nbt, (NonNullList)this.stacks);
    }
    
    public IItemHandlerModifiable getWrapperForDirection(final EnumFacing direction) {
        return this.wrapperMap.computeIfAbsent(direction, f -> new SidedInvWrapper((ISidedInventory)this, f));
    }
}
