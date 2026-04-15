// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.theoneprobe;

import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import slimeknights.tconstruct.smeltery.tileentity.TileCasting;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import slimeknights.tconstruct.library.Util;
import mcjty.theoneprobe.api.IProbeInfoProvider;

public class CastingInfoProvider implements IProbeInfoProvider
{
    public String getID() {
        return Util.getResource("casting").toString();
    }
    
    public void addProbeInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        final TileEntity te = world.func_175625_s(data.getPos());
        if (te instanceof TileCasting) {
            final TileCasting casting = (TileCasting)te;
            final ItemStack output = casting.getCurrentResult();
            if (output != null) {
                probeInfo.horizontal().text(Util.translateFormatted("gui.waila.casting.recipe", output.func_82833_r()));
            }
        }
    }
}
