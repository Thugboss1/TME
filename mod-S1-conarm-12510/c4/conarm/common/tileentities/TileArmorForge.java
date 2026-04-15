// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.tileentities;

import c4.conarm.common.inventory.ContainerArmorForge;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import c4.conarm.client.gui.GuiArmorForge;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;

public class TileArmorForge extends TileArmorStation
{
    public TileArmorForge() {
        this.inventoryTitle = "gui.armorforge.name";
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public GuiContainer createGui(final InventoryPlayer inventoryPlayer, final World world, final BlockPos pos) {
        return (GuiContainer)new GuiArmorForge(inventoryPlayer, world, pos, this);
    }
    
    @Override
    public Container createContainer(final InventoryPlayer inventoryPlayer, final World world, final BlockPos pos) {
        return (Container)new ContainerArmorForge(inventoryPlayer, this);
    }
}
