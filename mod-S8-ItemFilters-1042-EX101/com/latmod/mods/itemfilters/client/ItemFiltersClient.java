// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.client;

import net.minecraft.client.gui.GuiScreen;
import com.latmod.mods.itemfilters.gui.GuiSelectFilter;
import com.latmod.mods.itemfilters.api.IItemFilter;
import com.latmod.mods.itemfilters.net.MessageUpdateItem;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumHand;
import com.latmod.mods.itemfilters.item.ItemFilter;
import com.latmod.mods.itemfilters.ItemFiltersCommon;

public class ItemFiltersClient extends ItemFiltersCommon
{
    @Override
    public void openSelectionGUI(final ItemFilter.ItemFilterData data, final EnumHand hand) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiSelectFilter(data, () -> new MessageUpdateItem(hand, data).send()));
    }
    
    @Override
    public void openGUI(final IItemFilter filter, final EnumHand hand) {
        filter.openEditingGUI(() -> new MessageUpdateItem(hand, filter).send());
    }
}
