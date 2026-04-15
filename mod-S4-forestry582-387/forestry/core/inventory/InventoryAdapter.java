// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import forestry.core.utils.InventoryUtil;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.config.Constants;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.inventory.IInventory;
import forestry.core.network.IStreamable;

public class InventoryAdapter implements IInventoryAdapter, IStreamable
{
    private final IInventory inventory;
    private boolean allowAutomation;
    @Nullable
    private int[] slotMap;
    
    public InventoryAdapter(final int size, final String name) {
        this(size, name, 64);
    }
    
    public InventoryAdapter(final int size, final String name, final int stackLimit) {
        this((IInventory)new InventoryPlain(size, name, stackLimit));
    }
    
    public InventoryAdapter(final IInventory inventory) {
        this.allowAutomation = true;
        this.inventory = inventory;
        this.configureSided();
    }
    
    public InventoryAdapter disableAutomation() {
        this.allowAutomation = false;
        return this;
    }
    
    public InventoryAdapter copy() {
        final InventoryAdapter copy = new InventoryAdapter(this.inventory.func_70302_i_(), this.inventory.func_70005_c_(), this.inventory.func_70297_j_());
        for (int i = 0; i < this.inventory.func_70302_i_(); ++i) {
            if (!this.inventory.func_70301_a(i).func_190926_b()) {
                copy.func_70299_a(i, this.inventory.func_70301_a(i).func_77946_l());
            }
        }
        return copy;
    }
    
    public boolean func_191420_l() {
        return this.inventory.func_191420_l();
    }
    
    public int func_70302_i_() {
        return this.inventory.func_70302_i_();
    }
    
    public ItemStack func_70301_a(final int slotId) {
        return this.inventory.func_70301_a(slotId);
    }
    
    public ItemStack func_70298_a(final int slotId, final int count) {
        return this.inventory.func_70298_a(slotId, count);
    }
    
    public void func_70299_a(final int slotId, final ItemStack itemstack) {
        this.inventory.func_70299_a(slotId, itemstack);
    }
    
    public String func_70005_c_() {
        return this.inventory.func_70005_c_();
    }
    
    public int func_70297_j_() {
        return this.inventory.func_70297_j_();
    }
    
    public void func_70296_d() {
        this.inventory.func_70296_d();
    }
    
    public ItemStack func_70304_b(final int slotIndex) {
        return this.inventory.func_70304_b(slotIndex);
    }
    
    public boolean func_70300_a(final EntityPlayer entityplayer) {
        return true;
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString("");
    }
    
    public boolean func_94041_b(final int i, final ItemStack itemstack) {
        return true;
    }
    
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return true;
    }
    
    public boolean isLocked(final int slotIndex) {
        return false;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        if (this.allowAutomation && this.slotMap != null) {
            return this.slotMap;
        }
        return Constants.SLOTS_NONE;
    }
    
    private void configureSided() {
        final int count = this.func_70302_i_();
        this.slotMap = new int[count];
        for (int i = 0; i < count; ++i) {
            this.slotMap[i] = i;
        }
    }
    
    public boolean func_180462_a(final int slot, final ItemStack stack, final EnumFacing side) {
        return this.func_94041_b(slot, stack);
    }
    
    public boolean func_180461_b(final int slot, final ItemStack stack, final EnumFacing side) {
        return false;
    }
    
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        InventoryUtil.readFromNBT((IInventory)this, nbttagcompound);
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        InventoryUtil.writeToNBT((IInventory)this, nbttagcompound);
        return nbttagcompound;
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        data.writeInventory(this.inventory);
    }
    
    @Override
    public void readData(final PacketBufferForestry data) throws IOException {
        data.readInventory(this.inventory);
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
}
