// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui;

import com.supermartijn642.core.ClientUtils;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import java.util.function.Supplier;
import net.minecraft.item.ItemStack;

public abstract class ItemBaseContainer extends ObjectBaseContainer<ItemStack>
{
    private final Supplier<ItemStack> stackSupplier;
    
    private ItemBaseContainer(final EntityPlayer player, final Supplier<ItemStack> itemStackSupplier) {
        super(player);
        this.stackSupplier = itemStackSupplier;
    }
    
    protected ItemBaseContainer(final EntityPlayer player, final int playerSlot) {
        this(player, () -> player.field_71071_by.func_70301_a(playerSlot));
    }
    
    protected ItemBaseContainer(final EntityPlayer player, final EnumHand hand) {
        this(player, () -> ClientUtils.getPlayer().func_184586_b(hand));
    }
    
    @Override
    protected ItemStack getObject() {
        return this.stackSupplier.get();
    }
}
