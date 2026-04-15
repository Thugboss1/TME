// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.layers.titlescreen.forge.copyright;

import java.io.IOException;
import net.minecraft.client.gui.FontRenderer;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationElement;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationItem;

public class TitleScreenForgeCopyrightItem extends DeepCustomizationItem
{
    public TitleScreenForgeCopyrightItem(final DeepCustomizationElement parentElement, final PropertiesSection item) {
        super(parentElement, item);
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        final String line = Locals.localize("fancymenu.helper.editor.element.vanilla.deepcustomization.titlescreen.forge.copyright.example.line1", new String[0]);
        final int lineCount = 0;
        menu.func_73731_b(font, line, menu.field_146294_l - font.func_78256_a(line) - 1, menu.field_146295_m - (11 + (lineCount + 1) * (font.field_78288_b + 1)), 16777215);
        this.setWidth(font.func_78256_a(line));
        this.setHeight(font.field_78288_b);
        this.posX = menu.field_146294_l - this.getWidth() - 1;
        this.posY = menu.field_146295_m - 11 - font.field_78288_b;
    }
}
