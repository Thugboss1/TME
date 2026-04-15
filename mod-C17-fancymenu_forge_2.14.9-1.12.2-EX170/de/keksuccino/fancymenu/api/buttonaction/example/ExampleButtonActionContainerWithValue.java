// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.buttonaction.example;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiMessageDialog;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.api.buttonaction.ButtonActionContainer;

public class ExampleButtonActionContainerWithValue extends ButtonActionContainer
{
    public ExampleButtonActionContainerWithValue() {
        super("super_unique_action_identifier");
    }
    
    @Override
    public String getAction() {
        return "customaction2";
    }
    
    @Override
    public boolean hasValue() {
        return true;
    }
    
    @Override
    public void execute(final String value) {
        if (value != null) {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiMessageDialog((GuiScreen)new GuiMainMenu(), "Message", (ITextComponent)new TextComponentString(value), "Back"));
        }
    }
    
    @Override
    public String getActionDescription() {
        return "Show custom text in a dirt message screen.";
    }
    
    @Override
    public String getValueDescription() {
        return "Display Text";
    }
    
    @Override
    public String getValueExample() {
        return "cool text to display";
    }
}
