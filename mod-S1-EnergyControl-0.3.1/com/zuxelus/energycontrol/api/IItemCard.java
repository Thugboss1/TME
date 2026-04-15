// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.api;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IItemCard
{
    CardState update(final World p0, final ICardReader p1, final int p2, final BlockPos p3);
    
    List<PanelString> getStringData(final int p0, final ICardReader p1, final boolean p2, final boolean p3);
    
    @SideOnly(Side.CLIENT)
    List<PanelSetting> getSettingsList(final ItemStack p0);
    
    boolean isRemoteCard(final ItemStack p0);
}
