// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe.config;

import appeng.tile.AEBaseTile;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import mcjty.theoneprobe.api.IProbeHitEntityData;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeConfig;
import mcjty.theoneprobe.api.IProbeConfigProvider;

public class AEConfigProvider implements IProbeConfigProvider
{
    public void getProbeConfig(final IProbeConfig config, final EntityPlayer player, final World world, final Entity entity, final IProbeHitEntityData data) {
    }
    
    public void getProbeConfig(final IProbeConfig config, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        if (world.func_175625_s(data.getPos()) instanceof AEBaseTile) {
            config.setRFMode(0);
        }
    }
}
