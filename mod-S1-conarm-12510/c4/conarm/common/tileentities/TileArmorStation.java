// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.tileentities;

import c4.conarm.common.inventory.ContainerArmorStation;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import c4.conarm.client.gui.GuiArmorStation;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import slimeknights.tconstruct.tools.common.tileentity.TileToolStation;

public class TileArmorStation extends TileToolStation
{
    public TileArmorStation() {
        this.inventoryTitle = "gui.armorstation.name";
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer createGui(final InventoryPlayer inventoryPlayer, final World world, final BlockPos pos) {
        return (GuiContainer)new GuiArmorStation(inventoryPlayer, world, pos, this);
    }
    
    public Container createContainer(final InventoryPlayer inventoryPlayer, final World world, final BlockPos pos) {
        return (Container)new ContainerArmorStation(inventoryPlayer, this, false);
    }
}
