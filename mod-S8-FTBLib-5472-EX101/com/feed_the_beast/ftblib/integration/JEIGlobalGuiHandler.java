// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.integration;

import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.gui.WrappedIngredient;
import com.feed_the_beast.ftblib.lib.gui.IGuiWrapper;
import net.minecraft.client.gui.GuiScreen;
import java.util.Collections;
import com.feed_the_beast.ftblib.client.FTBLibClientEventHandler;
import net.minecraft.client.Minecraft;
import java.awt.Rectangle;
import java.util.Collection;
import mezz.jei.api.gui.IGlobalGuiHandler;

public class JEIGlobalGuiHandler implements IGlobalGuiHandler
{
    public Collection<Rectangle> getGuiExtraAreas() {
        final GuiScreen currentScreen = Minecraft.func_71410_x().field_71462_r;
        if (FTBLibClientEventHandler.areButtonsVisible(currentScreen)) {
            return Collections.singleton(FTBLibClientEventHandler.lastDrawnArea);
        }
        return (Collection<Rectangle>)Collections.emptySet();
    }
    
    @Nullable
    public Object getIngredientUnderMouse(final int mouseX, final int mouseY) {
        final GuiScreen currentScreen = Minecraft.func_71410_x().field_71462_r;
        if (currentScreen instanceof IGuiWrapper) {
            return WrappedIngredient.unwrap(((IGuiWrapper)currentScreen).getGui().getIngredientUnderMouse());
        }
        return null;
    }
}
