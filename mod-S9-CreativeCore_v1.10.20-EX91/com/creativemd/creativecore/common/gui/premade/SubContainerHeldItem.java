// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.premade;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.creativemd.creativecore.common.gui.container.SubContainer;

public abstract class SubContainerHeldItem extends SubContainer
{
    public ItemStack stack;
    public int index;
    
    public SubContainerHeldItem(final EntityPlayer player, final ItemStack stack, final int index) {
        super(player);
        this.index = index;
        this.stack = stack;
    }
    
    @Override
    public void addPlayerSlotsToContainer(final EntityPlayer player) {
        this.addPlayerSlotsToContainer(player, this.index);
    }
    
    @Override
    public void addPlayerSlotsToContainer(final EntityPlayer player, final int x, final int y) {
        this.addPlayerSlotsToContainer(player, x, y, this.index);
    }
}
