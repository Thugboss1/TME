// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.gui;

import forestry.core.gui.GuiForestry;

public class GuiBackpack extends GuiForestry<ContainerBackpack>
{
    public GuiBackpack(final ContainerBackpack container) {
        this("textures/gui/backpack.png", container);
    }
    
    protected GuiBackpack(final String texture, final ContainerBackpack container) {
        super(texture, container);
    }
    
    @Override
    protected void addLedgers() {
    }
}
