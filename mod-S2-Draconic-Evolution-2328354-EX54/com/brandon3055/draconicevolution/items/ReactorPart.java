// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.render.item.IItemRenderer;
import codechicken.lib.model.ModelRegistryHelper;
import com.brandon3055.draconicevolution.client.render.item.RenderItemReactorPart;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import com.brandon3055.brandonscore.items.ItemBCore;

public class ReactorPart extends ItemBCore implements IRenderOverride
{
    public ReactorPart() {
        this.func_77627_a(true);
        this.addName(0, "stabilizer_frame");
        this.addName(1, "inner_rotor");
        this.addName(2, "outer_rotor");
        this.addName(3, "rotor_assembly");
        this.addName(4, "focus_ring");
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 5; ++i) {
                subItems.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ModelRegistryHelper.registerItemRenderer((Item)this, (IItemRenderer)new RenderItemReactorPart());
    }
    
    public boolean registerNormal(final Feature feature) {
        return false;
    }
}
