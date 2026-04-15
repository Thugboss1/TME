// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.item.example;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.rendering.RenderUtils;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;
import java.awt.Color;
import de.keksuccino.fancymenu.api.item.CustomizationItem;

public class ExampleCustomizationItem extends CustomizationItem
{
    public String displayText;
    public String backgroundColorString;
    public Color backgroundColor;
    
    public ExampleCustomizationItem(final CustomizationItemContainer parentContainer, final PropertiesSection item) {
        super(parentContainer, item);
        this.displayText = "placeholder";
        this.backgroundColorString = "#38ff38";
        this.backgroundColor = new Color(56, 255, 56);
        final String backColorHex = item.getEntryValue("background_color");
        if (backColorHex != null) {
            final Color c = RenderUtils.getColorFromHexString(backColorHex);
            if (c != null) {
                this.backgroundColor = c;
                this.backgroundColorString = backColorHex;
            }
        }
        final String dText = item.getEntryValue("display_text");
        if (dText != null) {
            this.displayText = dText;
        }
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        if (this.shouldRender()) {
            final int x = this.getPosX(menu);
            final int y = this.getPosY(menu);
            GlStateManager.func_179147_l();
            func_73734_a(x, y, x + this.getWidth(), y + this.getHeight(), this.backgroundColor.getRGB() | MathHelper.func_76123_f(this.opacity * 255.0f) << 24);
            if (this.displayText != null) {
                String text;
                if (!CustomizationItemBase.isEditorActive()) {
                    text = PlaceholderParser.replacePlaceholders(this.displayText);
                }
                else {
                    text = StringUtils.convertFormatCodes(this.displayText, "&", "§");
                }
                this.func_73731_b(Minecraft.func_71410_x().field_71466_p, text, x + 10, y + 10, -1 | MathHelper.func_76123_f(this.opacity * 255.0f) << 24);
            }
        }
    }
}
