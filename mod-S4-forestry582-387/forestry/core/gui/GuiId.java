// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

public class GuiId
{
    private final int id;
    private final GuiType guiType;
    private final Class<? extends IGuiHandlerForestry> guiHandlerClass;
    
    GuiId(final int id, final GuiType guiType, final Class<? extends IGuiHandlerForestry> guiHandlerClass) {
        this.id = id;
        this.guiType = guiType;
        this.guiHandlerClass = guiHandlerClass;
    }
    
    public GuiType getGuiType() {
        return this.guiType;
    }
    
    public Class<? extends IGuiHandlerForestry> getGuiHandlerClass() {
        return this.guiHandlerClass;
    }
    
    public int getId() {
        return this.id;
    }
}
