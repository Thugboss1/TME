// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite;

import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import com.chocohead.gravisuite.renders.PrettyUtil;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IItemColor;

@SideOnly(Side.CLIENT)
class GraviChestplateColourHandler implements IItemColor
{
    static void register() {
        PrettyUtil.mc.getItemColors().func_186730_a((IItemColor)new GraviChestplateColourHandler(), new Item[] { GS_Items.GRAVI_CHESTPLATE.getInstance() });
    }
    
    public int func_186726_a(final ItemStack stack, final int tintIndex) {
        return (tintIndex > 0) ? -1 : ((ItemArmor)stack.func_77973_b()).func_82814_b(stack);
    }
}
