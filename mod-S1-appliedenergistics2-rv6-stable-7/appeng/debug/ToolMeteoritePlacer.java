// 
// Decompiled by Procyon v0.6.0
// 

package appeng.debug;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import appeng.worldgen.meteorite.IMeteoriteWorld;
import appeng.worldgen.meteorite.StandardWorld;
import appeng.worldgen.MeteoritePlacer;
import appeng.util.Platform;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import appeng.items.AEBaseItem;

public class ToolMeteoritePlacer extends AEBaseItem
{
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (Platform.isClient()) {
            return EnumActionResult.PASS;
        }
        final MeteoritePlacer mp = new MeteoritePlacer();
        final boolean worked = mp.spawnMeteorite(new StandardWorld(world), pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        if (!worked) {
            player.func_145747_a((ITextComponent)new TextComponentString("Un-suitable Location."));
        }
        return EnumActionResult.SUCCESS;
    }
}
