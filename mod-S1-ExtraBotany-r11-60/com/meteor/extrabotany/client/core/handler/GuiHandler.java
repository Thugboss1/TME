// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.core.handler;

import com.meteor.extrabotany.client.gui.handbag.GuiHandbag;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.client.gui.handbag.ContainerHandbag;
import com.meteor.extrabotany.client.gui.handbag.InventoryHandbag;
import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int handId, final int unused1, final int unused2) {
        final EnumHand hand = (handId == 1) ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND;
        final ItemStack stack = player.func_184586_b(hand);
        switch (ID) {
            case 0: {
                if (stack.func_77973_b() == ModItems.masterhandbag) {
                    return new ContainerHandbag(player, new InventoryHandbag(stack));
                }
                break;
            }
        }
        return null;
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int handId, final int unused1, final int unused2) {
        final EnumHand hand = (handId == 1) ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND;
        final ItemStack stack = player.func_184586_b(hand);
        switch (ID) {
            case 0: {
                if (stack.func_77973_b() == ModItems.masterhandbag) {
                    return new GuiHandbag(player, new InventoryHandbag(stack));
                }
                break;
            }
        }
        return null;
    }
}
