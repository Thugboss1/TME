// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.integration.theoneprobe;

import com.meteor.extrabotany.common.core.config.ConfigHandler;
import com.meteor.extrabotany.common.block.tile.TileManaGenerator;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import mcjty.theoneprobe.api.IProbeInfoProvider;

public class TOPManaGenerator implements IProbeInfoProvider
{
    public void addProbeInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        if (world.func_175625_s(data.getPos()) instanceof TileManaGenerator) {
            final TileManaGenerator tile = (TileManaGenerator)world.func_175625_s(data.getPos());
            probeInfo.text("Mana:" + tile.getCurrentMana() + "/1000000");
            probeInfo.text("FE:" + tile.energy + "/" + ConfigHandler.MG_MAXENERGY);
        }
    }
    
    public String getID() {
        return "extrabotany.managenerator";
    }
}
