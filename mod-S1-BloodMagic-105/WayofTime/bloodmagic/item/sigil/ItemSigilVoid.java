// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import WayofTime.bloodmagic.core.data.SoulNetwork;
import WayofTime.bloodmagic.core.data.Binding;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.math.BlockPos;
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

public class ItemSigilVoid extends ItemSigilFluidBase
{
    public ItemSigilVoid() {
        super("void", 50, null);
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
            final RayTraceResult rayTrace = this.func_77621_a(world, player, true);
            if (rayTrace == null || rayTrace.field_72313_a != RayTraceResult.Type.BLOCK) {
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
            }
            final BlockPos blockPos = rayTrace.func_178782_a();
            if (world.func_175660_a(player, blockPos) && player.func_175151_a(blockPos, rayTrace.field_178784_b, stack)) {
                final IFluidHandler destination = this.getFluidHandler(world, blockPos, null);
                if (destination != null && this.tryRemoveFluid(destination, 1000, false) && NetworkHelper.getSoulNetwork(this.getBinding(stack)).syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, this.getLpUsed())).isSuccess() && this.tryRemoveFluid(destination, 1000, true)) {
                    return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
                }
                final IFluidHandler destinationSide = this.getFluidHandler(world, blockPos, rayTrace.field_178784_b);
                if (destinationSide != null && this.tryRemoveFluid(destinationSide, 1000, false) && NetworkHelper.getSoulNetwork(this.getBinding(stack)).syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, this.getLpUsed())).isSuccess() && this.tryRemoveFluid(destinationSide, 1000, true)) {
                    return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
                }
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    @Override
    public FluidStack getFluid(final ItemStack sigil) {
        return null;
    }
    
    @Override
    public int getCapacity(final ItemStack sigil) {
        return 10000;
    }
    
    @Override
    public int fill(final ItemStack sigil, final FluidStack resource, final boolean doFill) {
        if (resource == null || resource.amount <= 0) {
            return 0;
        }
        final Binding binding = this.getBinding(sigil);
        if (binding == null) {
            return 0;
        }
        final int capacity = this.getCapacity(sigil);
        if (!doFill) {
            return Math.min(capacity, resource.amount);
        }
        final SoulNetwork network = NetworkHelper.getSoulNetwork(binding);
        if (network.getCurrentEssence() < this.getLpUsed()) {
            network.causeNausea();
            return 0;
        }
        network.syphon(SoulTicket.item(sigil, this.getLpUsed()));
        return Math.min(capacity, resource.amount);
    }
}
