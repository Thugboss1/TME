// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui;

import net.minecraft.util.EnumHand;
import com.supermartijn642.core.ClientUtils;
import net.minecraft.util.text.ITextComponent;
import java.util.function.Supplier;
import net.minecraft.item.ItemStack;

public abstract class ItemBaseScreen extends ObjectBaseScreen<ItemStack>
{
    private final Supplier<ItemStack> stackSupplier;
    
    private ItemBaseScreen(final ITextComponent title, final Supplier<ItemStack> itemStackSupplier) {
        super(title);
        this.stackSupplier = itemStackSupplier;
    }
    
    protected ItemBaseScreen(final ITextComponent title, final int playerSlot) {
        this(title, () -> ClientUtils.getPlayer().field_71071_by.func_70301_a(playerSlot));
    }
    
    protected ItemBaseScreen(final ITextComponent title, final EnumHand hand) {
        this(title, () -> ClientUtils.getPlayer().func_184586_b(hand));
    }
    
    @Override
    protected ItemStack getObject() {
        return this.stackSupplier.get();
    }
}
