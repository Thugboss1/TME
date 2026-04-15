// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import com.feed_the_beast.ftbquests.quest.loot.RewardTable;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.EnumRarity;
import java.util.Iterator;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.Vec3d;
import com.feed_the_beast.ftbquests.gui.GuiRewardNotifications;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.loot.WeightedReward;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.FTBQuests;
import com.feed_the_beast.ftbquests.quest.loot.LootCrate;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.Item;

public class ItemLootCrate extends Item
{
    @Nullable
    public static LootCrate getCrate(@Nullable final World world, final ItemStack stack) {
        if (stack.func_77942_o() && stack.func_77973_b() instanceof ItemLootCrate) {
            final QuestFile file = FTBQuests.PROXY.getQuestFile(world);
            return (file == null) ? null : file.getLootCrate(stack.func_77978_p().func_74779_i("type"));
        }
        return null;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final LootCrate crate = getCrate(world, stack);
        if (crate == null) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        final int size = player.func_70093_af() ? stack.func_190916_E() : 1;
        if (!world.field_72995_K) {
            final int totalWeight = crate.table.getTotalWeight(true);
            if (totalWeight > 0) {
                for (int j = 0; j < size * crate.table.lootSize; ++j) {
                    final int number = player.field_70170_p.field_73012_v.nextInt(totalWeight) + 1;
                    int currentWeight = crate.table.emptyWeight;
                    if (currentWeight < number) {
                        for (final WeightedReward reward : crate.table.rewards) {
                            currentWeight += reward.weight;
                            if (currentWeight >= number) {
                                reward.reward.claim((EntityPlayerMP)player, true);
                                break;
                            }
                        }
                    }
                }
            }
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187635_cQ, SoundCategory.PLAYERS, 0.8f, 0.8f + world.field_73012_v.nextFloat() * 0.4f);
        }
        else {
            new GuiRewardNotifications().openGui();
            for (int i = 0; i < 5; ++i) {
                Vec3d vec3d = new Vec3d((world.field_73012_v.nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
                vec3d = vec3d.func_178789_a(-player.field_70125_A * 0.017453292f);
                vec3d = vec3d.func_178785_b(-player.field_70177_z * 0.017453292f);
                final double d0 = -world.field_73012_v.nextFloat() * 0.6 - 0.3;
                Vec3d vec3d2 = new Vec3d((world.field_73012_v.nextFloat() - 0.5) * 0.3, d0, 0.6);
                vec3d2 = vec3d2.func_178789_a(-player.field_70125_A * 0.017453292f);
                vec3d2 = vec3d2.func_178785_b(-player.field_70177_z * 0.017453292f);
                vec3d2 = vec3d2.func_72441_c(player.field_70165_t, player.field_70163_u + player.func_70047_e(), player.field_70161_v);
                world.func_175688_a(EnumParticleTypes.ITEM_CRACK, vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c, vec3d.field_72450_a, vec3d.field_72448_b + 0.05, vec3d.field_72449_c, new int[] { Item.func_150891_b((Item)this), 0 });
            }
        }
        stack.func_190918_g(size);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        final LootCrate crate = getCrate(null, stack);
        return crate != null && crate.glow;
    }
    
    public String func_77653_i(final ItemStack stack) {
        final LootCrate crate = getCrate(null, stack);
        return (crate != null && !crate.itemName.isEmpty()) ? crate.itemName : super.func_77653_i(stack);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            final QuestFile file = FTBQuests.PROXY.getQuestFile(null);
            if (file != null) {
                for (final RewardTable table : file.rewardTables) {
                    if (table.lootCrate != null) {
                        items.add((Object)table.lootCrate.createStack());
                    }
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.add(I18n.func_135052_a("item.ftbquests.lootcrate.tooltip_1", new Object[0]));
        tooltip.add(I18n.func_135052_a("item.ftbquests.lootcrate.tooltip_2", new Object[0]));
        if (world == null || !ClientQuestFile.exists()) {
            return;
        }
        final LootCrate crate = getCrate(world, stack);
        if (crate != null) {
            if (crate.itemName.isEmpty()) {
                tooltip.add("");
                tooltip.add(crate.table.getTitle());
            }
        }
        else if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("type")) {
            tooltip.add("");
            tooltip.add(stack.func_77978_p().func_74779_i("type"));
        }
    }
}
