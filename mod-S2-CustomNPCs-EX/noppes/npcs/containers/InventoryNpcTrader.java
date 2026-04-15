// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.NoppesUtilServer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.IInventory;

public class InventoryNpcTrader implements IInventory
{
    private String inventoryTitle;
    private int slotsCount;
    public final NonNullList<ItemStack> inventoryContents;
    private ContainerNPCTrader con;
    
    public InventoryNpcTrader(final String s, final int i, final ContainerNPCTrader con) {
        this.con = con;
        this.inventoryTitle = s;
        this.slotsCount = i;
        this.inventoryContents = (NonNullList<ItemStack>)NonNullList.func_191197_a(i, (Object)ItemStack.field_190927_a);
    }
    
    public ItemStack func_70301_a(final int i) {
        final ItemStack toBuy = (ItemStack)this.inventoryContents.get(i);
        if (NoppesUtilServer.IsItemStackNull(toBuy)) {
            return ItemStack.field_190927_a;
        }
        return toBuy.func_77946_l();
    }
    
    public ItemStack func_70298_a(final int i, final int j) {
        final ItemStack stack = (ItemStack)this.inventoryContents.get(i);
        if (!NoppesUtilServer.IsItemStackNull(stack)) {
            return stack.func_77946_l();
        }
        return ItemStack.field_190927_a;
    }
    
    public void func_70299_a(final int i, final ItemStack itemstack) {
        if (!itemstack.func_190926_b()) {
            this.inventoryContents.set(i, (Object)itemstack.func_77946_l());
        }
        this.func_70296_d();
    }
    
    public int func_70302_i_() {
        return this.slotsCount;
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_70300_a(final EntityPlayer entityplayer) {
        return true;
    }
    
    public ItemStack func_70304_b(final int i) {
        return (ItemStack)this.inventoryContents.set(i, (Object)ItemStack.field_190927_a);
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
