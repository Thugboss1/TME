// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import net.ilexiconn.llibrary.server.property.IStringProperty;

public class PropertyInputElement<T extends IElementGUI> extends InputElementBase<T>
{
    private final IStringProperty property;
    
    public PropertyInputElement(final T gui, final float posX, final float posY, final int width, final IStringProperty property) {
        super(gui, posX, posY, width, true, property.getString());
        this.property = property;
    }
    
    public void readValue() {
        this.setText(this.property.getString());
    }
    
    public boolean tryWriteValue() {
        if (this.property.trySetString(this.text)) {
            this.readValue();
            return true;
        }
        this.readValue();
        return false;
    }
    
    @Override
    protected void onSubmit() {
        this.tryWriteValue();
    }
    
    @Override
    protected boolean allowKey(final int key) {
        return true;
    }
}
