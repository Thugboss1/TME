// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import forestry.core.config.Constants;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;

public class FakeInventoryAdapter implements IInventoryAdapter
{
    @Nullable
    private static FakeInventoryAdapter instance;
    
    public static FakeInventoryAdapter instance() {
        if (FakeInventoryAdapter.instance == null) {
            FakeInventoryAdapter.instance = new FakeInventoryAdapter();
        }
        return FakeInventoryAdapter.instance;
    }
    
    private FakeInventoryAdapter() {
    }
    
    public boolean func_191420_l() {
        return true;
    }
    
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return false;
    }
    
    public boolean isLocked(final int slotIndex) {
        return false;
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return Constants.SLOTS_NONE;
    }
    
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return false;
    }
    
    public boolean func_180462_a(final int index, final ItemStack itemStackIn, final EnumFacing direction) {
        return false;
    }
    
    public int func_70302_i_() {
        return 0;
    }
    
    public ItemStack func_70301_a(final int p_70301_1_) {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_70298_a(final int p_70298_1_, final int p_70298_2_) {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_70304_b(final int index) {
        return ItemStack.field_190927_a;
    }
    
    public void func_70299_a(final int p_70299_1_, final ItemStack p_70299_2_) {
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    public String func_70005_c_() {
        return "";
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public int func_70297_j_() {
        return 0;
    }
    
    public void func_70296_d() {
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return false;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int p_94041_1_, final ItemStack p_94041_2_) {
        return false;
    }
    
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        return nbttagcompound;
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
}
