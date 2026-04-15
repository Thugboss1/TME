// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.gameobject;

import io.github.phantamanta44.libnine.util.helper.OreDictUtils;
import java.util.Objects;
import java.util.function.Consumer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;

public class ItemIdentity
{
    public static final ItemIdentity AIR;
    private final Item item;
    private final int meta;
    @Nullable
    private final NBTTagCompound dataTag;
    
    public static ItemIdentity getForStack(final ItemStack stack) {
        return stack.func_190926_b() ? ItemIdentity.AIR : new ItemIdentity(stack.func_77973_b(), stack.func_77960_j(), stack.func_77942_o() ? stack.func_77978_p() : null);
    }
    
    public ItemIdentity(final Item item, final int meta, @Nullable final NBTTagCompound dataTag) {
        this.item = item;
        this.meta = meta;
        this.dataTag = dataTag;
    }
    
    public ItemIdentity(final Item item, final int meta) {
        this(item, meta, null);
    }
    
    public ItemIdentity(final Item item) {
        this(item, 32767);
    }
    
    public Item getItem() {
        return this.item;
    }
    
    public int getMeta() {
        return this.meta;
    }
    
    @Nullable
    public NBTTagCompound getDataTag() {
        return (this.dataTag != null) ? this.dataTag.func_74737_b() : null;
    }
    
    public boolean isAir() {
        return this.item == Items.field_190931_a;
    }
    
    public ItemIdentity mutate(final Consumer<ItemStack> mutator) {
        final ItemStack stack = this.createStack(1);
        mutator.accept(stack);
        return getForStack(stack);
    }
    
    public ItemStack createStack(final int count) {
        if (this.isAir()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack stack = new ItemStack(this.item, count, (this.meta == 32767) ? 0 : this.meta);
        if (this.dataTag != null) {
            stack.func_77982_d(this.dataTag.func_74737_b());
        }
        return stack;
    }
    
    public boolean matches(final ItemStack stack) {
        if (this.isAir()) {
            return stack.func_190926_b();
        }
        return stack.func_77973_b() == this.item && (this.meta == 32767 || stack.func_77960_j() == this.meta) && ((this.dataTag == null) ? (!stack.func_77942_o()) : (stack.func_77942_o() && this.dataTag.equals((Object)Objects.requireNonNull(stack.func_77978_p()))));
    }
    
    public boolean matchesOreDict(final String oreName) {
        return OreDictUtils.matchesOredict(this.createStack(1), oreName);
    }
    
    @Override
    public int hashCode() {
        if (this.isAir()) {
            return 0;
        }
        return this.item.hashCode() * 523 ^ this.meta * 17 ^ ((this.dataTag == null) ? -559038737 : this.dataTag.hashCode());
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof ItemIdentity)) {
            return false;
        }
        final ItemIdentity o = (ItemIdentity)obj;
        return (this.isAir() && o.isAir()) || (this.item == o.item && this.meta == o.meta && Objects.equals(this.dataTag, o.dataTag));
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.item.getRegistryName()).append(":").append(this.meta);
        if (this.dataTag != null) {
            sb.append(" ").append(this.dataTag);
        }
        return sb.toString();
    }
    
    static {
        AIR = new ItemIdentity(Items.field_190931_a);
    }
}
