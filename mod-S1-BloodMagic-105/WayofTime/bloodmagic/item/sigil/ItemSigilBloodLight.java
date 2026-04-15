// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import WayofTime.bloodmagic.util.helper.NBTHelper;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.entity.projectile.EntityBloodLight;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import WayofTime.bloodmagic.iface.ISigil;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemSigilBloodLight extends ItemSigilBase
{
    public ItemSigilBloodLight() {
        super("blood_light", 10);
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        if (this.getCooldownRemainder(stack) > 0) {
            this.reduceCooldown(stack);
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77973_b() instanceof ISigil.Holding) {
            stack = ((ISigil.Holding)stack.func_77973_b()).getHeldItem(stack, player);
        }
        if (PlayerHelper.isFakePlayer(player)) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
        }
        final RayTraceResult mop = this.func_77621_a(world, player, false);
        if (this.getCooldownRemainder(stack) > 0) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        if (mop != null && mop.field_72313_a == RayTraceResult.Type.BLOCK) {
            final BlockPos blockPos = mop.func_178782_a().func_177972_a(mop.field_178784_b);
            if (world.func_175623_d(blockPos)) {
                world.func_175656_a(blockPos, RegistrarBloodMagicBlocks.BLOOD_LIGHT.func_176223_P());
                if (!world.field_72995_K) {
                    final SoulNetwork network = NetworkHelper.getSoulNetwork(this.getBinding(stack));
                    network.syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, this.getLpUsed()));
                }
                this.resetCooldown(stack);
                player.func_184609_a(hand);
                return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
            }
        }
        else {
            if (!world.field_72995_K) {
                final SoulNetwork network2 = NetworkHelper.getSoulNetwork(this.getBinding(stack));
                world.func_72838_d((Entity)new EntityBloodLight(world, (EntityLivingBase)player));
                network2.syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, this.getLpUsed()));
            }
            this.resetCooldown(stack);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return oldStack.func_77973_b() != newStack.func_77973_b();
    }
    
    public int getCooldownRemainder(final ItemStack stack) {
        return NBTHelper.checkNBT(stack).func_77978_p().func_74762_e("ticksRemaining");
    }
    
    public void reduceCooldown(final ItemStack stack) {
        NBTHelper.checkNBT(stack).func_77978_p().func_74768_a("ticksRemaining", this.getCooldownRemainder(stack) - 1);
    }
    
    public void resetCooldown(final ItemStack stack) {
        NBTHelper.checkNBT(stack).func_77978_p().func_74768_a("ticksRemaining", 10);
    }
}
