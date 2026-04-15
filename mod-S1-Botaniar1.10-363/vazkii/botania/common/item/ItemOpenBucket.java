// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ItemOpenBucket extends ItemMod
{
    public ItemOpenBucket() {
        super("openBucket");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final RayTraceResult rtr = this.func_77621_a(world, player, true);
        final ItemStack stack = player.func_184586_b(hand);
        if (rtr == null) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
        }
        if (rtr.field_72313_a == RayTraceResult.Type.BLOCK) {
            final BlockPos pos = rtr.func_178782_a();
            if (!world.func_175660_a(player, pos)) {
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
            }
            if (!player.func_175151_a(pos, rtr.field_178784_b, stack)) {
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
            }
            final IBlockState state = world.func_180495_p(pos);
            final Fluid fluid = FluidRegistry.lookupFluidForBlock(state.func_177230_c());
            final boolean isFull = (state.func_177230_c() instanceof BlockLiquid && (int)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0) || (state.func_177230_c() instanceof IFluidBlock && Math.abs(((IFluidBlock)state.func_177230_c()).getFilledPercentage(world, pos)) >= 1.0f);
            if (fluid != null && isFull) {
                player.func_184185_a(fluid.getFillSound(world, pos), 1.0f, 1.0f);
                world.func_175698_g(pos);
                for (int x = 0; x < 5; ++x) {
                    world.func_175688_a(EnumParticleTypes.EXPLOSION_NORMAL, pos.func_177958_n() + Math.random(), pos.func_177956_o() + Math.random(), pos.func_177952_p() + Math.random(), 0.0, 0.0, 0.0, new int[0]);
                }
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
}
