// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.entities;

import forestry.core.inventory.IInventoryAdapter;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import forestry.core.utils.InventoryUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import forestry.core.tiles.IFilterSlotDelegate;
import net.minecraft.inventory.ISidedInventory;

public abstract class EntityMinecartContainerForestry extends EntityMinecartForestry implements ISidedInventory, IFilterSlotDelegate
{
    private boolean dropContentsWhenDead;
    
    public EntityMinecartContainerForestry(final World world) {
        super(world);
        this.dropContentsWhenDead = true;
    }
    
    public EntityMinecartContainerForestry(final World world, final double posX, final double posY, final double posZ) {
        super(world, posX, posY, posZ);
        this.dropContentsWhenDead = true;
    }
    
    protected void func_70037_a(final NBTTagCompound nbtTagCompound) {
        super.func_70037_a(nbtTagCompound);
        this.getInternalInventory().readFromNBT(nbtTagCompound);
    }
    
    protected void func_70014_b(final NBTTagCompound nbtTagCompound) {
        super.func_70014_b(nbtTagCompound);
        this.getInternalInventory().writeToNBT(nbtTagCompound);
    }
    
    public void func_70106_y() {
        if (this.dropContentsWhenDead && !this.field_70170_p.field_72995_K) {
            InventoryUtil.dropInventory((IInventory)this.getInternalInventory(), this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v);
        }
        super.func_70106_y();
    }
    
    protected void func_94101_h() {
        final int redstoneLevel = 15 - Container.func_94526_b((IInventory)this);
        final double drag = 0.98f + redstoneLevel * 0.001f;
        this.field_70159_w *= drag;
        this.field_70181_x *= 0.0;
        this.field_70179_y *= drag;
    }
    
    public Entity func_184204_a(final int dimensionIn) {
        this.dropContentsWhenDead = false;
        return super.func_184204_a(dimensionIn);
    }
    
    public boolean func_191420_l() {
        return this.getInternalInventory().func_191420_l();
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return !this.field_70128_L && player.func_70032_d((Entity)this) <= 64.0;
    }
    
    public int func_70302_i_() {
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
    
    public ITextComponent func_145748_c_() {
        return this.getInternalInventory().func_145748_c_();
    }
    
    public boolean func_145818_k_() {
        return false;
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
    
    public boolean func_180462_a(final int slot, final ItemStack stack, final EnumFacing side) {
        return this.getInternalInventory().func_180462_a(slot, stack, side);
    }
    
    public boolean func_180461_b(final int slot, final ItemStack stack, final EnumFacing side) {
        return this.getInternalInventory().func_180461_b(slot, stack, side);
    }
    
    public void func_70296_d() {
    }
    
    protected abstract IInventoryAdapter getInternalInventory();
    
    public int func_174887_a_(final int id) {
        return this.getInternalInventory().func_174887_a_(id);
    }
    
    public void func_174885_b(final int id, final int value) {
        this.getInternalInventory().func_174885_b(id, value);
    }
    
    public int func_174890_g() {
        return this.getInternalInventory().func_174890_g();
    }
    
    public void func_174888_l() {
        this.getInternalInventory().func_174888_l();
    }
}
