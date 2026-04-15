// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.filter;

import mekanism.common.inventory.container.ContainerFilter;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.client.gui.GuiMekanismTile;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

@SideOnly(Side.CLIENT)
public abstract class GuiFilter<TILE extends TileEntityContainerBlock> extends GuiMekanismTile<TILE>
{
    protected GuiFilter(final TILE tile, final Container container) {
        super(tile, container);
    }
    
    protected GuiFilter(final EntityPlayer player, final TILE tile) {
        super(tile, new ContainerFilter(player.field_71071_by, tile));
    }
    
    protected abstract void addButtons();
    
    protected abstract void sendPacketToServer(final int p0);
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.addButtons();
    }
}
