// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.utils;

import c4.conarm.client.gui.GuiContainerPotionBelt;
import c4.conarm.client.gui.GuiContainerKnapsack;
import c4.conarm.common.inventory.ContainerPotionBelt;
import net.minecraft.inventory.IInventory;
import c4.conarm.common.inventory.ContainerKnapsack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public static final int GUI_KNAPSACK_ID = 0;
    public static final int GUI_POTIONBELT_ID = 1;
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (ID) {
            case 0: {
                return new ContainerKnapsack((IInventory)player.field_71071_by, player.func_184582_a(EntityEquipmentSlot.CHEST));
            }
            case 1: {
                return new ContainerPotionBelt((IInventory)player.field_71071_by, player.func_184582_a(EntityEquipmentSlot.LEGS));
            }
            default: {
                return null;
            }
        }
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (ID) {
            case 0: {
                return new GuiContainerKnapsack(new ContainerKnapsack((IInventory)player.field_71071_by, player.func_184582_a(EntityEquipmentSlot.CHEST)), (IInventory)player.field_71071_by);
            }
            case 1: {
                return new GuiContainerPotionBelt(new ContainerPotionBelt((IInventory)player.field_71071_by, player.func_184582_a(EntityEquipmentSlot.LEGS)), (IInventory)player.field_71071_by);
            }
            default: {
                return null;
            }
        }
    }
}
