// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.inventory;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.Item;

public class ComparableItemStack
{
    public static final OreValidator DEFAULT_VALIDATOR;
    public static final String BLOCK = "block";
    public static final String ORE = "ore";
    public static final String DUST = "dust";
    public static final String INGOT = "ingot";
    public static final String NUGGET = "nugget";
    public static final String GEM = "gem";
    public static final String PLATE = "plate";
    public Item item;
    public int metadata;
    public int stackSize;
    public int oreID;
    public String oreName;
    
    public ComparableItemStack(final String oreName) {
        this(ItemHelper.getOre(oreName));
    }
    
    public ComparableItemStack(final ItemStack stack) {
        this.item = Items.field_190931_a;
        this.metadata = -1;
        this.stackSize = -1;
        this.oreID = -1;
        this.oreName = "Unknown";
        this.item = stack.func_77973_b();
        this.metadata = ItemHelper.getItemDamage(stack);
        if (!stack.func_190926_b()) {
            this.stackSize = stack.func_190916_E();
            this.oreID = ItemHelper.oreProxy.getOreID(stack);
            this.oreName = ItemHelper.oreProxy.getOreName(this.oreID);
        }
    }
    
    public ComparableItemStack(final Item item, final int metadata, final int stackSize) {
        this.item = Items.field_190931_a;
        this.metadata = -1;
        this.stackSize = -1;
        this.oreID = -1;
        this.oreName = "Unknown";
        this.item = item;
        this.metadata = metadata;
        this.stackSize = stackSize;
        this.oreID = ItemHelper.oreProxy.getOreID(this.toItemStack());
        this.oreName = ItemHelper.oreProxy.getOreName(this.oreID);
    }
    
    public ComparableItemStack(final ComparableItemStack stack) {
        this.item = Items.field_190931_a;
        this.metadata = -1;
        this.stackSize = -1;
        this.oreID = -1;
        this.oreName = "Unknown";
        this.item = stack.item;
        this.metadata = stack.metadata;
        this.stackSize = stack.stackSize;
        this.oreID = stack.oreID;
        this.oreName = stack.oreName;
    }
    
    public boolean isEqual(final ComparableItemStack other) {
        if (other == null) {
            return false;
        }
        if (this.metadata == other.metadata) {
            if (this.item == other.item) {
                return true;
            }
            if (this.item != null && other.item != null) {
                return this.item.delegate.get() == other.item.delegate.get();
            }
        }
        return false;
    }
    
    public boolean isItemEqual(final ComparableItemStack other) {
        return other != null && ((this.oreID != -1 && this.oreID == other.oreID) || this.isEqual(other));
    }
    
    public boolean isStackEqual(final ComparableItemStack other) {
        return this.isItemEqual(other) && this.stackSize == other.stackSize;
    }
    
    public int getId() {
        return Item.func_150891_b(this.item);
    }
    
    public ItemStack toItemStack() {
        return (this.item != Items.field_190931_a) ? new ItemStack(this.item, this.stackSize, this.metadata) : ItemStack.field_190927_a;
    }
    
    public ComparableItemStack clone() {
        return new ComparableItemStack(this);
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ComparableItemStack && this.isItemEqual((ComparableItemStack)o);
    }
    
    @Override
    public int hashCode() {
        return (this.oreID != -1) ? this.oreName.hashCode() : ((this.metadata & 0xFFFF) | this.getId() << 16);
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder(768);
        builder.append(this.getClass().getName()).append('@');
        builder.append(System.identityHashCode(this)).append('{');
        builder.append("ID:").append(this.getId()).append(", ");
        builder.append("DMG:").append(this.metadata).append(", ");
        builder.append("ORE:").append(this.oreID).append('|').append(this.oreName).append(", ");
        builder.append("ITM:");
        if (this.item == null) {
            builder.append("null");
        }
        else {
            builder.append(this.item.getClass().getName()).append('@');
            builder.append(System.identityHashCode(this.item)).append(' ');
            builder.append('[').append(this.item.getRegistryName()).append(']');
        }
        builder.append('}');
        return builder.toString();
    }
    
    static {
        (DEFAULT_VALIDATOR = new OreValidator()).addPrefix("block");
        ComparableItemStack.DEFAULT_VALIDATOR.addPrefix("ore");
        ComparableItemStack.DEFAULT_VALIDATOR.addPrefix("dust");
        ComparableItemStack.DEFAULT_VALIDATOR.addPrefix("ingot");
        ComparableItemStack.DEFAULT_VALIDATOR.addPrefix("nugget");
        ComparableItemStack.DEFAULT_VALIDATOR.addPrefix("gem");
        ComparableItemStack.DEFAULT_VALIDATOR.addPrefix("plate");
    }
}
