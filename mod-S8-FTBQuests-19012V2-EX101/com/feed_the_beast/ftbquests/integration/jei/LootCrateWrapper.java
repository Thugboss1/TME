// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.jei;

import com.feed_the_beast.ftbquests.quest.loot.RewardTable;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.client.resources.I18n;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Iterator;
import java.util.Collections;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.init.Items;
import com.feed_the_beast.ftblib.lib.icon.ItemIcon;
import java.util.Comparator;
import java.util.Collection;
import java.util.ArrayList;
import com.feed_the_beast.ftbquests.quest.loot.WeightedReward;
import java.util.List;
import com.feed_the_beast.ftbquests.quest.loot.LootCrate;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.ITooltipCallback;
import mezz.jei.api.recipe.IRecipeWrapper;

public class LootCrateWrapper implements IRecipeWrapper, ITooltipCallback<ItemStack>
{
    public final LootCrate crate;
    public final String name;
    public final ItemStack itemStack;
    public final List<ItemStack> items;
    public final List<WeightedReward> rewards;
    public final List<List<ItemStack>> itemLists;
    
    public LootCrateWrapper(final LootCrate c) {
        this.crate = c;
        this.name = this.crate.table.getTitle();
        this.itemStack = this.crate.createStack();
        this.items = new ArrayList<ItemStack>(c.table.rewards.size());
        (this.rewards = new ArrayList<WeightedReward>(c.table.rewards)).sort(null);
        for (final WeightedReward reward : this.rewards) {
            final Object object = reward.reward.getIngredient();
            ItemStack stack = (ItemStack)((object instanceof ItemStack) ? object : ItemStack.field_190927_a);
            if (!stack.func_190926_b()) {
                this.items.add(stack.func_77946_l());
            }
            else if (reward.reward.getIcon() instanceof ItemIcon) {
                stack = ((ItemIcon)reward.reward.getIcon()).getStack().func_77946_l();
                stack.func_151001_c(reward.reward.getTitle());
                this.items.add(stack);
            }
            else {
                stack = new ItemStack(Items.field_151159_an);
                stack.func_151001_c(reward.reward.getTitle());
                stack.func_77983_a("icon", (NBTBase)new NBTTagString(reward.reward.getIcon().toString()));
                this.items.add(stack);
            }
        }
        if (this.items.size() <= 50) {
            this.itemLists = new ArrayList<List<ItemStack>>(this.items.size());
            for (final ItemStack stack2 : this.items) {
                this.itemLists.add(Collections.singletonList(stack2));
            }
        }
        else {
            this.itemLists = new ArrayList<List<ItemStack>>(50);
            for (int i = 0; i < 50; ++i) {
                this.itemLists.add(new ArrayList<ItemStack>());
            }
            for (int i = 0; i < this.items.size(); ++i) {
                this.itemLists.get(i % 50).add(this.items.get(i));
            }
        }
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput(VanillaTypes.ITEM, (Object)this.itemStack);
        ingredients.setOutputLists(VanillaTypes.ITEM, (List)this.itemLists);
    }
    
    private String chance(final String type, final int w, final int t) {
        String s = I18n.func_135052_a("ftbquests.loot.entitytype." + type, new Object[0]) + ": " + WeightedReward.chanceString(w, t);
        if (w > 0) {
            s = s + " (1 in " + StringUtils.formatDouble00(1.0 / (w / (double)t)) + ")";
        }
        return s;
    }
    
    public void drawInfo(final Minecraft mc, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        GuiHelper.drawItem(this.itemStack, 0.0, 0.0, 2.0, 2.0, true);
        mc.field_71466_p.func_78276_b(TextFormatting.UNDERLINE + this.crate.table.getUnformattedTitle(), 36, 0, -14540254);
        int total = ClientQuestFile.INSTANCE.lootCrateNoDrop.passive;
        for (final RewardTable table : ClientQuestFile.INSTANCE.rewardTables) {
            if (table.lootCrate != null) {
                total += table.lootCrate.drops.passive;
            }
        }
        mc.field_71466_p.func_78276_b(this.chance("passive", this.crate.drops.passive, total), 36, 10, -14540254);
        total = ClientQuestFile.INSTANCE.lootCrateNoDrop.monster;
        for (final RewardTable table : ClientQuestFile.INSTANCE.rewardTables) {
            if (table.lootCrate != null) {
                total += table.lootCrate.drops.monster;
            }
        }
        mc.field_71466_p.func_78276_b(this.chance("monster", this.crate.drops.monster, total), 36, 19, -14540254);
        total = ClientQuestFile.INSTANCE.lootCrateNoDrop.boss;
        for (final RewardTable table : ClientQuestFile.INSTANCE.rewardTables) {
            if (table.lootCrate != null) {
                total += table.lootCrate.drops.boss;
            }
        }
        mc.field_71466_p.func_78276_b(this.chance("boss", this.crate.drops.boss, total), 36, 28, -14540254);
    }
    
    public void onTooltip(final int slot, final boolean input, final ItemStack ingredient, final List<String> tooltip) {
        if (slot > 0 && slot - 1 < this.items.size()) {
            for (int i = 0; i < this.items.size(); ++i) {
                if (this.items.get(i) == ingredient) {
                    tooltip.add(TextFormatting.GRAY + I18n.func_135052_a("jei.ftbquests.lootcrates.chance", new Object[] { TextFormatting.GOLD + WeightedReward.chanceString(this.rewards.get(i).weight, this.crate.table.getTotalWeight(true)) }));
                    return;
                }
            }
        }
    }
}
