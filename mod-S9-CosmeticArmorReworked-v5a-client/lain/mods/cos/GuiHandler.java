// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.inventory.Container;
import lain.mods.cos.client.GuiCosArmorInventory;
import lain.mods.cos.inventory.ContainerCosArmor;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public Object getClientGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (id) {
            case 1: {
                final GuiCosArmorInventory newGui = new GuiCosArmorInventory((Container)new ContainerCosArmor(player.field_71071_by, CosmeticArmorReworked.invMan.getCosArmorInventoryClient(player.func_110124_au()), player));
                final GuiScreen gui = FMLClientHandler.instance().getClient().field_71462_r;
                if (gui instanceof GuiInventory) {
                    newGui.oldMouseX = ((GuiInventory)gui).field_147048_u;
                    newGui.oldMouseY = ((GuiInventory)gui).field_147047_v;
                }
                return newGui;
            }
            default: {
                return null;
            }
        }
    }
    
    public Object getServerGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (id) {
            case 1: {
                return new ContainerCosArmor(player.field_71071_by, CosmeticArmorReworked.invMan.getCosArmorInventory(player.func_110124_au()), player);
            }
            default: {
                return null;
            }
        }
    }
}
