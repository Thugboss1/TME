// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui;

import net.ilexiconn.llibrary.client.util.ClientUtils;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.ilexiconn.llibrary.client.ClientEventHandler;
import net.ilexiconn.llibrary.client.ClientProxy;
import net.ilexiconn.llibrary.server.snackbar.Snackbar;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.Gui;

@SideOnly(Side.CLIENT)
public class SnackbarGUI extends Gui
{
    private Snackbar snackbar;
    private int maxAge;
    private int age;
    private float yOffset;
    
    public SnackbarGUI(final Snackbar snackbar) {
        this.yOffset = 20.0f;
        this.snackbar = snackbar;
        this.maxAge = ((snackbar.getDuration() > 0) ? snackbar.getDuration() : (ClientProxy.MINECRAFT.field_71466_p.func_78256_a(snackbar.getMessage()) * 3));
    }
    
    public void updateSnackbar() {
        ++this.age;
        if (this.age > this.maxAge) {
            ClientEventHandler.INSTANCE.setOpenSnackbar(null);
        }
    }
    
    public void drawSnackbar() {
        GlStateManager.func_179094_E();
        GL11.glTranslatef(0.0f, 0.0f, 500.0f);
        final ScaledResolution resolution = new ScaledResolution(Minecraft.func_71410_x());
        switch (this.snackbar.getPosition()) {
            case UP: {
                GlStateManager.func_179109_b(0.0f, -this.yOffset, 0.0f);
                Gui.func_73734_a(0, 20, resolution.func_78326_a(), 0, this.snackbar.getColor());
                ClientProxy.MINECRAFT.field_71466_p.func_78276_b(this.snackbar.getMessage(), 10, 6, -1);
                break;
            }
            case DOWN: {
                GlStateManager.func_179109_b(0.0f, this.yOffset, 0.0f);
                func_73734_a(0, resolution.func_78328_b() - 20, resolution.func_78326_a(), resolution.func_78328_b(), this.snackbar.getColor());
                ClientProxy.MINECRAFT.field_71466_p.func_78276_b(this.snackbar.getMessage(), 10, resolution.func_78328_b() - 14, -1);
                break;
            }
        }
        GlStateManager.func_179121_F();
        this.yOffset = ClientUtils.updateValue(this.yOffset, (this.age < this.maxAge - 61) ? 0.0f : 20.0f);
    }
}
