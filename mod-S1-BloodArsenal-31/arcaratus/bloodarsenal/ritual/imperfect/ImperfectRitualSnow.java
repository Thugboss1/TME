// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.ritual.imperfect;

import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.world.World;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.imperfect.IImperfectRitualStone;
import arcaratus.bloodarsenal.ConfigHandler;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.imperfect.ImperfectRitual;

@RitualRegister.Imperfect("snow")
public class ImperfectRitualSnow extends ImperfectRitual
{
    public ImperfectRitualSnow() {
        super("snow", s -> s.func_177230_c() == Blocks.field_150433_aE, ConfigHandler.rituals.imperfect.imperfectSnowActivationCost, true, "ritual.bloodarsenal.imperfect.snow");
    }
    
    public boolean onActivate(final IImperfectRitualStone imperfectRitualStone, final EntityPlayer player) {
        final World world = imperfectRitualStone.getRitualWorld();
        if (world.field_72995_K) {
            return false;
        }
        final BlockPos ritualPos = imperfectRitualStone.getRitualPos();
        for (final BlockPos blockPos : BloodArsenalUtils.getBlocksInRegion(world, ritualPos, new AxisAlignedBB(-1.0, -1.0, -1.0, 2.0, 1.0, 2.0), (Block)Blocks.field_150355_j)) {
            if (world.func_180495_p(blockPos).func_177230_c() != RegistrarBloodMagicBlocks.RITUAL_CONTROLLER) {
                world.func_175656_a(blockPos, Blocks.field_150433_aE.func_176223_P());
            }
        }
        return true;
    }
}
