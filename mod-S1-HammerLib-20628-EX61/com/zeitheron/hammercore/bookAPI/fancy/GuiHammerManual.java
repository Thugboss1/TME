// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.bookAPI.fancy;

import org.lwjgl.input.Mouse;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.hammercore.utils.InventoryUtils;
import com.zeitheron.hammercore.client.utils.texture.def.ImagePuller;
import com.zeitheron.hammercore.client.utils.IImagePreprocessor;
import com.zeitheron.hammercore.utils.web.URLLocation;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import java.util.Arrays;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import net.minecraft.client.renderer.RenderHelper;
import org.lwjgl.opengl.GL11;
import com.zeitheron.hammercore.client.utils.texture.gui.theme.GuiTheme;
import net.minecraft.util.math.MathHelper;
import java.io.IOException;
import java.util.Iterator;
import java.util.Collection;
import java.util.Set;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.lib.zlib.tuple.TwoTuple;
import java.util.ArrayList;
import com.zeitheron.hammercore.lib.zlib.utils.IndexedMap;
import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class GuiHammerManual extends GuiScreen
{
    private int guiMapTop;
    private int guiMapLeft;
    private int guiMapBottom;
    private int guiMapRight;
    protected int paneWidth;
    protected int paneHeight;
    protected int mouseX;
    protected int mouseY;
    protected double field_74117_m;
    protected double field_74115_n;
    protected double guiMapX;
    protected double guiMapY;
    protected double field_74124_q;
    protected double field_74123_r;
    private int isMouseButtonDown;
    private GuiButton button;
    public final List<ManualEntry> entries;
    private FontRenderer galFontRenderer;
    private ManualEntry currentHighlight;
    private String player;
    long popuptime;
    String popupmessage;
    public String selectedCategory;
    public boolean showCategories;
    public static IndexedMap<Class<? extends GuiHammerManual>, String> lastCategory;
    public static ArrayList highlightedItem;
    public static IndexedMap<Class<? extends GuiHammerManual>, TwoTuple<Integer, Integer>> lastPos;
    
    public GuiHammerManual(final String onlyCategory) {
        this();
        this.selectedCategory = onlyCategory;
        this.showCategories = false;
    }
    
    public GuiHammerManual() {
        this.paneWidth = 256;
        this.paneHeight = 230;
        this.mouseX = 0;
        this.mouseY = 0;
        this.isMouseButtonDown = 0;
        this.entries = HammerManual.listEntries();
        this.currentHighlight = null;
        this.player = "";
        this.popuptime = 0L;
        this.popupmessage = "";
        this.selectedCategory = null;
        this.showCategories = true;
        final int lastX = (int)(GuiHammerManual.lastPos.containsKey(this.getClass()) ? GuiHammerManual.lastPos.get(this.getClass()).get1() : -5);
        final int lastY = (int)(GuiHammerManual.lastPos.containsKey(this.getClass()) ? GuiHammerManual.lastPos.get(this.getClass()).get2() : -6);
        this.selectedCategory = GuiHammerManual.lastCategory.get(this.getClass());
        final short var2 = 141;
        final short var3 = 141;
        final double field_74117_m = lastX * 24 - var2 / 2 - 12;
        this.field_74124_q = field_74117_m;
        this.guiMapX = field_74117_m;
        this.field_74117_m = field_74117_m;
        final double field_74115_n = lastY * 24 - var3 / 2;
        this.field_74123_r = field_74115_n;
        this.guiMapY = field_74115_n;
        this.field_74115_n = field_74115_n;
        this.player = Minecraft.func_71410_x().field_71439_g.func_70005_c_();
        this.updateManual();
        this.galFontRenderer = Minecraft.func_71410_x().field_71464_q;
    }
    
    public GuiHammerManual(final double x, final double y) {
        this.paneWidth = 256;
        this.paneHeight = 230;
        this.mouseX = 0;
        this.mouseY = 0;
        this.isMouseButtonDown = 0;
        this.entries = HammerManual.listEntries();
        this.currentHighlight = null;
        this.player = "";
        this.popuptime = 0L;
        this.popupmessage = "";
        this.selectedCategory = null;
        this.showCategories = true;
        this.field_74124_q = x;
        this.guiMapX = x;
        this.field_74117_m = x;
        this.field_74123_r = y;
        this.guiMapY = y;
        this.field_74115_n = y;
        this.player = Minecraft.func_71410_x().field_71439_g.func_70005_c_();
        this.updateManual();
        this.galFontRenderer = Minecraft.func_71410_x().field_71464_q;
    }
    
    public void updateManual() {
        if (this.field_146297_k == null) {
            this.field_146297_k = Minecraft.func_71410_x();
        }
        this.entries.clear();
        if (this.selectedCategory == null) {
            final Set<String> col = ManualCategories.manualCategories.keySet();
            this.selectedCategory = col.iterator().next();
        }
        final Collection<ManualEntry> col2 = ManualCategories.getCategory(this.selectedCategory).entries.values();
        for (final ManualEntry res : col2) {
            this.entries.add(res);
        }
        this.guiMapTop = ManualCategories.getCategory(this.selectedCategory).minDisplayColumn * 24 - 85;
        this.guiMapLeft = ManualCategories.getCategory(this.selectedCategory).minDisplayRow * 24 - 112;
        this.guiMapBottom = ManualCategories.getCategory(this.selectedCategory).maxDisplayColumn * 24 - 112;
        this.guiMapRight = ManualCategories.getCategory(this.selectedCategory).maxDisplayRow * 24 - 61;
    }
    
    public void func_146281_b() {
        final short var2 = 141;
        final short var3 = 141;
        final int lastX = (int)((this.guiMapX + var2 / 2.0 + 12.0) / 24.0);
        final int lastY = (int)((this.guiMapY + var3 / 2.0) / 24.0);
        GuiHammerManual.lastPos.put(this.getClass(), new TwoTuple<Integer, Integer>(lastX, lastY));
        GuiHammerManual.lastCategory.put(this.getClass(), this.selectedCategory);
        super.func_146281_b();
    }
    
    public void func_73866_w_() {
    }
    
    protected void func_73869_a(final char par1, final int par2) throws IOException {
        if (par2 == this.field_146297_k.field_71474_y.field_151445_Q.func_151463_i()) {
            GuiHammerManual.highlightedItem.clear();
            this.field_146297_k.func_147108_a((GuiScreen)null);
            this.field_146297_k.func_71381_h();
        }
        else {
            if (par2 == 1) {
                GuiHammerManual.highlightedItem.clear();
            }
            super.func_73869_a(par1, par2);
        }
    }
    
    public void func_73876_c() {
        this.field_74117_m = this.guiMapX;
        this.field_74115_n = this.guiMapY;
        final double var1 = this.field_74124_q - this.guiMapX;
        final double var2 = this.field_74123_r - this.guiMapY;
        if (var1 * var1 + var2 * var2 < 4.0) {
            this.guiMapX += var1;
            this.guiMapY += var2;
        }
        else {
            this.guiMapX += var1 * 0.85;
            this.guiMapY += var2 * 0.85;
        }
    }
    
    protected void renderManual(final int par1, final int par2, final float par3) {
        final float scale = MathHelper.func_76131_a(ManualScale.get(), 0.3f, 1.5f);
        final int sz = (int)(24.0f * scale);
        final int rgb = GuiTheme.CURRENT_THEME.bodyColor;
        final long t = System.nanoTime() / 50000000L;
        int var4 = MathHelper.func_76128_c(this.field_74117_m + (this.guiMapX - this.field_74117_m) * par3);
        int var5 = MathHelper.func_76128_c(this.field_74115_n + (this.guiMapY - this.field_74115_n) * par3);
        if (var4 < this.guiMapTop) {
            var4 = this.guiMapTop;
        }
        if (var5 < this.guiMapLeft) {
            var5 = this.guiMapLeft;
        }
        if (var4 > this.guiMapBottom) {
            var4 = this.guiMapBottom;
        }
        if (var5 > this.guiMapRight) {
            var5 = this.guiMapRight;
        }
        final int var6 = (this.field_146294_l - this.paneWidth) / 2;
        final int var7 = (this.field_146295_m - this.paneHeight) / 2;
        final int var8 = var6 + 16;
        final int var9 = var7 + 17;
        this.field_73735_i = 0.0f;
        GL11.glDepthFunc(518);
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0f, 0.0f, -200.0f);
        GL11.glEnable(3553);
        RenderHelper.func_74520_c();
        GL11.glDisable(2896);
        GL11.glEnable(32826);
        GL11.glEnable(2903);
        GL11.glPushMatrix();
        GL11.glScalef(2.0f, 2.0f, 1.0f);
        final int vx = (int)((var4 - this.guiMapTop) / (float)Math.abs(this.guiMapTop - this.guiMapBottom) * 288.0f);
        final int vy = (int)((var5 - this.guiMapLeft) / (float)Math.abs(this.guiMapLeft - this.guiMapRight) * 316.0f);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ManualCategories.getCategory(this.selectedCategory).background);
        RenderUtil.drawTexturedModalRect(var8 / 2.0, var9 / 2.0, vx / 2.0, vy / 2.0, 112.0, 98.0);
        GL11.glScalef(0.5f, 0.5f, 1.0f);
        GL11.glPopMatrix();
        GL11.glEnable(2929);
        GL11.glDepthFunc(515);
        GL11.glPushMatrix();
        for (int var10 = 0; var10 < this.entries.size(); ++var10) {
            final ManualEntry entry = this.entries.get(var10);
            if (entry.isVisibleTo((EntityPlayer)this.field_146297_k.field_71439_g)) {
                if (entry.parents != null && entry.parents.length > 0) {
                    for (int var11 = 0; var11 < entry.parents.length; ++var11) {
                        if (entry.parents[var11] != null && ManualCategories.getEntry(entry.parents[var11]).category.equals(this.selectedCategory)) {
                            final ManualEntry parent = ManualCategories.getEntry(entry.parents[var11]);
                            final int var12 = entry.displayColumn * sz - var4 + sz / 2 + var8;
                            final int var13 = entry.displayRow * sz - var5 + sz / 2 + var9;
                            final int var14 = parent.displayColumn * sz - var4 + sz / 2 + var8;
                            final int var15 = parent.displayRow * sz - var5 + sz / 2 + var9;
                            final boolean var16 = Math.sin(Minecraft.func_71386_F() % 600L / 600.0 * 3.141592653589793 * 2.0) <= 0.6 || true;
                            final int altcol = entry.getColor();
                            this.drawLine(var12, var13, var14, var15, 0.1f, 0.1f, 0.1f, ColorHelper.getRed(altcol), ColorHelper.getGreen(altcol), ColorHelper.getBlue(altcol), par3, false, 3);
                        }
                    }
                }
                if (entry.siblings != null && entry.siblings.length > 0) {
                    for (int var11 = 0; var11 < entry.siblings.length; ++var11) {
                        if (entry.siblings[var11] != null && ManualCategories.getEntry(entry.siblings[var11]).category.equals(this.selectedCategory)) {
                            final ManualEntry parent = ManualCategories.getEntry(entry.siblings[var11]);
                            if (parent.parents == null || (parent.parents != null && !Arrays.asList(parent.parents).contains(entry.key))) {
                                final int var12 = entry.displayColumn * sz - var4 + sz / 2 + var8;
                                final int var13 = entry.displayRow * sz - var5 + sz / 2 + var9;
                                final int var14 = parent.displayColumn * sz - var4 + sz / 2 + var8;
                                final int var15 = parent.displayRow * sz - var5 + sz / 2 + var9;
                                final int altcol2 = entry.getColor();
                                this.drawLine(var12, var13, var14, var15, 0.1f, 0.1f, 0.2f, ColorHelper.getRed(altcol2), ColorHelper.getGreen(altcol2), ColorHelper.getBlue(altcol2), par3, false, 3);
                            }
                        }
                    }
                }
            }
        }
        this.currentHighlight = null;
        final RenderItem var17 = Minecraft.func_71410_x().func_175599_af();
        GL11.glEnable(32826);
        GL11.glEnable(2903);
        final boolean renderWithColor = true;
        for (int var12 = 0; var12 < this.entries.size(); ++var12) {
            final ManualEntry entry2 = this.entries.get(var12);
            if (entry2.isVisibleTo((EntityPlayer)this.field_146297_k.field_71439_g)) {
                final int var14 = entry2.displayColumn * sz - var4;
                final int var15 = entry2.displayRow * sz - var5;
                if (var14 >= -24 * sz && var15 >= -24 * sz && var14 <= 224 && var15 <= 196) {
                    final int var11 = var8 + var14;
                    final int var18 = var9 + var15;
                    int col = entry2.getColor();
                    if (col == 16777215) {
                        col = rgb;
                    }
                    final float r = ColorHelper.getRed(col);
                    final float g = ColorHelper.getGreen(col);
                    final float b = ColorHelper.getBlue(col);
                    GL11.glColor4f(r, g, b, 1.0f);
                    UtilsFX.bindTexture("textures/gui/gui_manual.png");
                    GL11.glEnable(2884);
                    GL11.glEnable(3042);
                    GL11.glBlendFunc(770, 771);
                    GL11.glPushMatrix();
                    GL11.glTranslated(var11 - 1.5, var18 - 1.5, 0.5);
                    GL11.glScaled((double)scale, (double)scale, 1.0);
                    GL11.glTranslated(-0.5, -0.5, -0.5);
                    final ManualEntry.EnumEntryShape shape = entry2.getEntryShape();
                    GL11.glColor4f(r, g, b, 1.0f);
                    if (shape == ManualEntry.EnumEntryShape.ROUND) {
                        this.func_73729_b(0, 0, 54, 230, 26, 26);
                    }
                    else if (shape == ManualEntry.EnumEntryShape.HEX) {
                        this.func_73729_b(0, 0, 80, 230, 26, 26);
                    }
                    else {
                        this.func_73729_b(0, 0, 0, 230, 26, 26);
                    }
                    if (entry2.isSpecial()) {
                        this.func_73729_b(0, 0, 26, 230, 26, 26);
                    }
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                    GL11.glPopMatrix();
                    GL11.glDisable(3042);
                    if (GuiHammerManual.highlightedItem.contains(entry2.key)) {
                        GL11.glPushMatrix();
                        GL11.glEnable(3042);
                        GL11.glBlendFunc(770, 771);
                        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                        this.field_146297_k.field_71446_o.func_110577_a(UtilsFX.getMCParticleTexture());
                        final int var19 = (int)(t % 16L) * 16;
                        GL11.glTranslatef((float)(var11 - 5), (float)(var18 - 5), 0.0f);
                        RenderUtil.drawTexturedModalRect(0.0, 0.0, var19, 80.0, 16.0, 16.0, 0.0);
                        GL11.glDisable(3042);
                        GL11.glPopMatrix();
                    }
                    if (entry2.icon_item != null) {
                        GL11.glPushMatrix();
                        GL11.glTranslated(var11 - 1.5, var18 - 1.5, 0.5);
                        GL11.glScaled((double)scale, (double)scale, 1.0);
                        GL11.glTranslated(-0.5, -0.5, -0.5);
                        GL11.glTranslated(5.0, 5.0, 0.0);
                        GL11.glEnable(3042);
                        GL11.glBlendFunc(770, 771);
                        RenderHelper.func_74520_c();
                        GL11.glDisable(2896);
                        GL11.glEnable(32826);
                        GL11.glEnable(2903);
                        GL11.glEnable(2896);
                        if (entry2.icon_item instanceof URLLocation) {
                            final String url = ((URLLocation)entry2.icon_item).url;
                            if (!ImagePuller.bind(url, new IImagePreprocessor[0])) {
                                UtilsFX.bindTextureURL(url);
                            }
                            RenderUtil.drawFullTexturedModalRect(0.0, 0.0, 16.0, 16.0);
                        }
                        else {
                            var17.func_180450_b(InventoryUtils.cycleItemStack(entry2.icon_item), 0, 0);
                        }
                        GL11.glDisable(2896);
                        GL11.glDepthMask(true);
                        GL11.glEnable(2929);
                        GL11.glDisable(3042);
                        GL11.glPopMatrix();
                    }
                    else if (entry2.icon_resource != null) {
                        GL11.glPushMatrix();
                        GL11.glTranslated(var11 - 1.5, var18 - 1.5, 0.5);
                        GL11.glScaled((double)scale, (double)scale, 1.0);
                        GL11.glTranslated(-0.5, -0.5, -0.5);
                        GL11.glTranslated(5.0, 5.0, 0.0);
                        GL11.glEnable(3042);
                        GL11.glBlendFunc(770, 771);
                        this.field_146297_k.field_71446_o.func_110577_a(entry2.icon_resource);
                        if (!renderWithColor) {
                            GL11.glColor4f(0.2f, 0.2f, 0.2f, 1.0f);
                        }
                        UtilsFX.drawTexturedQuadFull(0, 0, this.field_73735_i);
                        GL11.glPopMatrix();
                    }
                    if (par1 >= var8 && par2 >= var9 && par1 < var8 + 224 && par2 < var9 + 196 && par1 >= var11 && par1 <= var11 + sz && par2 >= var18 && par2 <= var18 + sz) {
                        this.currentHighlight = entry2;
                    }
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    RenderHelper.func_74520_c();
                }
            }
        }
        GL11.glPopMatrix();
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        int var20 = 0;
        boolean var21 = false;
        if (this.showCategories) {
            final Set<String> catSet = ManualCategories.manualCategories.keySet();
            for (final String cat : catSet) {
                final ManualCategory fr = ManualCategories.getCategory(cat);
                if (fr.isVisibleTo((EntityPlayer)this.field_146297_k.field_71439_g)) {
                    GL11.glPushMatrix();
                    if (var20 == 9) {
                        var20 = 0;
                        var21 = true;
                    }
                    final int var22 = var21 ? 264 : 0;
                    byte primary = 0;
                    int warp = var21 ? 14 : 0;
                    if (!this.selectedCategory.equals(cat)) {
                        primary = 24;
                        warp = (var21 ? 6 : 8);
                    }
                    UtilsFX.bindTexture("textures/gui/gui_manual.png");
                    GL11.glColor4f(ColorHelper.getRed(rgb), ColorHelper.getGreen(rgb), ColorHelper.getBlue(rgb), 1.0f);
                    if (var21) {
                        this.drawTexturedModalRectReversed(var6 + var22 - 8, var7 + 2 + var20 * 24, 176 + primary, 232, 24, 24);
                    }
                    else {
                        this.func_73729_b(var6 - 24 + var22, var7 + 2 + var20 * 24, 152 + primary, 232, 24, 24);
                    }
                    if (GuiHammerManual.highlightedItem.contains(cat)) {
                        GL11.glPushMatrix();
                        this.field_146297_k.field_71446_o.func_110577_a(UtilsFX.getMCParticleTexture());
                        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                        final int ws = (int)(16L * (t % 16L));
                        RenderUtil.drawTexturedModalRect(var6 - 27 + warp + var22, var7 - 2 + var20 * 24, ws, 80.0, 16.0, 16.0, -90.0);
                        GL11.glPopMatrix();
                    }
                    GL11.glPushMatrix();
                    this.field_146297_k.field_71446_o.func_110577_a(fr.icon);
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                    UtilsFX.drawTexturedQuadFull(var6 - 19 + warp + var22, var7 + 6 + var20 * 24, -80.0);
                    GL11.glPopMatrix();
                    if (!this.selectedCategory.equals(cat)) {
                        UtilsFX.bindTexture("textures/gui/gui_manual.png");
                        GL11.glColor4f(ColorHelper.getRed(rgb), ColorHelper.getGreen(rgb), ColorHelper.getBlue(rgb), 1.0f);
                        if (var21) {
                            this.drawTexturedModalRectReversed(var6 + var22 - 8, var7 + 2 + var20 * 24, 224, 232, 24, 24);
                        }
                        else {
                            this.func_73729_b(var6 - 24 + var22, var7 + 2 + var20 * 24, 200, 232, 24, 24);
                        }
                    }
                    GL11.glPopMatrix();
                    ++var20;
                }
            }
        }
        UtilsFX.bindTexture("textures/gui/gui_manual.png");
        GL11.glColor4f(ColorHelper.getRed(rgb), ColorHelper.getGreen(rgb), ColorHelper.getBlue(rgb), 1.0f);
        this.func_73729_b(var6, var7, 0, 0, this.paneWidth, this.paneHeight);
        GL11.glPopMatrix();
        this.field_73735_i = 0.0f;
        GL11.glDepthFunc(515);
        GL11.glDisable(2929);
        GL11.glEnable(3553);
        super.func_73863_a(par1, par2, par3);
        if (this.currentHighlight != null) {
            final String var23 = this.currentHighlight.getName();
            final int var14 = par1 + 12;
            final int var15 = par2 - 12;
            final int var24 = 4;
            final FontRenderer var25 = this.field_146289_q;
            final int var11 = Math.max(var25.func_78256_a(var23), var25.func_78256_a(this.currentHighlight.getText()) * 1);
            final int var18 = var25.func_78267_b(var23, var11) + 5;
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            this.func_73733_a(var14 - 3, var15 - 3, var14 + var11 + 3, var15 + var18 + 6 + var24, -1073741824, -1073741824);
            GL11.glPushMatrix();
            GL11.glTranslated((double)(var14 + 1), (double)(var15 + var18 - 3), 0.0);
            GL11.glRotated(-90.0, 0.0, 0.0, 1.0);
            RenderUtil.drawGradientRect(0.0, 0.0, 1.0, (var11 - 1) / 2, 0, 0xFF000000 | this.currentHighlight.getColor());
            RenderUtil.drawGradientRect(0.0, (var11 - 1) / 2, 1.0, (var11 - 1) / 2, 0xFF000000 | this.currentHighlight.getColor(), 0);
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            GL11.glTranslatef((float)var14, (float)(var15 + var18 - 1), 0.0f);
            var25.func_175063_a(this.currentHighlight.getText(), 0.0f, 0.0f, -7302913);
            GL11.glPopMatrix();
            var25.func_175063_a(var23, (float)var14, (float)var15, this.currentHighlight.isSpecial() ? -128 : -1);
        }
        GL11.glEnable(2929);
        GL11.glEnable(2896);
        RenderHelper.func_74518_a();
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    protected void func_73864_a(final int par1, final int par2, final int par3) throws IOException {
        this.popuptime = System.currentTimeMillis() - 1L;
        if (this.currentHighlight != null) {
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
            this.field_146297_k.func_147108_a((GuiScreen)new GuiManualRecipe(this.currentHighlight, 0, this.guiMapX, this.guiMapY));
        }
        else if (this.showCategories) {
            final int var4 = (this.field_146294_l - this.paneWidth) / 2;
            final int var5 = (this.field_146295_m - this.paneHeight) / 2 + 2;
            final Set cats = ManualCategories.manualCategories.keySet();
            int count = 0;
            boolean swop = false;
            for (final Object obj : cats) {
                final ManualCategory rcl = ManualCategories.getCategory((String)obj);
                if (rcl.isVisibleTo((EntityPlayer)this.field_146297_k.field_71439_g)) {
                    if (count == 9) {
                        count = 0;
                        swop = true;
                    }
                    final int mposx = par1 - (var4 - 24 + (swop ? 280 : 0));
                    final int mposy = par2 - (var5 + count * 24);
                    if (mposx >= 0 && mposx < 24 && mposy >= 0 && mposy < 24) {
                        this.selectedCategory = (String)obj;
                        this.updateManual();
                        this.playButtonClick();
                        ManualScale.set(1.0f);
                        break;
                    }
                    ++count;
                }
            }
        }
        super.func_73864_a(par1, par2, par3);
    }
    
    public void drawTexturedModalRectReversed(final int par1, final int par2, final int par3, final int par4, final int par5, final int par6) {
        final float f = 0.00390625f;
        final float f2 = 0.00390625f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder b = tessellator.func_178180_c();
        b.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        b.func_181662_b((double)(par1 + 0), (double)(par2 + par6), (double)this.field_73735_i).func_187315_a((double)((par3 + 0) * f), (double)((par4 + par6) * f2)).func_181675_d();
        b.func_181662_b((double)(par1 + par5), (double)(par2 + par6), (double)this.field_73735_i).func_187315_a((double)((par3 - par5) * f), (double)((par4 + par6) * f2)).func_181675_d();
        b.func_181662_b((double)(par1 + par5), (double)(par2 + 0), (double)this.field_73735_i).func_187315_a((double)((par3 - par5) * f), (double)((par4 + 0) * f2)).func_181675_d();
        b.func_181662_b((double)(par1 + 0), (double)(par2 + 0), (double)this.field_73735_i).func_187315_a((double)((par3 + 0) * f), (double)((par4 + 0) * f2)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    private void playButtonClick() {
        this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
    }
    
    private void drawLine(final int x, final int y, final int x2, final int y2, final float r, final float g, final float b, final float rLn, final float gLn, final float bLn, final float te, final boolean wiggle, final int maxAlts) {
        final float count = Minecraft.func_71410_x().field_71439_g.field_70173_aa + te;
        final double milli = System.currentTimeMillis() + te * 50.0f;
        final Tessellator var12 = Tessellator.func_178181_a();
        GL11.glPushMatrix();
        GL11.glAlphaFunc(516, 0.003921569f);
        GL11.glDisable(3553);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        final double d3 = x - x2;
        final double d4 = y - y2;
        final float dist = MathHelper.func_76133_a(d3 * d3 + d4 * d4);
        final int inc = (int)(dist / 2.0f);
        float dx = (float)(d3 / inc);
        float dy = (float)(d4 / inc);
        if (Math.abs(d3) > Math.abs(d4)) {
            dx *= 2.0f;
        }
        else {
            dy *= 2.0f;
        }
        GL11.glLineWidth(3.0f);
        GL11.glEnable(2848);
        GL11.glHint(3154, 4354);
        final BufferBuilder bb = var12.func_178180_c();
        bb.func_181668_a(3, DefaultVertexFormats.field_181706_f);
        final double sine = Math.sin(milli % 10000.0 / 1000.0) + 1.0;
        for (int a = 0; a <= inc; ++a) {
            int leftover = (int)(a + count * 1.1f) % (inc / maxAlts);
            leftover -= (int)Math.abs(sine);
            final boolean alt = maxAlts > 0 && inc != 0 && Math.abs(leftover) < inc / maxAlts / 4;
            float r2 = r;
            float g2 = g;
            float b2 = b;
            float mx = 0.0f;
            float my = 0.0f;
            float op = 0.6f;
            final float scale = ManualScale.get();
            if (wiggle) {
                final float phase = a / (float)inc;
                mx = MathHelper.func_76126_a((count + a) / 7.0f) * 5.0f * scale * (1.0f - phase);
                my = MathHelper.func_76126_a((count + a) / 5.0f) * 5.0f * scale * (1.0f - phase);
                r2 = r * (1.0f - phase);
                g2 = g * (1.0f - phase);
                b2 = b * (1.0f - phase);
                op *= phase;
            }
            final float x3 = x - dx * a + mx;
            final float y3 = y - dy * a + my;
            final float r3 = alt ? rLn : r2;
            final float g3 = alt ? gLn : g2;
            final float b3 = alt ? bLn : b2;
            bb.func_181662_b((double)x3, (double)y3, 0.0).func_181666_a(r3, g3, b3, op).func_181675_d();
            if (Math.abs(d3) > Math.abs(d4)) {
                dx *= 1.0f - 1.0f / (inc * 3.0f / 2.0f);
            }
            else {
                dy *= 1.0f - 1.0f / (inc * 3.0f / 2.0f);
            }
        }
        var12.func_78381_a();
        GL11.glBlendFunc(770, 771);
        GL11.glDisable(2848);
        GL11.glDisable(3042);
        GL11.glDisable(32826);
        GL11.glEnable(3553);
        GL11.glAlphaFunc(516, 0.1f);
        GL11.glPopMatrix();
    }
    
    public void func_73863_a(final int mx, final int my, final float par3) {
        final float scale = MathHelper.func_76131_a(ManualScale.get(), 0.3f, 1.5f);
        final int var4 = (this.field_146294_l - this.paneWidth) / 2;
        final int var5 = (this.field_146295_m - this.paneHeight) / 2;
        if (Mouse.isButtonDown(0)) {
            final int var6 = var4 + 8;
            final int var7 = var5 + 17;
            if ((this.isMouseButtonDown == 0 || this.isMouseButtonDown == 1) && mx >= var6 && mx < var6 + 224 && my >= var7 && my < var7 + 196) {
                if (this.isMouseButtonDown == 0) {
                    this.isMouseButtonDown = 1;
                }
                else {
                    this.guiMapX -= (mx - this.mouseX) * (double)scale;
                    this.guiMapY -= (my - this.mouseY) * (double)scale;
                    final double guiMapX = this.guiMapX;
                    this.field_74117_m = guiMapX;
                    this.field_74124_q = guiMapX;
                    final double guiMapY = this.guiMapY;
                    this.field_74115_n = guiMapY;
                    this.field_74123_r = guiMapY;
                }
                this.mouseX = mx;
                this.mouseY = my;
            }
            if (this.field_74124_q < this.guiMapTop) {
                this.field_74124_q = this.guiMapTop;
            }
            if (this.field_74123_r < this.guiMapLeft) {
                this.field_74123_r = this.guiMapLeft;
            }
            if (this.field_74124_q > this.guiMapBottom) {
                this.field_74124_q = this.guiMapBottom;
            }
            if (this.field_74123_r > this.guiMapRight) {
                this.field_74123_r = this.guiMapRight;
            }
        }
        else {
            this.isMouseButtonDown = 0;
        }
        final int dw = Mouse.getDWheel();
        if (dw != 0) {
            final float ns = scale + dw / 720.0f;
            ManualScale.set(MathHelper.func_76131_a(ns, 0.3f, 1.5f));
        }
        this.func_146276_q_();
        GlStateManager.func_179147_l();
        this.renderManual(mx, my, par3);
        if (this.popuptime > System.currentTimeMillis()) {
            final int xq = var4 + 128;
            final int yq = var5 + 128;
            final int var8 = this.field_146289_q.func_78267_b(this.popupmessage, 150) / 2;
            this.func_73733_a(xq - 78, yq - var8 - 3, xq + 78, yq + var8 + 3, -1073741824, -1073741824);
            this.field_146289_q.func_78279_b(this.popupmessage, xq - 75, yq - var8, 150, -7302913);
        }
        if (this.showCategories) {
            final Set<String> cats = ManualCategories.manualCategories.keySet();
            int count = 0;
            boolean swop = false;
            for (final String obj : cats) {
                if (count == 9) {
                    count = 0;
                    swop = true;
                }
                final ManualCategory rcl = ManualCategories.getCategory(obj);
                if (!rcl.isVisibleTo((EntityPlayer)this.field_146297_k.field_71439_g)) {
                    continue;
                }
                final int mposx = mx - (var4 - 24 + (swop ? 280 : 0));
                final int mposy = my - (var5 + 2 + count * 24);
                if (mposx >= 0 && mposx < 24 && mposy >= 0 && mposy < 24) {
                    UtilsFX.drawCustomTooltip(this, this.field_146296_j, this.field_146289_q, Arrays.asList(ManualCategories.getCategoryName(obj)), mx, (my - 16 < 0) ? (my - (my - 16)) : my, 15);
                }
                ++count;
            }
        }
        final String cat = ManualCategories.getCategoryName(this.selectedCategory);
        this.field_146289_q.func_175063_a(cat, (float)(var4 + (this.paneWidth - this.field_146289_q.func_78256_a(cat)) / 2), (float)(var5 + 5), GuiTheme.CURRENT_THEME.textColor);
    }
    
    static {
        GuiHammerManual.lastCategory = new IndexedMap<Class<? extends GuiHammerManual>, String>();
        GuiHammerManual.highlightedItem = new ArrayList();
        GuiHammerManual.lastPos = new IndexedMap<Class<? extends GuiHammerManual>, TwoTuple<Integer, Integer>>();
    }
}
