// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.guihook;

import net.minecraft.client.gui.GuiScreen;

public interface IInputHandler
{
    default void onKeyTyped(final GuiScreen gui, final char keyChar, final int keyID) {
    }
    
    default boolean keyTyped(final GuiScreen gui, final char keyChar, final int keyCode) {
        return false;
    }
    
    default boolean lastKeyTyped(final GuiScreen gui, final char keyChar, final int keyID) {
        return false;
    }
    
    default boolean mouseClicked(final GuiScreen gui, final int mouseX, final int mouseY, final int button) {
        return false;
    }
    
    default void onMouseClicked(final GuiScreen gui, final int mouseX, final int mouseY, final int button) {
    }
    
    default void onMouseUp(final GuiScreen gui, final int mouseX, final int mouseY, final int button) {
    }
    
    default void onMouseClickedPost(final GuiScreen gui, final int mouseX, final int mouseY, final int button) {
    }
    
    default boolean mouseScrolled(final GuiScreen gui, final int mouseX, final int mouseY, final int scrolled) {
        return false;
    }
    
    default void onMouseDragged(final GuiScreen gui, final int mouseX, final int mouseY, final int button, final long heldTime) {
    }
}
