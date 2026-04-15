// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client;

import javax.annotation.Nullable;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiErrorScreen;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.client.CustomModLoadingErrorDisplayException;

public class ApiJarPresentException extends CustomModLoadingErrorDisplayException
{
    private static final long serialVersionUID = 1L;
    @Nonnull
    private final String[] msgs;
    
    public ApiJarPresentException(@Nonnull final String[] msgs) {
        super(msgs[0], (Throwable)new RuntimeException());
        this.msgs = msgs;
    }
    
    public void initGui(final GuiErrorScreen errorScreen, final FontRenderer fontRenderer) {
    }
    
    public void drawScreen(@Nullable final GuiErrorScreen errorScreen, @Nullable final FontRenderer fontRenderer, final int mouseRelX, final int mouseRelY, final float tickTime) {
        if (errorScreen == null || fontRenderer == null) {
            return;
        }
        int y = errorScreen.field_146295_m / 2 - this.msgs.length * 5;
        for (final String msg : this.msgs) {
            if (msg != null) {
                errorScreen.func_73732_a(fontRenderer, msg, errorScreen.field_146294_l / 2, y, 16777215);
                y += 10;
            }
            else {
                y += 5;
            }
        }
    }
}
