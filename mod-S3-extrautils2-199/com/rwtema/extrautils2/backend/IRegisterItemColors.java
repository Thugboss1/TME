// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.client.renderer.color.ItemColors;

public interface IRegisterItemColors
{
    @SideOnly(Side.CLIENT)
    default void addItemColors(final ItemColors itemColors, final BlockColors blockColors) {
    }
}
