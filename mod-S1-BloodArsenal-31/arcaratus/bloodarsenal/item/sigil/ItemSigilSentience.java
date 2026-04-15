// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.sigil;

import java.util.Iterator;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.SharedMonsterAttributes;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import arcaratus.bloodarsenal.entity.projectile.EntitySummonedTool;
import net.minecraft.item.ItemTool;
import net.minecraft.item.ItemSword;
import net.minecraft.util.EnumActionResult;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import arcaratus.bloodarsenal.ConfigHandler;

public class ItemSigilSentience extends ItemSigilBase
{
    public ItemSigilSentience() {
        super("sentience", ConfigHandler.values.sigilSentienceBaseCost);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (PlayerHelper.isFakePlayer(player)) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (hand.equals((Object)EnumHand.OFF_HAND)) {
            final ItemStack heldStack = player.func_184614_ca().func_77946_l();
            if (!heldStack.func_190926_b() && (heldStack.func_77973_b() instanceof ItemSword || heldStack.func_77973_b() instanceof ItemTool)) {
                final EntitySummonedTool summonedTool = new EntitySummonedTool(world, player, heldStack);
                player.func_184811_cZ().func_185145_a((Item)this, 20);
                world.func_72838_d((Entity)summonedTool);
                if (!player.field_71075_bZ.field_75098_d) {
                    heldStack.func_77972_a(2, (EntityLivingBase)player);
                    if (heldStack.func_77952_i() <= 0) {
                        player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, ItemStack.field_190927_a);
                    }
                    player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, heldStack);
                }
                if (!world.field_72995_K) {
                    this.syphonCosts(stack, world, player, heldStack);
                }
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return oldStack.func_77973_b() != newStack.func_77973_b();
    }
    
    private void syphonCosts(final ItemStack stack, final World world, final EntityPlayer player, final ItemStack summonedTool) {
        float cost = 500.0f;
        if (summonedTool.func_77973_b() instanceof ItemTool) {
            final String toolType = BloodArsenalUtils.getToolType(summonedTool.func_77973_b());
            final float damage = (float)player.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            cost *= 1 + summonedTool.func_77973_b().getHarvestLevel(summonedTool, toolType, player, (IBlockState)null) / 3;
            cost *= 1.0f + damage / 3.0f / 3.0f;
        }
        else if (summonedTool.func_77973_b() instanceof ItemSword) {
            final float damage2 = (float)player.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            cost *= 1.0f + damage2 / 4.0f;
        }
        for (final Enchantment enchantment : EnchantmentHelper.func_82781_a(summonedTool).keySet()) {
            final int lvl = EnchantmentHelper.func_77506_a(enchantment, summonedTool);
            cost += 200 * lvl;
        }
        NetworkHelper.getSoulNetwork(player).syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, (int)cost));
    }
}
