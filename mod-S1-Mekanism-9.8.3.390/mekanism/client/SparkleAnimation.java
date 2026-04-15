// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client;

import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraft.util.EnumParticleTypes;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import mekanism.common.MekanismSounds;
import mekanism.common.config.MekanismConfig;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class SparkleAnimation
{
    private TileEntity tile;
    private BlockPos corner1;
    private BlockPos corner2;
    private INodeChecker nodeChecker;
    
    public SparkleAnimation(final TileEntity tileEntity, final BlockPos corner1, final BlockPos corner2, final INodeChecker checker) {
        this.tile = tileEntity;
        this.corner1 = corner1;
        this.corner2 = corner2;
        this.nodeChecker = checker;
    }
    
    public SparkleAnimation(final TileEntity tileEntity, final BlockPos renderLoc, final int length, final int width, final int height, final INodeChecker checker) {
        this.tile = tileEntity;
        this.corner1 = new BlockPos(renderLoc.func_177958_n(), renderLoc.func_177956_o() - 1, renderLoc.func_177952_p());
        this.corner2 = new BlockPos(renderLoc.func_177958_n() + length, renderLoc.func_177956_o() + height - 2, renderLoc.func_177952_p() + width - 1);
        this.nodeChecker = checker;
    }
    
    public void run() {
        if (MekanismConfig.current().general.dynamicTankEasterEgg.val()) {
            this.tile.func_145831_w().func_184148_a((EntityPlayer)null, (double)this.tile.func_174877_v().func_177958_n(), (double)this.tile.func_174877_v().func_177956_o(), (double)this.tile.func_174877_v().func_177952_p(), MekanismSounds.CJ_EASTER_EGG, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
        final Iterator<BlockPos.MutableBlockPos> itr = BlockPos.func_177975_b(this.corner1, this.corner2).iterator();
        final World world = this.tile.func_145831_w();
        final ThreadLocalRandom random = ThreadLocalRandom.current();
        while (itr.hasNext()) {
            final BlockPos pos = (BlockPos)itr.next();
            if (world.func_175623_d(pos)) {
                continue;
            }
            final TileEntity t = world.func_175625_s(pos);
            if (t == null) {
                continue;
            }
            if (!this.nodeChecker.isNode(t)) {
                continue;
            }
            for (int i = 0; i < 2; ++i) {
                world.func_175688_a(EnumParticleTypes.REDSTONE, pos.func_177958_n() + random.nextDouble(), pos.func_177956_o() + random.nextDouble(), pos.func_177952_p() - 0.01, 0.0, 0.0, 0.0, new int[0]);
                world.func_175688_a(EnumParticleTypes.REDSTONE, pos.func_177958_n() + random.nextDouble(), pos.func_177956_o() + random.nextDouble(), pos.func_177952_p() + 1.01, 0.0, 0.0, 0.0, new int[0]);
                world.func_175688_a(EnumParticleTypes.REDSTONE, pos.func_177958_n() - 0.01, pos.func_177956_o() + random.nextDouble(), pos.func_177952_p() + random.nextDouble(), 0.0, 0.0, 0.0, new int[0]);
                world.func_175688_a(EnumParticleTypes.REDSTONE, pos.func_177958_n() + 1.01, pos.func_177956_o() + random.nextDouble(), pos.func_177952_p() + random.nextDouble(), 0.0, 0.0, 0.0, new int[0]);
            }
        }
    }
    
    public interface INodeChecker
    {
        boolean isNode(final TileEntity p0);
    }
}
