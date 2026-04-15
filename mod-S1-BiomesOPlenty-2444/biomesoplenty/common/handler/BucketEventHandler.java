// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.UniversalBucket;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraftforge.fml.common.eventhandler.Event;
import biomesoplenty.common.fluids.HotSpringWaterFluid;
import biomesoplenty.common.fluids.blocks.BlockHotSpringWaterFluid;
import biomesoplenty.common.fluids.PoisonFluid;
import biomesoplenty.common.fluids.blocks.BlockPoisonFluid;
import biomesoplenty.common.fluids.BloodFluid;
import biomesoplenty.common.fluids.blocks.BlockBloodFluid;
import biomesoplenty.common.fluids.HoneyFluid;
import biomesoplenty.common.fluids.blocks.BlockHoneyFluid;
import biomesoplenty.common.fluids.QuicksandFluid;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.fluids.blocks.BlockQuicksandFluid;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.init.Items;
import net.minecraftforge.event.entity.player.FillBucketEvent;

public class BucketEventHandler
{
    @SubscribeEvent
    public void onRightClickHoldingBucket(final FillBucketEvent event) {
        if (event.getEmptyBucket().func_77973_b() != Items.field_151133_ar) {
            return;
        }
        if (event.getTarget() == null || event.getTarget().field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        final BlockPos blockpos = event.getTarget().func_178782_a();
        if (!event.getWorld().func_175660_a(event.getEntityPlayer(), blockpos)) {
            return;
        }
        if (!event.getEntityPlayer().func_175151_a(blockpos.func_177972_a(event.getTarget().field_178784_b), event.getTarget().field_178784_b, event.getEmptyBucket())) {
            return;
        }
        final IBlockState iblockstate = event.getWorld().func_180495_p(blockpos);
        Fluid filled_fluid = null;
        if (iblockstate.func_177230_c() == BOPBlocks.sand && (int)iblockstate.func_177229_b((IProperty)BlockQuicksandFluid.LEVEL) == 0) {
            filled_fluid = QuicksandFluid.instance;
        }
        else if (iblockstate.func_177230_c() == BOPBlocks.honey && (int)iblockstate.func_177229_b((IProperty)BlockHoneyFluid.LEVEL) == 0) {
            filled_fluid = HoneyFluid.instance;
        }
        else if (iblockstate.func_177230_c() == BOPBlocks.blood && (int)iblockstate.func_177229_b((IProperty)BlockBloodFluid.LEVEL) == 0) {
            filled_fluid = BloodFluid.instance;
        }
        else if (iblockstate.func_177230_c() == BOPBlocks.poison && (int)iblockstate.func_177229_b((IProperty)BlockPoisonFluid.LEVEL) == 0) {
            filled_fluid = PoisonFluid.instance;
        }
        else {
            if (iblockstate.func_177230_c() != BOPBlocks.hot_spring_water || (int)iblockstate.func_177229_b((IProperty)BlockHotSpringWaterFluid.LEVEL) != 0) {
                return;
            }
            filled_fluid = HotSpringWaterFluid.instance;
        }
        event.setResult(Event.Result.ALLOW);
        event.setFilledBucket(UniversalBucket.getFilledBucket(ForgeModContainer.getInstance().universalBucket, filled_fluid));
        event.getWorld().func_175698_g(blockpos);
    }
}
