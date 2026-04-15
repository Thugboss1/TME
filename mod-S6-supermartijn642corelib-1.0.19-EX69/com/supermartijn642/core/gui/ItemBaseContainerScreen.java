// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;

public abstract class ItemBaseContainerScreen<T extends ObjectBaseContainer<ItemStack>> extends ObjectBaseContainerScreen<ItemStack, T>
{
    public ItemBaseContainerScreen(final T screenContainer, final ITextComponent title) {
        super(screenContainer, title);
    }
}
