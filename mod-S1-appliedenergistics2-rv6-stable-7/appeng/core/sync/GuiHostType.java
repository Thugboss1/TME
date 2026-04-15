// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync;

public enum GuiHostType
{
    ITEM_OR_WORLD, 
    ITEM, 
    WORLD;
    
    public boolean isItem() {
        return this != GuiHostType.WORLD;
    }
    
    boolean isTile() {
        return this != GuiHostType.ITEM;
    }
}
