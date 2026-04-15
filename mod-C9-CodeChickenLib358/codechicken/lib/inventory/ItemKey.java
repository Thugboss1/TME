// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory;

import com.google.common.base.Objects;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class ItemKey implements Comparable<ItemKey>
{
    public ItemStack stack;
    private int hashcode;
    
    public ItemKey(@Nonnull final ItemStack k) {
        this.hashcode = 0;
        this.stack = k;
    }
    
    public ItemKey(final Item item, final int damage) {
        this(new ItemStack(item, 1, damage));
    }
    
    public ItemKey(final Item item, final NBTTagCompound tag) {
        this(item, 32767, tag);
    }
    
    public ItemKey(final Item item, final int damage, final NBTTagCompound tag) {
        this(item, damage);
        this.stack.func_77982_d(tag);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof ItemKey)) {
            return false;
        }
        final ItemKey k = (ItemKey)obj;
        return this.stack.func_77973_b() == k.stack.func_77973_b() && InventoryUtils.actualDamage(this.stack) == InventoryUtils.actualDamage(k.stack) && Objects.equal((Object)this.stack.func_77978_p(), (Object)k.stack.func_77978_p());
    }
    
    @Override
    public int hashCode() {
        return (this.hashcode != 0) ? this.hashcode : (this.hashcode = Objects.hashCode(new Object[] { this.stack.func_77973_b(), InventoryUtils.actualDamage(this.stack), this.stack.func_77978_p() }));
    }
    
    public int compareInt(final int a, final int b) {
        return (a == b) ? 0 : ((a < b) ? -1 : 1);
    }
    
    @Override
    public int compareTo(final ItemKey o) {
        if (this.stack.func_77973_b() != o.stack.func_77973_b()) {
            return this.compareInt(Item.func_150891_b(this.stack.func_77973_b()), Item.func_150891_b(o.stack.func_77973_b()));
        }
        if (InventoryUtils.actualDamage(this.stack) != InventoryUtils.actualDamage(o.stack)) {
            return this.compareInt(InventoryUtils.actualDamage(this.stack), InventoryUtils.actualDamage(o.stack));
        }
        return 0;
    }
}
