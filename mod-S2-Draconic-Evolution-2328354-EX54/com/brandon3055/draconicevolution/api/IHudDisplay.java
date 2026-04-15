// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public interface IHudDisplay
{
    @SideOnly(Side.CLIENT)
    void addDisplayData(@Nullable final ItemStack p0, final World p1, @Nullable final BlockPos p2, final List<String> p3);
}
