// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import biomesoplenty.common.util.entity.PlayerUtil;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.EntityLivingBase;
import biomesoplenty.common.block.BlockBOPGrassPath;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.util.EnumFacing;
import biomesoplenty.common.block.BlockBOPDirt;
import java.util.Collections;
import net.minecraft.item.ItemSpade;
import biomesoplenty.common.block.BlockBOPGrass;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;

public class GrassPathEventHandler
{
    @SubscribeEvent
    public void onBlockRightClick(final PlayerInteractEvent.RightClickBlock event) {
        if (event.getResult() != Event.Result.DEFAULT || event.isCanceled()) {
            return;
        }
        final ItemStack stack = event.getItemStack();
        final EntityPlayer player = event.getEntityPlayer();
        final World world = event.getWorld();
        final BlockPos pos = event.getPos();
        final EnumFacing facing = event.getFace();
        final IBlockState state = world.func_180495_p(pos);
        boolean result = false;
        if (state.func_177230_c() instanceof BlockBOPGrass && stack != null && (stack.func_77973_b() instanceof ItemSpade || stack.func_77973_b().getToolClasses(stack) == Collections.singleton("shovel"))) {
            final Block dirtBlock = BlockBOPGrass.getDirtBlockState(state).func_177230_c();
            if (dirtBlock instanceof BlockBOPDirt && facing != EnumFacing.DOWN && world.func_180495_p(pos.func_177984_a()).func_185904_a() == Material.field_151579_a) {
                result = true;
                final BlockBOPDirt.BOPDirtType dirtType = (BlockBOPDirt.BOPDirtType)BlockBOPGrass.getDirtBlockState(state).func_177229_b((IProperty)BlockBOPDirt.VARIANT);
                world.func_180501_a(pos, BlockBOPGrassPath.paging.getVariantState(dirtType), 11);
            }
        }
        if (result) {
            if (!event.getEntityPlayer().field_71075_bZ.field_75098_d) {
                stack.func_77972_a(1, (EntityLivingBase)player);
            }
            world.func_184133_a(player, pos, SoundEvents.field_187771_eN, SoundCategory.BLOCKS, 1.0f, 1.0f);
            player.func_184609_a(PlayerUtil.getHandForItemAndMeta(player, stack.func_77973_b(), stack.func_77960_j()));
        }
    }
}
