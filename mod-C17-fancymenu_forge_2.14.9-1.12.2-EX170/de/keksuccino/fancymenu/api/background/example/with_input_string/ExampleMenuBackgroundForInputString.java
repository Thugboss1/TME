// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.background.example.with_input_string;

import net.minecraft.client.gui.Gui;
import de.keksuccino.konkrete.rendering.RenderUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.resources.TextureHandler;
import java.io.File;
import javax.annotation.Nonnull;
import de.keksuccino.fancymenu.api.background.MenuBackgroundType;
import de.keksuccino.konkrete.resources.ExternalTextureResourceLocation;
import de.keksuccino.fancymenu.api.background.MenuBackground;

public class ExampleMenuBackgroundForInputString extends MenuBackground
{
    private ExternalTextureResourceLocation imageLocation;
    
    public ExampleMenuBackgroundForInputString(@Nonnull final MenuBackgroundType type, final String imagePath) {
        super("unused_identifier", type);
        this.imageLocation = null;
        final File imageFile = new File(imagePath);
        if (imageFile.exists() && (imageFile.getPath().toLowerCase().endsWith(".jpg") || imageFile.getPath().toLowerCase().endsWith(".jpeg") || imageFile.getPath().toLowerCase().endsWith(".png"))) {
            this.imageLocation = TextureHandler.getResource(imageFile.getPath());
            if (this.imageLocation != null) {
                this.imageLocation.loadTexture();
            }
        }
    }
    
    @Override
    public void onOpenMenu() {
    }
    
    @Override
    public void render(final GuiScreen screen, final boolean keepAspectRatio) {
        try {
            if (this.imageLocation != null && this.imageLocation.isReady()) {
                GlStateManager.func_179147_l();
                RenderUtils.bindTexture(this.imageLocation.getResourceLocation());
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                if (!keepAspectRatio) {
                    Gui.func_146110_a(0, 0, 1.0f, 1.0f, screen.field_146294_l, screen.field_146295_m, (float)screen.field_146294_l, (float)screen.field_146295_m);
                }
                else {
                    final int w = this.imageLocation.getWidth();
                    final int h = this.imageLocation.getHeight();
                    final double ratio = w / (double)h;
                    final int wfinal = (int)(screen.field_146295_m * ratio);
                    final int screenCenterX = screen.field_146294_l / 2;
                    if (wfinal < screen.field_146294_l) {
                        Gui.func_146110_a(0, 0, 1.0f, 1.0f, screen.field_146294_l, screen.field_146295_m, (float)screen.field_146294_l, (float)screen.field_146295_m);
                    }
                    else {
                        Gui.func_146110_a(screenCenterX - wfinal / 2, 0, 1.0f, 1.0f, wfinal, screen.field_146295_m, (float)wfinal, (float)screen.field_146295_m);
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
