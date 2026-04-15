// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.layers.titlescreen.forge.top;

import java.io.IOException;
import net.minecraft.client.gui.FontRenderer;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationElement;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationItem;

public class TitleScreenForgeTopItem extends DeepCustomizationItem
{
    public TitleScreenForgeTopItem(final DeepCustomizationElement parentElement, final PropertiesSection item) {
        super(parentElement, item);
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        final String line1 = Locals.localize("fancymenu.helper.editor.element.vanilla.deepcustomization.titlescreen.forge.top.example.line1", new String[0]);
        menu.func_73732_a(font, line1, menu.field_146294_l / 2, 4 + 0 * (font.field_78288_b + 1), -1);
        final String line2 = Locals.localize("fancymenu.helper.editor.element.vanilla.deepcustomization.titlescreen.forge.top.example.line2", new String[0]);
        menu.func_73732_a(font, line2, menu.field_146294_l / 2, 4 + 1 * (font.field_78288_b + 1), -1);
        this.setWidth(font.func_78256_a(line1));
        final int w2 = font.func_78256_a(line2);
        if (this.width < w2) {
            this.setWidth(w2);
        }
        this.setHeight(font.field_78288_b * 2 + 1);
        this.posX = menu.field_146294_l / 2 - this.getWidth() / 2;
        this.posY = 4;
    }
}
