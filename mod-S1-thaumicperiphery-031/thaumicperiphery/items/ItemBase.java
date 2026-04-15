// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.items;

import thaumicperiphery.ThaumicPeriphery;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;

public class ItemBase extends Item
{
    public ItemBase(final String name) {
        this.setRegistryName(new ResourceLocation("thaumicperiphery", name));
        this.func_77655_b(name);
        this.func_77637_a(ThaumicPeriphery.thaumicPeripheryTab);
    }
}
