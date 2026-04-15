// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.layers.titlescreen.branding;

import java.io.IOException;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationElement;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationItem;

public class TitleScreenBrandingItem extends DeepCustomizationItem
{
    protected int lastWidth;
    protected int lastHeight;
    
    public TitleScreenBrandingItem(final DeepCustomizationElement parentElement, final PropertiesSection item) {
        super(parentElement, item);
        this.lastWidth = 0;
        this.lastHeight = 0;
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        GlStateManager.func_179147_l();
        this.lastWidth = 0;
        this.lastHeight = 0;
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        final List<String> brandings = Lists.reverse(FMLCommonHandler.instance().getBrandings(true));
        for (int brdline = 0; brdline < brandings.size(); ++brdline) {
            final String brd = brandings.get(brdline);
            if (!Strings.isNullOrEmpty(brd)) {
                menu.func_73731_b(Minecraft.func_71410_x().field_71466_p, brd, 2, menu.field_146295_m - (10 + brdline * (Minecraft.func_71410_x().field_71466_p.field_78288_b + 1)), 16777215);
                final int w = font.func_78256_a(brd);
                if (this.lastWidth < w) {
                    this.lastWidth = w;
                }
                this.lastHeight += font.field_78288_b + 1;
            }
        }
        this.setWidth(this.lastWidth);
        this.setHeight(this.lastHeight);
        this.posX = 2;
        this.posY = menu.field_146295_m - 2 - this.lastHeight;
    }
}
