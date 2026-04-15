// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item;

import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.fancymenu.menu.slideshow.SlideshowHandler;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.slideshow.ExternalTextureSlideshowRenderer;

public class SlideshowCustomizationItem extends CustomizationItemBase
{
    public ExternalTextureSlideshowRenderer renderer;
    
    public SlideshowCustomizationItem(final PropertiesSection item) {
        super(item);
        this.renderer = null;
        if (this.action != null && this.action.equalsIgnoreCase("addslideshow")) {
            this.value = item.getEntryValue("name");
            if (this.value != null && SlideshowHandler.slideshowExists(this.value)) {
                this.renderer = SlideshowHandler.getSlideshow(this.value);
            }
            else if (FancyMenu.config.getOrDefault("showdebugwarnings", (Object)true)) {
                System.out.println("###################### WARNING [FANCYMENU] ######################");
                System.out.println("SLIDESHOW NOT FOUND: " + this.value);
                System.out.println("#################################################################");
            }
        }
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        if (!this.shouldRender()) {
            return;
        }
        final int x = this.getPosX(menu);
        final int y = this.getPosY(menu);
        if (this.renderer != null && this.renderer.isReady()) {
            final int cachedX = this.renderer.x;
            final int cachedY = this.renderer.y;
            final int cachedWidth = this.renderer.width;
            final int cachedHeight = this.renderer.height;
            this.renderer.slideshowOpacity = this.opacity;
            this.renderer.x = x;
            this.renderer.y = y;
            if (this.getHeight() > -1) {
                this.renderer.height = this.getHeight();
            }
            if (this.getWidth() > -1) {
                this.renderer.width = this.getWidth();
            }
            this.renderer.render();
            this.renderer.x = cachedX;
            this.renderer.y = cachedY;
            this.renderer.width = cachedWidth;
            this.renderer.height = cachedHeight;
        }
    }
}
