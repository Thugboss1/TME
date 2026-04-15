// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.block;

import ic2.core.block.EntityDynamite;
import net.minecraft.entity.Entity;
import ic2.core.block.EntityStickyDynamite;
import ic2.core.IC2;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import ic2.core.util.StackUtil;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import ic2.core.ref.BlockName;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import ic2.core.block.BehaviorDynamiteDispense;
import net.minecraft.block.BlockDispenser;
import ic2.core.ref.ItemName;
import ic2.api.item.IBoxable;
import ic2.core.item.ItemIC2;

public class ItemDynamite extends ItemIC2 implements IBoxable
{
    public boolean sticky;
    
    public ItemDynamite(final ItemName name) {
        super(name);
        this.sticky = (name == ItemName.dynamite_sticky);
        this.func_77625_d(16);
        BlockDispenser.field_149943_a.func_82595_a((Object)this, (Object)new BehaviorDynamiteDispense(this.sticky));
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, BlockPos pos, final EnumHand hand, final EnumFacing side, final float a, final float b, final float c) {
        if (this.sticky) {
            return EnumActionResult.PASS;
        }
        pos = pos.func_177972_a(side);
        final IBlockState state = world.func_180495_p(pos);
        final Block dynamite = BlockName.dynamite.getInstance();
        if (state.func_177230_c().isAir(state, (IBlockAccess)world, pos) && dynamite.func_176198_a(world, pos, side) && dynamite.func_176196_c(world, pos)) {
            world.func_180501_a(pos, dynamite.getStateForPlacement(world, pos, side, a, b, c, 0, (EntityLivingBase)player, hand), 3);
            StackUtil.consumeOrError(player, hand, 1);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        ItemStack stack = StackUtil.get(player, hand);
        if (!player.field_71075_bZ.field_75098_d) {
            stack = StackUtil.decSize(stack);
        }
        world.func_184133_a(player, player.func_180425_c(), SoundEvents.field_187737_v, SoundCategory.PLAYERS, 0.5f, 0.4f / (ItemDynamite.field_77697_d.nextFloat() * 0.4f + 0.8f));
        if (IC2.platform.isSimulating()) {
            if (this.sticky) {
                world.func_72838_d((Entity)new EntityStickyDynamite(world, (EntityLivingBase)player));
            }
            else {
                world.func_72838_d((Entity)new EntityDynamite(world, (EntityLivingBase)player));
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    @Override
    public boolean canBeStoredInToolbox(final ItemStack itemstack) {
        return true;
    }
}
