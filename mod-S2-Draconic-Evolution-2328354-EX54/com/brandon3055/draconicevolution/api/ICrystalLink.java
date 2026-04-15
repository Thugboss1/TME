// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api;

import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import java.util.List;

public interface ICrystalLink
{
    @Nonnull
    List<BlockPos> getLinks();
    
    boolean binderUsed(final EntityPlayer p0, final BlockPos p1, final EnumFacing p2);
    
    boolean createLink(final ICrystalLink p0);
    
    void breakLink(final BlockPos p0);
    
    int balanceMode();
    
    int maxLinks();
    
    int maxLinkRange();
    
    int getEnergyStored();
    
    int getMaxEnergyStored();
    
    void modifyEnergyStored(final int p0);
    
    Vec3D getBeamLinkPos(final BlockPos p0);
    
    boolean renderBeamTermination();
}
