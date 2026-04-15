// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.integration.theoneprobe;

import net.minecraft.util.EnumFacing;
import com.meteor.extrabotany.common.block.tile.TileManaLiquefaction;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import mcjty.theoneprobe.api.IProbeInfoProvider;

public class TOPManaLiquefaction implements IProbeInfoProvider
{
    public void addProbeInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        if (world.func_175625_s(data.getPos()) instanceof TileManaLiquefaction) {
            final TileManaLiquefaction tile = (TileManaLiquefaction)world.func_175625_s(data.getPos());
            probeInfo.text("Mana:" + tile.getCurrentMana() + "/1000000");
            probeInfo.text("Fluided Mana:" + tile.energy + "/" + 16000);
            int redstoneSignal = 0;
            for (final EnumFacing dir : EnumFacing.field_82609_l) {
                final int redstoneSide = tile.func_145831_w().func_175651_c(data.getPos().func_177972_a(dir), dir);
                redstoneSignal = Math.max(redstoneSignal, redstoneSide);
            }
            if (redstoneSignal == 0) {
                probeInfo.text("Mode: Fluided Mana to Mana");
            }
            else {
                probeInfo.text("Mode: Mana to Fluided Mana");
            }
        }
    }
    
    public String getID() {
        return "extrabotany.manaliquefaction";
    }
}
