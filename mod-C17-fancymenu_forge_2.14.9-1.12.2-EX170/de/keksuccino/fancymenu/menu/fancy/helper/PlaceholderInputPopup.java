// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper;

import net.minecraft.client.Minecraft;
import java.util.function.Consumer;
import de.keksuccino.konkrete.input.CharacterFilter;
import java.awt.Color;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;

public class PlaceholderInputPopup extends FMTextInputPopup
{
    public PlaceholderInputPopup(final Color color, final String title, final CharacterFilter filter, final int alpha) {
        super(color, title, filter, alpha);
    }
    
    public PlaceholderInputPopup(final Color color, final String title, final CharacterFilter filter, final int backgroundAlpha, final Consumer<String> callback) {
        super(color, title, filter, backgroundAlpha, callback);
    }
    
    protected void init(final Color color, final String title, final CharacterFilter filter, final Consumer<String> callback) {
        super.init(color, title, filter, (Consumer)callback);
        (this.textField = new PlaceholderEditBox(Minecraft.func_71410_x().field_71466_p, 0, 0, 200, 20, true, filter)).func_146205_d(true);
        this.textField.func_146195_b(false);
        this.textField.func_146203_f(1000);
    }
}
