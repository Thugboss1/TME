// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.jei;

import com.feed_the_beast.ftbquests.quest.QuestObject;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import com.feed_the_beast.ftbquests.quest.loot.RewardTable;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.loot.WeightedReward;
import com.latmod.mods.itemfilters.item.ItemFiltersItems;
import com.feed_the_beast.ftbquests.quest.reward.RandomReward;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.init.Items;
import com.feed_the_beast.ftblib.lib.icon.ItemIcon;
import com.latmod.mods.itemfilters.api.ItemFiltersAPI;
import java.util.Collection;
import com.latmod.mods.itemfilters.filters.ORFilter;
import com.feed_the_beast.ftbquests.quest.task.ItemTask;
import com.feed_the_beast.ftbquests.quest.task.Task;
import java.util.Collections;
import java.util.ArrayList;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.feed_the_beast.ftbquests.quest.Quest;
import mezz.jei.api.recipe.IRecipeWrapper;

public class QuestWrapper implements IRecipeWrapper
{
    public final Quest quest;
    public final String name;
    public final List<List<ItemStack>> input;
    public final List<List<ItemStack>> output;
    
    public QuestWrapper(final Quest q, final List<Reward> rewards) {
        this.quest = q;
        this.name = this.quest.getTitle();
        this.input = new ArrayList<List<ItemStack>>(5);
        this.output = new ArrayList<List<ItemStack>>(5);
        if (this.quest.tasks.size() == 1) {
            this.input.add(Collections.emptyList());
            this.input.add(Collections.emptyList());
            this.input.add(Collections.emptyList());
            this.input.add(Collections.emptyList());
        }
        for (final Task task : this.quest.tasks) {
            if (task instanceof ItemTask) {
                final ORFilter filter = new ORFilter();
                filter.items.addAll(((ItemTask)task).items);
                final List<ItemStack> list = new ArrayList<ItemStack>();
                filter.getValidItems((List)list);
                this.input.add(list);
            }
            else {
                final Object object = task.getIngredient();
                ItemStack stack = (ItemStack)((object instanceof ItemStack) ? object : ItemStack.field_190927_a);
                if (!stack.func_190926_b()) {
                    final List<ItemStack> list2 = new ArrayList<ItemStack>();
                    ItemFiltersAPI.getValidItems(stack, (List)list2);
                    this.input.add(list2);
                }
                else if (task.getIcon() instanceof ItemIcon) {
                    stack = ((ItemIcon)task.getIcon()).getStack().func_77946_l();
                    stack.func_151001_c(task.getTitle());
                    this.input.add(Collections.singletonList(stack));
                }
                else {
                    stack = new ItemStack(Items.field_151159_an);
                    stack.func_151001_c(task.getTitle());
                    stack.func_77983_a("icon", (NBTBase)new NBTTagString(task.getIcon().toString()));
                    this.input.add(Collections.singletonList(stack));
                }
            }
        }
        if (rewards.size() == 1) {
            this.output.add(Collections.emptyList());
            this.output.add(Collections.emptyList());
            this.output.add(Collections.emptyList());
            this.output.add(Collections.emptyList());
        }
        for (final Reward reward : rewards) {
            final Object object = reward.getIngredient();
            ItemStack stack = (ItemStack)((object instanceof ItemStack) ? object : ItemStack.field_190927_a);
            if (!stack.func_190926_b()) {
                this.output.add(Collections.singletonList(stack.func_77946_l()));
            }
            else if (reward instanceof RandomReward) {
                final List<ItemStack> list2 = new ArrayList<ItemStack>();
                final RewardTable table = ((RandomReward)reward).getTable();
                if (table.hideTooltip) {
                    final ItemStack unknown = new ItemStack(ItemFiltersItems.MISSING);
                    unknown.func_151001_c("Unknown Reward");
                    list2.add(unknown);
                }
                else {
                    for (final WeightedReward reward2 : table.rewards) {
                        final Object object2 = reward2.reward.getIngredient();
                        if (object2 instanceof ItemStack) {
                            list2.add((ItemStack)object2);
                        }
                    }
                }
                this.output.add(list2);
            }
            else if (reward.getIcon() instanceof ItemIcon) {
                stack = ((ItemIcon)reward.getIcon()).getStack().func_77946_l();
                stack.func_151001_c(reward.getTitle());
                this.output.add(Collections.singletonList(stack));
            }
            else {
                stack = new ItemStack(Items.field_151159_an);
                stack.func_151001_c(reward.getTitle());
                stack.func_77983_a("icon", (NBTBase)new NBTTagString(reward.getIcon().toString()));
                this.output.add(Collections.singletonList(stack));
            }
        }
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, (List)this.input);
        ingredients.setOutputLists(VanillaTypes.ITEM, (List)this.output);
    }
    
    public void drawInfo(final Minecraft mc, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final String s = TextFormatting.UNDERLINE + this.quest.getTitle();
        final int w = mc.field_71466_p.func_78256_a(s);
        final int h = 9;
        final int x = (recipeWidth - w) / 2;
        final int y = 3;
        mc.field_71466_p.func_78276_b(s, x, y, (mouseX >= x && mouseY >= y && mouseX < x + w && mouseY < y + h) ? -5735842 : -12636637);
    }
    
    public boolean handleClick(final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
        if (mouseY >= 0 && mouseY < 20 && !ClientQuestFile.INSTANCE.disableGui) {
            ClientQuestFile.INSTANCE.questTreeGui.open(this.quest, true);
            return true;
        }
        return false;
    }
}
