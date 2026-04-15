// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import noppes.npcs.NoppesUtilServer;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.IInventory;

public class InventoryNPC implements IInventory
{
    private String inventoryTitle;
    private int slotsCount;
    public final NonNullList<ItemStack> inventoryContents;
    private Container con;
    
    public InventoryNPC(final String s, final int i, final Container con) {
        this.con = con;
        this.inventoryTitle = s;
        this.slotsCount = i;
        this.inventoryContents = (NonNullList<ItemStack>)NonNullList.func_191197_a(i, (Object)ItemStack.field_190927_a);
    }
    
    public ItemStack func_70301_a(final int i) {
        return (ItemStack)this.inventoryContents.get(i);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        return ItemStackHelper.func_188382_a((List)this.inventoryContents, index, count);
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        this.inventoryContents.set(index, (Object)stack);
        if (!stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
    }
    
    public int func_70302_i_() {
        return this.slotsCount;
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_70300_a(final EntityPlayer entityplayer) {
        return false;
    }
    
    public ItemStack func_70304_b(final int i) {
        return ItemStackHelper.func_188383_a((List)this.inventoryContents, i);
    }
    
    public boolean func_94041_b(final int i, final ItemStack itemstack) {
        return true;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.inventoryTitle);
    }
    
    public boolean func_145818_k_() {
        return true;
    }
    
    public void func_70296_d() {
        this.con.func_75130_a((IInventory)this);
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public String func_70005_c_() {
        return null;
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
    
    public boolean func_191420_l() {
        for (int slot = 0; slot < this.func_70302_i_(); ++slot) {
            final ItemStack item = this.func_70301_a(slot);
            if (!NoppesUtilServer.IsItemStackNull(item) && !item.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
}
