// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.layers.titlescreen.realmsnotification;

import java.io.IOException;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationElement;
import net.minecraft.util.ResourceLocation;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationItem;

public class TitleScreenRealmsNotificationItem extends DeepCustomizationItem
{
    private static final ResourceLocation NEWS_ICON_LOCATION;
    
    public TitleScreenRealmsNotificationItem(final DeepCustomizationElement parentElement, final PropertiesSection item) {
        super(parentElement, item);
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        GlStateManager.func_179147_l();
        final int yStart = menu.field_146295_m / 4 + 48;
        final int l = menu.field_146294_l / 2 + 80;
        final int i1 = yStart + 48 + 2;
        final int j1 = 0;
        final int xOffset = 20;
        final int realmsButtonX = menu.field_146294_l / 2 + 2;
        final int realmsButtonY = yStart + 48;
        final int realmsButtonWidth = 98;
        Minecraft.func_71410_x().func_110434_K().func_110577_a(TitleScreenRealmsNotificationItem.NEWS_ICON_LOCATION);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(0.4f, 0.4f, 0.4f);
        Gui.func_146110_a((int)((l + 2 - j1) * 2.5 + xOffset / 0.4f), (int)(i1 * 2.5), 0.0f, 0.0f, 40, 40, 40.0f, 40.0f);
        GlStateManager.func_179121_F();
        this.setWidth(13);
        this.setHeight(13);
        this.posX = realmsButtonX + realmsButtonWidth + xOffset - 17;
        this.posY = realmsButtonY + 4;
    }
    
    static {
        NEWS_ICON_LOCATION = new ResourceLocation("realms", "textures/gui/realms/news_notification_mainscreen.png");
    }
}
