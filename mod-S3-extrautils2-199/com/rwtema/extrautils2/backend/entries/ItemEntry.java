// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.rwtema.extrautils2.backend.IXUItem;
import com.rwtema.extrautils2.backend.XUItem;
import java.util.Locale;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;
import net.minecraft.item.Item;

public abstract class ItemEntry<T extends Item> extends Entry<T> implements IItemStackMaker
{
    public static HashMap<ResourceLocation, Item> itemMap;
    
    public ItemEntry(final String name) {
        super(name);
    }
    
    @Override
    public void preInitRegister() {
        if ("item.null".equals(this.value.func_77658_a())) {
            this.value.func_77655_b("extrautils2:" + this.name.toLowerCase(Locale.ENGLISH));
        }
        if (this.value instanceof XUItem) {
            ((XUItem)this.value).entry = this;
        }
        else if (this.value instanceof IXUItem) {
            XUItem.items.add((IXUItem)this.value);
        }
        this.value.setRegistryName("extrautils2:" + this.name.toLowerCase(Locale.ENGLISH));
        CompatHelper112.register((IForgeRegistryEntry)this.value);
        ItemEntry.itemMap.put(this.value.getRegistryName(), this.value);
    }
    
    @Override
    public ItemStack newStack(final int amount, final int meta) {
        if (this.value == null) {
            return StackHelper.empty();
        }
        return new ItemStack((Item)this.value, amount, meta);
    }
    
    public ItemStack newStackLowestDamage() {
        return this.newStack(1, this.value.func_77612_l());
    }
    
    public ItemStack newWildcardStack() {
        return this.newStack(1, 32767);
    }
    
    static {
        ItemEntry.itemMap = new HashMap<ResourceLocation, Item>();
    }
}
