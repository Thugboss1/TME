// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.api.implementations.guiobjects.IPortableCell;
import net.minecraft.entity.player.InventoryPlayer;

public class GuiWirelessTerm extends GuiMEPortableCell
{
    public GuiWirelessTerm(final InventoryPlayer inventoryPlayer, final IPortableCell te) {
        super(inventoryPlayer, te);
    }
    
    @Override
    int getMaxRows() {
        return this.defaultGetMaxRows();
    }
}
