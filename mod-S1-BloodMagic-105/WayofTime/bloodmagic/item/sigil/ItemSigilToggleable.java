// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.core.data.Binding;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import WayofTime.bloodmagic.iface.ISigil;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.iface.IActivatable;

public class ItemSigilToggleable extends ItemSigil implements IActivatable
{
    public ItemSigilToggleable(final int lpUsed) {
        super(lpUsed);
    }
    
    @Override
    public boolean getActivated(final ItemStack stack) {
        return !stack.func_190926_b() && NBTHelper.checkNBT(stack).func_77978_p().func_74767_n("activated");
    }
    
    @Override
    public ItemStack setActivatedState(final ItemStack stack, final boolean activated) {
        if (!stack.func_190926_b()) {
            NBTHelper.checkNBT(stack).func_77978_p().func_74757_a("activated", activated);
            return stack;
        }
        return stack;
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
            if (player.func_70093_af()) {
                this.setActivatedState(stack, !this.getActivated(stack));
            }
            if (this.getActivated(stack)) {
                return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77973_b() instanceof ISigil.Holding) {
            stack = ((ISigil.Holding)stack.func_77973_b()).getHeldItem(stack, player);
        }
        final Binding binding = this.getBinding(stack);
        if (binding == null || player.func_70093_af()) {
            return EnumActionResult.PASS;
        }
        return this.onSigilUse(player.func_184586_b(hand), player, world, pos, side, hitX, hitY, hitZ) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
    }
    
    public boolean onSigilUse(final ItemStack itemStack, final EntityPlayer player, final World world, final BlockPos blockPos, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return false;
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        if (!worldIn.field_72995_K && entityIn instanceof EntityPlayerMP && this.getActivated(stack)) {
            if (entityIn.field_70173_aa % 100 == 0 && !NetworkHelper.getSoulNetwork(this.getBinding(stack)).syphonAndDamage((EntityPlayer)entityIn, SoulTicket.item(stack, worldIn, entityIn, this.getLpUsed())).isSuccess()) {
                this.setActivatedState(stack, false);
            }
            this.onSigilUpdate(stack, worldIn, (EntityPlayer)entityIn, itemSlot, isSelected);
        }
    }
    
    public void onSigilUpdate(final ItemStack stack, final World world, final EntityPlayer player, final int itemSlot, final boolean isSelected) {
    }
}
