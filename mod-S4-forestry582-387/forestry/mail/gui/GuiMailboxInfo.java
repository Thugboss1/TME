// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.SoundUtil;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;
import forestry.core.config.Config;
import net.minecraft.client.Minecraft;
import forestry.core.render.ForestryResource;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nullable;
import forestry.mail.POBoxInfo;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;

public class GuiMailboxInfo extends Gui
{
    public static final GuiMailboxInfo instance;
    private static final int WIDTH = 98;
    private static final int HEIGHT = 17;
    private final FontRenderer fontRenderer;
    @Nullable
    private POBoxInfo poInfo;
    private final ResourceLocation textureAlert;
    
    private GuiMailboxInfo() {
        this.textureAlert = new ForestryResource("textures/gui/mailalert.png");
        this.fontRenderer = Minecraft.func_71410_x().field_71466_p;
    }
    
    public void render() {
        if (this.poInfo == null || !Config.mailAlertEnabled || !this.poInfo.hasMail()) {
            return;
        }
        int x = 0;
        int y = 0;
        final Minecraft minecraft = Minecraft.func_71410_x();
        final ScaledResolution scaledresolution = new ScaledResolution(minecraft);
        if (Config.mailAlertXPosition == XPosition.RIGHT) {
            x = scaledresolution.func_78326_a() - 98;
        }
        if (Config.mailAlertYPosition == YPosition.BOTTOM) {
            y = scaledresolution.func_78328_b() - 17;
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179140_f();
        final TextureManager textureManager = minecraft.func_110434_K();
        textureManager.func_110577_a(this.textureAlert);
        this.func_73729_b(x, y, 0, 0, 98, 17);
        this.fontRenderer.func_78276_b(Integer.toString(this.poInfo.playerLetters), x + 27 + this.getCenteredOffset(Integer.toString(this.poInfo.playerLetters), 22), y + 5, 16777215);
        this.fontRenderer.func_78276_b(Integer.toString(this.poInfo.tradeLetters), x + 75 + this.getCenteredOffset(Integer.toString(this.poInfo.tradeLetters), 22), y + 5, 16777215);
    }
    
    protected int getCenteredOffset(final String string, final int xWidth) {
        return (xWidth - this.fontRenderer.func_78256_a(string)) / 2;
    }
    
    public boolean hasPOBoxInfo() {
        return this.poInfo != null;
    }
    
    @SideOnly(Side.CLIENT)
    public void setPOBoxInfo(final EntityPlayer player, final POBoxInfo info) {
        boolean playJingle = false;
        if (info.hasMail()) {
            if (this.poInfo == null) {
                playJingle = true;
            }
            else if (this.poInfo.playerLetters != info.playerLetters || this.poInfo.tradeLetters != info.tradeLetters) {
                playJingle = true;
            }
        }
        if (playJingle) {
            SoundUtil.playSoundEvent(SoundEvents.field_187802_ec);
        }
        this.poInfo = info;
    }
    
    static {
        instance = new GuiMailboxInfo();
    }
    
    public enum XPosition
    {
        LEFT, 
        RIGHT;
    }
    
    public enum YPosition
    {
        TOP, 
        BOTTOM;
    }
}
