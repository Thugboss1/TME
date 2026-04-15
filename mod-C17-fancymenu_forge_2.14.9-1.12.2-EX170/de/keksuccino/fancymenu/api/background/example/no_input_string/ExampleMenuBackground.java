// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.background.example.no_input_string;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.api.background.MenuBackgroundType;
import javax.annotation.Nonnull;
import java.awt.Color;
import de.keksuccino.fancymenu.api.background.MenuBackground;

public class ExampleMenuBackground extends MenuBackground
{
    protected Color color;
    
    public ExampleMenuBackground(@Nonnull final String uniqueBackgroundIdentifier, @Nonnull final MenuBackgroundType type, final Color color) {
        super(uniqueBackgroundIdentifier, type);
        this.color = color;
    }
    
    @Override
    public void onOpenMenu() {
    }
    
    @Override
    public void render(final GuiScreen screen, final boolean keepAspectRatio) {
        try {
            Gui.func_73734_a(0, 0, screen.field_146294_l, screen.field_146295_m, this.color.getRGB());
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
