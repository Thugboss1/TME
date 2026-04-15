// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.material;

import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nonnull;
import net.minecraft.block.SoundType;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.recipe.IFlowerComponent;
import vazkii.botania.common.item.Item16Colors;

public class ItemPetal extends Item16Colors implements IFlowerComponent
{
    public ItemPetal() {
        super("petal");
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final IBlockState iblockstate = world.func_180495_p(pos);
        final Block block = iblockstate.func_177230_c();
        if (!block.func_176200_f((IBlockAccess)world, pos)) {
            pos = pos.func_177972_a(facing);
        }
        final ItemStack stack = player.func_184586_b(hand);
        if (!stack.func_190926_b() && player.func_175151_a(pos, facing, stack) && world.func_190527_a(ModBlocks.buriedPetals, pos, false, facing, (Entity)null)) {
            final int i = this.func_77647_b(stack.func_77960_j());
            final IBlockState iblockstate2 = ModBlocks.buriedPetals.func_180642_a(world, pos, facing, hitX, hitY, hitZ, i, (EntityLivingBase)player);
            if (this.placeBlockAt(stack, player, world, pos, facing, hitX, hitY, hitZ, iblockstate2)) {
                final SoundType soundtype = ModBlocks.buriedPetals.func_185467_w();
                world.func_184133_a(player, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
                stack.func_190918_g(1);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    private boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        if (!world.func_180501_a(pos, newState, 3)) {
            return false;
        }
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() == ModBlocks.buriedPetals) {
            ModBlocks.buriedPetals.func_180633_a(world, pos, state, (EntityLivingBase)player, stack);
        }
        return true;
    }
    
    public int func_77647_b(final int stackMeta) {
        return MathHelper.func_76125_a(stackMeta, 0, 15);
    }
    
    @Override
    public int getParticleColor(final ItemStack stack) {
        return EnumDyeColor.func_176764_b(stack.func_77952_i()).field_193351_w;
    }
}
