// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.client.gui.part;

import thaumicenergistics.api.ThEApi;
import thaumicenergistics.container.part.ContainerSharedEssentiaBus;
import thaumicenergistics.container.part.ContainerEssentiaExportBus;

public class GuiEssentiaExportBus extends GuiSharedEssentiaBus
{
    public GuiEssentiaExportBus(final ContainerEssentiaExportBus container) {
        super(container);
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        this.field_146289_q.func_78276_b(ThEApi.instance().lang().guiEssentiaExportBus().getLocalizedKey(new Object[0]), 8, 6, 4210752);
    }
    
    @Override
    protected int getSlotBackgroundX() {
        return 79;
    }
    
    @Override
    protected int getSlotBackgroundY() {
        return 39;
    }
}
