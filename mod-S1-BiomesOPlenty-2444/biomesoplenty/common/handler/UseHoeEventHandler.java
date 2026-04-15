// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import biomesoplenty.common.util.entity.PlayerUtil;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockDirt;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.common.block.BlockBOPFarmland;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPDirt;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.player.UseHoeEvent;

public class UseHoeEventHandler
{
    @SubscribeEvent
    public void useHoe(final UseHoeEvent event) {
        if (event.getResult() != Event.Result.DEFAULT || event.isCanceled()) {
            return;
        }
        final World world = event.getWorld();
        final BlockPos pos = event.getPos();
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        boolean result = false;
        if (block instanceof BlockBOPDirt && world.func_175623_d(pos.func_177984_a())) {
            result = true;
            if (state.func_177229_b((IProperty)BlockBOPDirt.COARSE)) {
                world.func_175656_a(pos, state.func_177226_a((IProperty)BlockBOPDirt.COARSE, (Comparable)false));
            }
            else {
                world.func_175656_a(pos, BlockBOPFarmland.paging.getVariantState((BlockBOPDirt.BOPDirtType)state.func_177229_b((IProperty)BlockBOPDirt.VARIANT)));
            }
        }
        else if (block instanceof BlockBOPGrass && world.func_175623_d(pos.func_177984_a())) {
            result = true;
            final IBlockState dirtState = BlockBOPGrass.getDirtBlockState(state);
            if (dirtState.func_177230_c() instanceof BlockBOPDirt) {
                final BlockBOPDirt.BOPDirtType dirtType = (BlockBOPDirt.BOPDirtType)dirtState.func_177229_b((IProperty)BlockBOPDirt.VARIANT);
                world.func_175656_a(pos, BlockBOPFarmland.paging.getVariantState(dirtType));
            }
            else if (dirtState.func_177230_c() instanceof BlockDirt) {
                world.func_175656_a(pos, Blocks.field_150458_ak.func_176223_P());
            }
            else {
                world.func_175656_a(pos, dirtState);
            }
        }
        if (result) {
            event.setResult(Event.Result.ALLOW);
            world.func_184133_a(event.getEntityPlayer(), pos, SoundEvents.field_187693_cj, SoundCategory.BLOCKS, 1.0f, 1.0f);
            event.getEntityPlayer().func_184609_a(PlayerUtil.getHandForItemAndMeta(event.getEntityPlayer(), event.getCurrent().func_77973_b(), event.getCurrent().func_77960_j()));
            event.getCurrent().func_77972_a(1, (EntityLivingBase)event.getEntityPlayer());
        }
    }
}
