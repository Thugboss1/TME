// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.tileentity;

import slimeknights.tconstruct.tools.common.inventory.ContainerToolForge;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.tconstruct.tools.common.client.GuiToolForge;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;

public class TileToolForge extends TileToolStation
{
    public TileToolForge() {
        this.inventoryTitle = "gui.toolforge.name";
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public GuiContainer createGui(final InventoryPlayer inventoryplayer, final World world, final BlockPos pos) {
        return (GuiContainer)new GuiToolForge(inventoryplayer, world, pos, this);
    }
    
    @Override
    public Container createContainer(final InventoryPlayer inventoryplayer, final World world, final BlockPos pos) {
        return (Container)new ContainerToolForge(inventoryplayer, this);
    }
}
