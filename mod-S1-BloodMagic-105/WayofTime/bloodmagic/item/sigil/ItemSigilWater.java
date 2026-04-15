// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockCauldron;
import net.minecraft.init.Blocks;
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import WayofTime.bloodmagic.iface.ISigil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;

public class ItemSigilWater extends ItemSigilFluidBase
{
    public ItemSigilWater() {
        super("water", 100, new FluidStack(FluidRegistry.WATER, 1000));
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77973_b() instanceof ISigil.Holding) {
            stack = ((ISigil.Holding)stack.func_77973_b()).getHeldItem(stack, player);
        }
        if (PlayerHelper.isFakePlayer(player)) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (!world.field_72995_K && !this.isUnusable(stack)) {
            final RayTraceResult rayTrace = this.func_77621_a(world, player, false);
            if (rayTrace == null || rayTrace.field_72313_a != RayTraceResult.Type.BLOCK) {
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
            }
            final BlockPos blockPos = rayTrace.func_178782_a();
            if (world.func_175660_a(player, blockPos) && player.func_175151_a(blockPos, rayTrace.field_178784_b, stack)) {
                final IFluidHandler destination = this.getFluidHandler(world, blockPos, null);
                if (destination != null && this.tryInsertSigilFluid(destination, false) && NetworkHelper.getSoulNetwork(this.getBinding(stack)).syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, this.getLpUsed())).isSuccess()) {
                    final boolean result = this.tryInsertSigilFluid(destination, true);
                    if (result) {
                        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
                    }
                }
                final IFluidHandler destinationSide = this.getFluidHandler(world, blockPos, rayTrace.field_178784_b);
                if (destinationSide != null && this.tryInsertSigilFluid(destinationSide, false) && NetworkHelper.getSoulNetwork(this.getBinding(stack)).syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, this.getLpUsed())).isSuccess()) {
                    final boolean result2 = this.tryInsertSigilFluid(destinationSide, true);
                    if (result2) {
                        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
                    }
                }
                if (world.func_180495_p(blockPos).func_177230_c() == Blocks.field_150383_bp && NetworkHelper.getSoulNetwork(this.getBinding(stack)).syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, this.getLpUsed())).isSuccess()) {
                    world.func_175656_a(blockPos, Blocks.field_150383_bp.func_176223_P().func_177226_a((IProperty)BlockCauldron.field_176591_a, (Comparable)3));
                    return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
                }
                if (destination == null && destinationSide == null) {
                    final BlockPos targetPos = blockPos.func_177972_a(rayTrace.field_178784_b);
                    if (this.tryPlaceSigilFluid(player, world, targetPos) && NetworkHelper.getSoulNetwork(this.getBinding(stack)).syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, this.getLpUsed())).isSuccess()) {
                        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
                    }
                }
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
}
