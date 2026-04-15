// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.item;

import net.minecraft.stats.StatList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import biomesoplenty.api.item.BOPItems;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.Item;

public class ItemJarEmpty extends Item
{
    public ItemJarEmpty() {
        this.func_77656_e(0);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final RayTraceResult hit = this.func_77621_a(world, player, true);
        if (hit == null) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        if (hit.field_72313_a == RayTraceResult.Type.BLOCK) {
            final BlockPos pos = hit.func_178782_a();
            if (!world.func_175660_a(player, pos) || !player.func_175151_a(pos.func_177972_a(hit.field_178784_b), hit.field_178784_b, stack)) {
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
            }
            final IBlockState state = world.func_180495_p(pos);
            ItemJarFilled.JarContents jarContents = null;
            if (state.func_177230_c() == BOPBlocks.honey) {
                jarContents = ItemJarFilled.JarContents.HONEY;
            }
            if (state.func_177230_c() == BOPBlocks.blue_fire) {
                jarContents = ItemJarFilled.JarContents.BLUE_FIRE;
            }
            if (jarContents != null) {
                world.func_175698_g(pos);
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)this.fillJar(stack, player, new ItemStack(BOPItems.jar_filled, 1, jarContents.ordinal())));
            }
        }
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    private ItemStack fillJar(final ItemStack stack, final EntityPlayer player, final ItemStack jarStack) {
        stack.func_190920_e(stack.func_190916_E() - 1);
        player.func_71029_a(StatList.func_188057_b((Item)this));
        if (stack.func_190916_E() <= 0) {
            return jarStack;
        }
        if (!player.field_71071_by.func_70441_a(jarStack)) {
            player.func_71019_a(jarStack, false);
        }
        return stack;
    }
}
