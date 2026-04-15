// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.container.implementations.ContainerMEMonitorable;
import appeng.api.storage.ITerminalHost;
import appeng.container.implementations.ContainerMEPortableCell;
import appeng.api.implementations.guiobjects.IPortableCell;
import net.minecraft.entity.player.InventoryPlayer;

public class GuiMEPortableCell extends GuiMEMonitorable
{
    public GuiMEPortableCell(final InventoryPlayer inventoryPlayer, final IPortableCell te) {
        super(inventoryPlayer, te, new ContainerMEPortableCell(inventoryPlayer, te));
    }
    
    int defaultGetMaxRows() {
        return super.getMaxRows();
    }
    
    @Override
    int getMaxRows() {
        return 3;
    }
}
