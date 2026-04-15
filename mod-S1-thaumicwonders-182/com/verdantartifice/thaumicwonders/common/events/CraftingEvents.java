// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.events;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;
import thaumcraft.api.aura.AuraHelper;
import com.verdantartifice.thaumicwonders.common.items.ItemsTW;
import com.verdantartifice.thaumicwonders.common.crafting.recipes.RecipeDisjunctionClothUse;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicwonders")
public class CraftingEvents
{
    @SubscribeEvent
    public static void onCrafting(final PlayerEvent.ItemCraftedEvent event) {
        if (!event.player.field_70170_p.field_72995_K && RecipeDisjunctionClothUse.matches(event.craftMatrix)) {
            int index = 0;
            while (index < event.craftMatrix.func_70302_i_()) {
                final ItemStack stack = event.craftMatrix.func_70301_a(index);
                if (!stack.func_190926_b() && stack.func_77973_b() != ItemsTW.DISJUNCTION_CLOTH && stack.func_77948_v()) {
                    final NBTTagList tagList = stack.func_77986_q();
                    int totalLevels = 0;
                    for (int tagIndex = 0; tagIndex < tagList.func_74745_c(); ++tagIndex) {
                        final NBTTagCompound tag = tagList.func_150305_b(tagIndex);
                        totalLevels += tag.func_74762_e("lvl");
                    }
                    if (totalLevels > 0) {
                        AuraHelper.addVis(event.player.field_70170_p, event.player.func_180425_c(), totalLevels * 5.0f);
                        break;
                    }
                    break;
                }
                else {
                    ++index;
                }
            }
        }
    }
}
