// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory;

import java.util.List;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraft.inventory.IInventory;

public class MappedInventoryAccess implements IInventory
{
    public static final InventoryAccessor fullAccess;
    private ArrayList<Integer> slotMap;
    private IInventory inv;
    private ArrayList<InventoryAccessor> accessors;
    
    public MappedInventoryAccess(final IInventory inv, final InventoryAccessor... accessors) {
        this.slotMap = new ArrayList<Integer>();
        this.accessors = new ArrayList<InventoryAccessor>();
        this.inv = inv;
        Collections.addAll(this.accessors, accessors);
        this.reset();
    }
    
    public void reset() {
        this.slotMap.clear();
        int i = 0;
    Label_0009:
        while (i < this.inv.func_70302_i_()) {
            while (true) {
                for (final InventoryAccessor a : this.accessors) {
                    if (!a.canAccessSlot(i)) {
                        ++i;
                        continue Label_0009;
                    }
                }
                this.slotMap.add(i);
                continue;
            }
        }
    }
    
    public int func_70302_i_() {
        return this.slotMap.size();
    }
    
    public boolean func_191420_l() {
        return this.inv.func_191420_l();
    }
    
    @Nonnull
    public ItemStack func_70301_a(final int slot) {
        return this.inv.func_70301_a((int)this.slotMap.get(slot));
    }
    
    @Nonnull
    public ItemStack func_70298_a(final int slot, final int amount) {
        return this.inv.func_70298_a((int)this.slotMap.get(slot), amount);
    }
    
    @Nonnull
    public ItemStack func_70304_b(final int slot) {
        return this.inv.func_70304_b((int)this.slotMap.get(slot));
    }
    
    public void func_70299_a(final int slot, @Nonnull final ItemStack stack) {
        this.inv.func_70299_a((int)this.slotMap.get(slot), stack);
    }
    
    public int func_70297_j_() {
        return this.inv.func_70297_j_();
    }
    
    public void func_70296_d() {
        this.inv.func_70296_d();
    }
    
    public boolean func_70300_a(@Nonnull final EntityPlayer player) {
        return this.inv.func_70300_a(player);
    }
    
    public void addAccessor(final InventoryAccessor accessor) {
        this.accessors.add(accessor);
        this.reset();
    }
    
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack stack) {
        return this.inv.func_94041_b((int)this.slotMap.get(slot), stack);
    }
    
    public void func_174889_b(@Nonnull final EntityPlayer player) {
        this.inv.func_174889_b(player);
    }
    
    public void func_174886_c(@Nonnull final EntityPlayer player) {
        this.inv.func_174886_c(player);
    }
    
    public int func_174887_a_(final int id) {
        return this.inv.func_174887_a_(id);
    }
    
    public void func_174885_b(final int id, final int value) {
        this.inv.func_174885_b(id, value);
    }
    
    public int func_174890_g() {
        return this.inv.func_174890_g();
    }
    
    public void func_174888_l() {
        this.inv.func_174888_l();
    }
    
    @Nonnull
    public String func_70005_c_() {
        return this.inv.func_70005_c_();
    }
    
    public boolean func_145818_k_() {
        return this.inv.func_145818_k_();
    }
    
    @Nonnull
    public ITextComponent func_145748_c_() {
        return this.inv.func_145748_c_();
    }
    
    public List<InventoryAccessor> accessors() {
        return this.accessors;
    }
    
    static {
        fullAccess = (slot -> true);
    }
    
    public interface InventoryAccessor
    {
        boolean canAccessSlot(final int p0);
    }
}
