// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database.gui.buttons;

import forestry.database.gui.GuiDatabase;
import forestry.core.gui.buttons.GuiBetterButton;

public class GuiDatabaseButton<V> extends GuiBetterButton
{
    public final DatabaseButton type;
    public final GuiDatabase gui;
    public V value;
    
    public GuiDatabaseButton(final int id, final int x, final int y, final V value, final GuiDatabase gui, final DatabaseButton type) {
        super(id, x, y, type.getDefaultTexture());
        this.type = type;
        this.gui = gui;
        this.setValue(value);
    }
    
    public void setValue(final V value) {
        this.value = value;
        if (value instanceof String) {
            this.setLabel((String)value);
        }
        this.type.onValueChange(this);
    }
    
    public void onPressed() {
        this.type.onPressed(this);
    }
    
    public V getValue() {
        return this.value;
    }
}
