// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database.gui.buttons;

import forestry.database.DatabaseHelper;
import forestry.core.gui.buttons.StandardButtonTextureSets;
import forestry.core.gui.buttons.IButtonTextureSet;
import java.util.Collections;
import java.util.List;

public enum DatabaseButton
{
    SORT_DIRECTION_BUTTON {
        @Override
        public void onValueChange(final GuiDatabaseButton button) {
            final boolean ascending = button.getValue();
            button.setTexture(ascending ? StandardButtonTextureSets.ARROW_UP_BUTTON : StandardButtonTextureSets.ARROW_DOWN_BUTTON);
        }
        
        @Override
        public void onPressed(final GuiDatabaseButton button) {
            button.setValue(DatabaseHelper.ascending = !DatabaseHelper.ascending);
            button.gui.markForSorting();
        }
    };
    
    public List<String> getTooltip(final GuiDatabaseButton button) {
        return Collections.emptyList();
    }
    
    public IButtonTextureSet getDefaultTexture() {
        return StandardButtonTextureSets.SMALL_BLANK_BUTTON;
    }
    
    public void onValueChange(final GuiDatabaseButton button) {
    }
    
    public abstract void onPressed(final GuiDatabaseButton p0);
}
