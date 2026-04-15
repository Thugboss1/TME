// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.events;

import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.fml.common.eventhandler.Event;

@Cancelable
public class OnItemRightClickEvent extends Event
{
    public final World world;
    public final EntityPlayer player;
    public final ItemStack itemStack;
    public final EnumHand hand;
    public EnumActionResult result;
    
    public OnItemRightClickEvent(final World world, final EntityPlayer player, final ItemStack itemStack, final EnumHand hand) {
        this.world = world;
        this.player = player;
        this.itemStack = itemStack;
        this.hand = hand;
        this.result = EnumActionResult.FAIL;
    }
    
    public static ActionResult<ItemStack> useItemRightClick(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack itemStack = player.func_184586_b(hand);
        final OnItemRightClickEvent event = new OnItemRightClickEvent(world, player, itemStack, hand);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return (ActionResult<ItemStack>)new ActionResult(event.result, (Object)itemStack);
        }
        return (ActionResult<ItemStack>)itemStack.func_77973_b().func_77659_a(world, player, hand);
    }
}
