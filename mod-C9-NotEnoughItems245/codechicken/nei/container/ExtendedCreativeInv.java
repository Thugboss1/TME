// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.container;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import codechicken.lib.util.ArrayUtils;
import codechicken.nei.NEIClientConfig;
import net.minecraftforge.fml.relauncher.Side;
import codechicken.nei.PlayerSave;
import net.minecraft.inventory.IInventory;

public class ExtendedCreativeInv implements IInventory
{
    PlayerSave playerSave;
    Side side;
    
    public ExtendedCreativeInv(final PlayerSave playerSave, final Side side) {
        this.playerSave = playerSave;
        this.side = side;
    }
    
    public int func_70302_i_() {
        return 54;
    }
    
    public boolean func_191420_l() {
        ItemStack[] items;
        if (this.side.isClient()) {
            items = NEIClientConfig.creativeInv;
        }
        else {
            items = this.playerSave.creativeInv;
        }
        return ArrayUtils.count((Object[])items, stack -> !stack.func_190926_b()) <= 0;
    }
    
    public ItemStack func_70301_a(final int slot) {
        if (this.side.isClient()) {
            return NEIClientConfig.creativeInv[slot];
        }
        return this.playerSave.creativeInv[slot];
    }
    
    public ItemStack func_70298_a(final int slot, final int size) {
        final ItemStack item = this.func_70301_a(slot);
        if (item == null) {
            return null;
        }
        if (item.func_190916_E() <= size) {
            this.func_70299_a(slot, ItemStack.field_190927_a);
            this.func_70296_d();
            return item;
        }
        final ItemStack itemstack1 = item.func_77979_a(size);
        if (item.func_190916_E() == 0) {
            this.func_70299_a(slot, ItemStack.field_190927_a);
        }
        this.func_70296_d();
        return itemstack1;
    }
    
    public ItemStack func_70304_b(final int slot) {
        synchronized (this) {
            final ItemStack stack = this.func_70301_a(slot);
            this.func_70299_a(slot, ItemStack.field_190927_a);
            return stack;
        }
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        if (this.side.isClient()) {
            NEIClientConfig.creativeInv[slot] = stack;
        }
        else {
            this.playerSave.creativeInv[slot] = stack;
        }
        this.func_70296_d();
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public void func_70296_d() {
        if (this.side.isServer()) {
            this.playerSave.setCreativeDirty();
        }
    }
    
    public boolean func_70300_a(final EntityPlayer var1) {
        return true;
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return true;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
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
    
    public String func_70005_c_() {
        return null;
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        return null;
    }
}
