// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.client.gui;

import net.minecraft.client.settings.KeyBinding;
import net.minecraft.client.settings.GameSettings;
import net.minecraftforge.client.GuiIngameForge;
import org.lwjgl.LWJGLException;
import de.teamlapen.lib.VampLib;
import org.lwjgl.input.Mouse;
import java.nio.IntBuffer;
import org.lwjgl.input.Cursor;
import org.lwjgl.BufferUtils;
import de.teamlapen.lib.lib.util.UtilLib;
import org.lwjgl.opengl.GL11;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public abstract class GuiPieMenu<T> extends GuiScreen
{
    private static final ResourceLocation backgroundTex;
    private static final ResourceLocation centerTex;
    private static final ResourceLocation WIDGETS;
    protected final ArrayList<T> elements;
    protected final int IS = 16;
    protected final float bgred;
    protected final float bgblue;
    protected final float bggreen;
    protected final float bgalpha;
    protected final String name;
    private final int BGS = 300;
    private final int RR = 60;
    private final int CS = 100;
    private final int textureWidth;
    private final int textureHeight;
    private int selectedElement;
    private int elementCount;
    private double radDiff;
    
    public GuiPieMenu(final int textureWidth, final int textureHeight, final long backgroundColor, final String name) {
        this.selectedElement = -1;
        this.field_146291_p = true;
        this.bgred = (backgroundColor >> 16 & 0xFFL) / 255.0f;
        this.bgblue = (backgroundColor >> 8 & 0xFFL) / 255.0f;
        this.bggreen = (backgroundColor & 0xFFL) / 255.0f;
        this.bgalpha = (backgroundColor >> 24 & 0xFFL) / 255.0f;
        this.name = name;
        this.elements = new ArrayList<T>();
        this.textureHeight = textureHeight;
        this.textureWidth = textureWidth;
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        final int cX = this.field_146294_l / 2;
        final int cY = this.field_146295_m / 2;
        final double radius = this.field_146295_m / 4;
        this.drawBackground((float)cX, (float)cY);
        final double mouseRad = this.updateMouse(mouseX, mouseY, cX, cY, radius / 2.0);
        final boolean center = (mouseX - cX) * (mouseX - cX) + (mouseY - cY) * (mouseY - cY) < radius / 4.0 * (radius / 4.0);
        if (center) {
            this.selectedElement = -1;
        }
        for (int i = 0; i < this.elementCount; ++i) {
            final T element = this.elements.get(i);
            final double rad = this.radDiff * i;
            boolean selected = false;
            if (!center && mouseRad > rad - this.radDiff / 2.0 && mouseRad < rad + this.radDiff / 2.0) {
                selected = true;
            }
            else if (!center && rad == 0.0 && mouseRad > 6.283185307179586 - this.radDiff / 2.0) {
                selected = true;
            }
            final int x = (int)(cX + Math.cos(rad) * radius) - 8;
            final int y = (int)(cY - Math.sin(rad) * radius) - 8;
            final float[] col = this.getColor(element);
            if (col != null) {
                GL11.glColor4f(col[0], col[1], col[2], 0.5f);
            }
            this.field_146297_k.func_110434_K().func_110577_a(GuiPieMenu.WIDGETS);
            this.func_73729_b(x - 2, y - 2, 1, 1, 20, 20);
            if (selected) {
                this.func_73729_b(x - 3, y - 3, 1, 23, 22, 22);
            }
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            if (selected) {
                this.selectedElement = i;
                this.drawSelectedCenter(cX, cY, rad);
            }
            this.field_146297_k.func_110434_K().func_110577_a(this.getIconLoc(element));
            UtilLib.drawTexturedModalRect(this.field_73735_i, x, y, this.getMinU(element), this.getMinV(element), 16, 16, this.textureWidth, this.textureHeight);
            this.afterIconDraw(element, x, y);
        }
        if (this.selectedElement == -1) {
            this.drawUnselectedCenter(cX, cY);
        }
        else {
            final String name = UtilLib.translate(this.getUnlocalizedName(this.elements.get(this.selectedElement)));
            final int tx = cX - this.field_146297_k.field_71466_p.func_78256_a(name) / 2;
            final int ty = this.field_146295_m / 7;
            this.field_146297_k.field_71466_p.func_175063_a(name, (float)tx, (float)ty, 16777215);
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
    
    public void func_73866_w_() {
        this.onGuiInit();
        this.elementCount = this.elements.size();
        this.radDiff = 6.283185307179586 / this.elementCount;
        try {
            Mouse.setNativeCursor(new Cursor(1, 1, 0, 0, 1, BufferUtils.createIntBuffer(1), (IntBuffer)null));
        }
        catch (final LWJGLException e) {
            VampLib.log.e("GuiPieMenu", "Failed to set empty cursor", e);
        }
        GuiIngameForge.renderCrosshairs = false;
    }
    
    public void func_146281_b() {
        GuiIngameForge.renderCrosshairs = true;
        try {
            Mouse.setNativeCursor((Cursor)null);
        }
        catch (final LWJGLException e) {
            VampLib.log.e("GuiPieMenu", "Could not reset cursor", e);
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.field_146297_k.field_71439_g.field_71158_b.func_78898_a();
        if (!GameSettings.func_100015_a(this.getMenuKeyBinding())) {
            if (this.selectedElement >= 0) {
                this.onElementSelected(this.elements.get(this.selectedElement));
            }
            this.field_146297_k.func_147108_a((GuiScreen)null);
        }
    }
    
    protected void afterIconDraw(final T element, final int x, final int y) {
    }
    
    protected void drawLine(final double x1, final double y1, final double x2, final double y2) {
        GL11.glPushMatrix();
        GL11.glDisable(3553);
        GL11.glColor4f(0.0f, 0.0f, 0.0f, 1.0f);
        GL11.glLineWidth(2.0f);
        GL11.glBegin(1);
        GL11.glVertex3d(x1, y1, (double)this.field_73735_i);
        GL11.glVertex3d(x2, y2, (double)this.field_73735_i);
        GL11.glEnd();
        GL11.glEnable(3553);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPopMatrix();
    }
    
    protected float[] getColor(final T s) {
        return null;
    }
    
    protected abstract ResourceLocation getIconLoc(final T p0);
    
    protected abstract KeyBinding getMenuKeyBinding();
    
    protected abstract int getMinU(final T p0);
    
    protected abstract int getMinV(final T p0);
    
    protected abstract String getUnlocalizedName(final T p0);
    
    protected void onElementSelected(final T id) {
    }
    
    protected abstract void onGuiInit();
    
    private void drawBackground(final float cX, final float cY) {
        final float scale = (this.field_146295_m / 2.0f + 16.0f + 16.0f) / 300.0f;
        GL11.glPushMatrix();
        GL11.glTranslatef(cX, cY, this.field_73735_i);
        GL11.glScalef(scale, scale, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiPieMenu.backgroundTex);
        GL11.glColor4f(this.bgred, this.bggreen, this.bgblue, this.bgalpha);
        GL11.glBegin(7);
        GL11.glTexCoord2f(1.0f, 1.0f);
        GL11.glVertex3f(150.0f, 150.0f, this.field_73735_i);
        GL11.glTexCoord2f(1.0f, 0.0f);
        GL11.glVertex3f(150.0f, -150.0f, this.field_73735_i);
        GL11.glTexCoord2f(0.0f, 0.0f);
        GL11.glVertex3f(-150.0f, -150.0f, this.field_73735_i);
        GL11.glTexCoord2f(0.0f, 1.0f);
        GL11.glVertex3f(-150.0f, 150.0f, this.field_73735_i);
        GL11.glEnd();
        if (this.elementCount > 1) {
            for (int i = 0; i < this.elementCount; ++i) {
                final double rad = i * this.radDiff + this.radDiff / 2.0;
                final double cos = Math.cos(rad);
                final double sin = Math.sin(rad);
                this.drawLine(cos * 60.0, sin * 60.0, cos * 300.0 / 2.0, sin * 300.0 / 2.0);
            }
        }
        GL11.glPopMatrix();
    }
    
    private void drawSelectedCenter(final double cX, final double cY, final double rad) {
        final double deg = Math.toDegrees(-rad);
        final float scale = this.field_146295_m / 4.0f / 100.0f;
        GL11.glPushMatrix();
        GL11.glTranslated(cX, cY, (double)this.field_73735_i);
        GL11.glScalef(scale, scale, 1.0f);
        GL11.glRotated(deg, 0.0, 0.0, 1.0);
        this.field_146297_k.func_110434_K().func_110577_a(GuiPieMenu.centerTex);
        GL11.glBegin(7);
        GL11.glTexCoord2f(0.5f, 1.0f);
        GL11.glVertex3d(50.0, 50.0, (double)this.field_73735_i);
        GL11.glTexCoord2f(0.5f, 0.0f);
        GL11.glVertex3d(50.0, -50.0, (double)this.field_73735_i);
        GL11.glTexCoord2f(0.0f, 0.0f);
        GL11.glVertex3d(-50.0, -50.0, (double)this.field_73735_i);
        GL11.glTexCoord2f(0.0f, 1.0f);
        GL11.glVertex3d(-50.0, 50.0, (double)this.field_73735_i);
        GL11.glEnd();
        GL11.glPopMatrix();
    }
    
    private void drawUnselectedCenter(final double cX, final double cY) {
        final float scale = this.field_146295_m / 4.0f / 100.0f;
        GL11.glPushMatrix();
        GL11.glTranslated(cX, cY, (double)this.field_73735_i);
        GL11.glScalef(scale, scale, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiPieMenu.centerTex);
        GL11.glBegin(7);
        GL11.glTexCoord2f(1.0f, 1.0f);
        GL11.glVertex3d(50.0, 50.0, (double)this.field_73735_i);
        GL11.glTexCoord2f(1.0f, 0.0f);
        GL11.glVertex3d(50.0, -50.0, (double)this.field_73735_i);
        GL11.glTexCoord2f(0.5f, 0.0f);
        GL11.glVertex3d(-50.0, -50.0, (double)this.field_73735_i);
        GL11.glTexCoord2f(0.5f, 1.0f);
        GL11.glVertex3d(-50.0, 50.0, (double)this.field_73735_i);
        GL11.glEnd();
        GL11.glPopMatrix();
    }
    
    private void setAbsoluteMouse(double x, double y) {
        x = x * this.field_146297_k.field_71443_c / this.field_146294_l;
        y = -(y + 1.0 - this.field_146295_m) * this.field_146297_k.field_71440_d / this.field_146295_m;
        Mouse.setCursorPosition((int)x, (int)y);
    }
    
    private double updateMouse(final int x, final int y, final int cX, final int cY, final double r) {
        final int dx = x - cX;
        final int dy = y - cY;
        final double rad = Math.atan2(dy, -dx) + 3.141592653589793;
        if (Math.abs(dx) > Math.abs(Math.cos(rad) * r) + 8.0 || Math.abs(dy) > Math.abs(Math.sin(rad) * r) + 8.0) {
            this.setAbsoluteMouse(dx / 1.5 + cX + 4.0, dy / 1.5 + cY);
        }
        return rad;
    }
    
    static {
        backgroundTex = new ResourceLocation("teamlapen-lib:textures/gui/pie_menu_bg.png");
        centerTex = new ResourceLocation("teamlapen-lib:textures/gui/pie_menu_center.png");
        WIDGETS = new ResourceLocation("textures/gui/widgets.png");
    }
}
