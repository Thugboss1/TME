// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.layers.titlescreen.logo;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationElement;
import net.minecraft.util.ResourceLocation;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationItem;

public class TitleScreenLogoItem extends DeepCustomizationItem
{
    private static final ResourceLocation MINECRAFT_LOGO;
    private static final ResourceLocation MINECRAFT_EDITION;
    
    public TitleScreenLogoItem(final DeepCustomizationElement parentElement, final PropertiesSection item) {
        super(parentElement, item);
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        final int j = menu.field_146294_l / 2 - 137;
        this.posX = j;
        this.posY = 30;
        this.setWidth(274);
        this.setHeight(52);
        GlStateManager.func_179147_l();
        Minecraft.func_71410_x().func_110434_K().func_110577_a(TitleScreenLogoItem.MINECRAFT_LOGO);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        menu.func_73729_b(j + 0, 30, 0, 0, 155, 44);
        menu.func_73729_b(j + 155, 30, 0, 45, 155, 44);
        final String version = "1.12.2";
        if (version.equals("1.12.2")) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(TitleScreenLogoItem.MINECRAFT_EDITION);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GuiScreen.func_146110_a(j + 88, 67, 0.0f, 0.0f, 98, 14, 128.0f, 16.0f);
        }
    }
    
    static {
        MINECRAFT_LOGO = new ResourceLocation("textures/gui/title/minecraft.png");
        MINECRAFT_EDITION = new ResourceLocation("textures/gui/title/edition.png");
    }
}
