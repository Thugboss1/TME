// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe.tile;

import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import appeng.tile.AEBaseTile;

public interface ITileProbInfoProvider
{
    void addProbeInfo(final AEBaseTile p0, final ProbeMode p1, final IProbeInfo p2, final EntityPlayer p3, final World p4, final IBlockState p5, final IProbeHitData p6);
}
