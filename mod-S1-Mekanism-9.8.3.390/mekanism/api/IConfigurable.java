// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api;

import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;

public interface IConfigurable
{
    EnumActionResult onSneakRightClick(final EntityPlayer p0, final EnumFacing p1);
    
    EnumActionResult onRightClick(final EntityPlayer p0, final EnumFacing p1);
}
