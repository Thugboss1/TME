// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.events;

import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.Event;

public class OnItemRightClickEvent extends Event
{
    private final World world;
    private final EntityPlayer player;
    private final ItemStack itemStack;
    private final EnumHand hand;
    private EnumActionResult result;
    
    public OnItemRightClickEvent(final World world, final EntityPlayer player, final ItemStack itemStack, final EnumHand hand) {
        this.world = world;
        this.player = player;
        this.itemStack = itemStack;
        this.hand = hand;
        this.result = EnumActionResult.FAIL;
    }
    
    public boolean isCancelable() {
        return true;
    }
    
    public EnumActionResult getEnumResult() {
        return this.result;
    }
    
    public void setEnumResult(final EnumActionResult result) {
        this.result = result;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    public EnumHand getHand() {
        return this.hand;
    }
}
