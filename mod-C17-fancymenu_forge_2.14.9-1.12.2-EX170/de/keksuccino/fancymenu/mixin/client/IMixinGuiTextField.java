// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mixin.client;

import org.spongepowered.asm.mixin.gen.Invoker;
import com.google.common.base.Predicate;
import net.minecraft.client.gui.GuiPageButtonList;
import org.spongepowered.asm.mixin.gen.Accessor;
import net.minecraft.client.gui.GuiTextField;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ GuiTextField.class })
public interface IMixinGuiTextField
{
    @Accessor("lineScrollOffset")
    int getDisplayPosFancyMenu();
    
    @Accessor("lineScrollOffset")
    void setDisplayPosFancyMenu(final int p0);
    
    @Accessor("text")
    void setValueFieldFancyMenu(final String p0);
    
    @Accessor("enableBackgroundDrawing")
    boolean getBorderedFancyMenu();
    
    @Accessor("maxStringLength")
    int getMaxLengthFancyMenu();
    
    @Accessor("guiResponder")
    GuiPageButtonList.GuiResponder getGuiResponderFancyMenu();
    
    @Accessor("validator")
    Predicate<String> getValidatorFancyMenu();
    
    @Accessor("selectionEnd")
    int getHighlightPosFancyMenu();
    
    @Accessor("selectionEnd")
    void setHighlightPosFancyMenu(final int p0);
    
    @Accessor("cursorPosition")
    void setCursorPositionFieldFancyMenu(final int p0);
    
    @Accessor("enabledColor")
    int getTextColorFancyMenu();
    
    @Accessor("disabledColor")
    int getTextColorUneditableFancyMenu();
    
    @Accessor("cursorCounter")
    int getFrameFancyMenu();
    
    @Accessor("cursorCounter")
    void setFrameFancyMenu(final int p0);
    
    @Invoker("drawSelectionBox")
    void invokeRenderHighlightFancyMenu(final int p0, final int p1, final int p2, final int p3);
}
