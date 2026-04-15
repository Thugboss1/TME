// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.sigil;

import net.minecraft.inventory.IInventory;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.item.Item;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.ConfigHandler;

public class ItemSigilEnder extends ItemSigilBase
{
    public ItemSigilEnder() {
        super("ender", ConfigHandler.values.sigilEnderOpenCost);
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (this.getDelay(stack) > 0) {
            this.reduceDelay(stack);
        }
        final BlockPos cachedPos = BloodArsenalUtils.getPosFromStack(stack);
        if (cachedPos != BlockPos.field_177992_a && this.getDelay(stack) == 0 && entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            world.func_175688_a(EnumParticleTypes.PORTAL, player.field_70165_t + (world.field_73012_v.nextDouble() - 0.5) * player.field_70130_N, player.field_70163_u + world.field_73012_v.nextDouble() * player.field_70131_O - 0.25, player.field_70161_v + (world.field_73012_v.nextDouble() - 0.5) * player.field_70130_N, (ItemSigilEnder.field_77697_d.nextDouble() - 0.5) * 2.0, -ItemSigilEnder.field_77697_d.nextDouble(), (ItemSigilEnder.field_77697_d.nextDouble() - 0.5) * 2.0, new int[0]);
            world.func_184148_a(player, player.field_70169_q, player.field_70167_r, player.field_70166_s, SoundEvents.field_187534_aX, SoundCategory.HOSTILE, 1.0f, 1.0f);
            player.func_184185_a(SoundEvents.field_187534_aX, 1.0f, 1.0f);
            player.field_70143_R = 0.0f;
            player.func_70634_a(cachedPos.func_177958_n() + 0.5, cachedPos.func_177956_o() + 0.5, cachedPos.func_177952_p() + 0.5);
            player.func_184811_cZ().func_185145_a((Item)this, ConfigHandler.values.sigilEnderTeleportationCooldown);
            this.reduceDelay(stack);
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = NBTHelper.checkNBT(player.func_184586_b(hand));
        if (PlayerHelper.isFakePlayer(player)) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
        }
        final RayTraceResult mop = BloodArsenalUtils.rayTrace(world, player, false);
        if (this.getDelay(stack) > 0) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        if (player.func_70093_af() && mop != null && mop.field_72313_a == RayTraceResult.Type.BLOCK) {
            final BlockPos blockPos = mop.func_178782_a().func_177972_a(mop.field_178784_b);
            final double distance = player.func_180425_c().func_185332_f(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p());
            if (NetworkHelper.getSoulNetwork(player).syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, (int)(distance * ConfigHandler.values.sigilEnderTeleportMultiplier))).isSuccess() || player.field_71075_bZ.field_75098_d) {
                BloodArsenalUtils.writePosToStack(stack, blockPos);
                this.resetDelay(stack);
                player.func_184811_cZ().func_185145_a((Item)this, 1000);
            }
        }
        else if (!player.func_70093_af()) {
            player.func_71007_a((IInventory)player.func_71005_bN());
            if (!world.field_72995_K) {
                NetworkHelper.getSoulNetwork(player).syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, this.getLpUsed()));
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public int getDelay(final ItemStack stack) {
        return NBTHelper.checkNBT(stack).func_77978_p().func_74762_e("delay");
    }
    
    public void reduceDelay(final ItemStack stack) {
        NBTHelper.checkNBT(stack).func_77978_p().func_74768_a("delay", this.getDelay(stack) - 1);
    }
    
    public void resetDelay(final ItemStack stack) {
        NBTHelper.checkNBT(stack).func_77978_p().func_74768_a("delay", ConfigHandler.values.sigilEnderTeleportationDelay);
    }
}
