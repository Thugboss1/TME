// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.bookAPI.fancy;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import java.util.Iterator;
import java.io.Serializable;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import com.zeitheron.hammercore.utils.web.URLLocation;
import net.minecraft.client.gui.Gui;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.IRecipe;
import com.zeitheron.hammercore.utils.InterItemStack;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import com.zeitheron.hammercore.utils.ItemStackUtil;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.opengl.GL11;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import com.zeitheron.hammercore.client.utils.texture.gui.theme.GuiTheme;
import org.lwjgl.input.Mouse;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import java.util.Arrays;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.gui.GuiButton;
import java.util.LinkedList;
import net.minecraft.client.renderer.RenderItem;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public class GuiManualRecipe extends GuiScreen implements HCFontRenderer.ITooltipContext
{
    public static RenderItem itemRenderer;
    public static LinkedList<Object[]> history;
    public int paneWidth;
    public int paneHeight;
    public double guiMapX;
    public double guiMapY;
    public int mouseX;
    public int mouseY;
    public GuiButton button;
    public ManualEntry entry;
    public ManualPage[] pages;
    public int page;
    public int maxPages;
    public HCFontRenderer fr;
    public static ConcurrentHashMap<Integer, ItemStack> cache;
    String tex1;
    String tex2;
    String tex3;
    public Object[] tooltip;
    public long lastCycle;
    public ArrayList<List> reference;
    public int cycle;
    public int mx;
    public int my;
    int sx;
    int sy;
    
    public static synchronized void putToCache(final int key, final ItemStack stack) {
        GuiManualRecipe.cache.put(key, stack);
    }
    
    public static synchronized ItemStack getFromCache(final int key) {
        return GuiManualRecipe.cache.get(key);
    }
    
    public GuiManualRecipe(final ManualEntry entry, int page, final double x, final double y) {
        this.paneWidth = 256;
        this.paneHeight = 181;
        this.mouseX = 0;
        this.mouseY = 0;
        this.pages = null;
        this.page = 0;
        this.maxPages = 0;
        this.fr = null;
        this.tex1 = "textures/gui/gui_manual_page.png";
        this.tex2 = "textures/gui/gui_manual_overlay.png";
        this.tex3 = "textures/misc/infuser_symbol.png";
        this.tooltip = null;
        this.lastCycle = 0L;
        this.reference = new ArrayList<List>();
        this.cycle = -1;
        this.entry = entry;
        this.guiMapX = x;
        this.guiMapY = y;
        this.field_146297_k = Minecraft.func_71410_x();
        this.fr = new HCFontRenderer(this.field_146297_k.field_71474_y, HCFontRenderer.FONT_NORMAL, this.field_146297_k.field_71446_o, true);
        if (page % 2 == 1) {
            --page;
        }
        this.page = page;
    }
    
    public void func_73866_w_() {
        this.pages = this.entry.getPagesWrapped(this.fr, 139, (int)(this.paneHeight * 1.3f - 30.0f));
        this.maxPages = this.pages.length;
    }
    
    protected void func_73869_a(final char par1, final int par2) throws IOException {
        if (par2 == this.field_146297_k.field_71474_y.field_151445_Q.func_151463_i() || par2 == 1) {
            GuiManualRecipe.history.clear();
            this.field_146297_k.func_147108_a((GuiScreen)new GuiHammerManual(this.guiMapX, this.guiMapY));
        }
        else {
            super.func_73869_a(par1, par2);
        }
    }
    
    public void func_73863_a(final int par1, final int par2, final float par3) {
        this.mx = par1;
        this.my = par2;
        try {
            this.func_146276_q_();
            GlStateManager.func_179147_l();
            this.renderManualPage(par1, par2, par3);
            final int sw = (this.field_146294_l - this.paneWidth) / 2;
            final int sh = (this.field_146295_m - this.paneHeight) / 2;
            if (!GuiManualRecipe.history.isEmpty()) {
                final int mx = par1 - (sw + 118);
                final int my = par2 - (sh + 189);
                if (mx >= 0 && my >= 0 && mx < 20 && my < 12) {
                    UtilsFX.drawCustomTooltip(this, GuiManualRecipe.itemRenderer, this.field_146289_q, Arrays.asList(I18n.func_135052_a("recipe.hammercore:return", new Object[0])), par1 - 4, par2, 15);
                }
            }
        }
        catch (final Throwable err) {
            err.printStackTrace();
        }
    }
    
    protected void renderManualPage(final int mouseX, final int mouseY, final float partialTime) {
        Mouse.getDWheel();
        this.sx = 0;
        this.sy = 0;
        final int sw = (this.field_146294_l - this.paneWidth) / 2;
        final int sh = (this.field_146295_m - this.paneHeight) / 2;
        final float var10 = (this.field_146294_l - this.paneWidth * 1.3f) / 2.0f;
        final float var11 = (this.field_146295_m - this.paneHeight * 1.3f) / 2.0f;
        final int rgb = GuiTheme.CURRENT_THEME.bodyColor;
        GL11.glColor4f(ColorHelper.getRed(rgb), ColorHelper.getGreen(rgb), ColorHelper.getBlue(rgb), 1.0f);
        UtilsFX.bindTexture(this.tex1);
        GL11.glPushMatrix();
        GL11.glTranslatef(var10, var11, 0.0f);
        GL11.glEnable(3042);
        GL11.glScalef(1.3f, 1.3f, 1.0f);
        this.func_73729_b(0, 0, 0, 0, this.paneWidth, this.paneHeight);
        GL11.glPopMatrix();
        this.reference.clear();
        this.tooltip = null;
        int current = 0;
        this.sx += (int)var10;
        this.sy += (int)var11;
        for (int a = 0; a < this.pages.length; ++a) {
            if ((current == this.page || current == this.page + 1) && current < this.maxPages) {
                this.drawPage(this.pages[a], current % 2, sw, sh, mouseX, mouseY);
            }
            if (++current > this.page + 1) {
                break;
            }
        }
        if (this.tooltip != null) {
            UtilsFX.drawCustomTooltip(this, GuiManualRecipe.itemRenderer, this.field_146289_q, (List<String>)this.tooltip[0], (int)this.tooltip[1], (int)this.tooltip[2], (int)this.tooltip[3]);
        }
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179147_l();
        UtilsFX.bindTexture(this.tex1);
        final int mx1 = mouseX - (sw + 261);
        final int my1 = mouseY - (sh + 189);
        final int mx2 = mouseX - (sw - 17);
        final int my2 = mouseY - (sh + 189);
        final float bob = MathHelper.func_76126_a(this.field_146297_k.field_71439_g.field_70173_aa / 3.0f) * 0.2f + 0.1f;
        GL11.glColor4f(0.75f, 0.75f, 0.75f, 1.0f);
        if (!GuiManualRecipe.history.isEmpty()) {
            GL11.glEnable(3042);
            this.drawTexturedModalRectScaled(sw + 118, sh + 189, 38, 202, 20, 12, bob);
        }
        if (this.page > 0) {
            GL11.glEnable(3042);
            this.drawTexturedModalRectScaled(sw - 16, sh + 190, 0, 184, 12, 8, bob);
        }
        if (this.page < this.maxPages - 2) {
            GL11.glEnable(3042);
            this.drawTexturedModalRectScaled(sw + 262, sh + 190, 12, 184, 12, 8, bob);
        }
    }
    
    public void drawCustomTooltip(final List var4, final int par2, final int par3, final int subTipColor) {
        this.tooltip = new Object[] { var4, par2, par3, subTipColor };
    }
    
    public void drawPage(final ManualPage pageParm, final int side, final int x, int y, final int mx, final int my) {
        GL11.glPushAttrib(1048575);
        if (this.lastCycle < System.currentTimeMillis()) {
            ++this.cycle;
            this.lastCycle = System.currentTimeMillis() + 1000L;
        }
        if (this.page == 0 && side == 0) {
            this.func_73729_b(x + 4, y - 13, 24, 184, 96, 4);
            this.func_73729_b(x + 4, y + 4, 24, 184, 96, 4);
            final int offset = this.field_146289_q.func_78256_a(this.entry.getName());
            if (offset <= 130) {
                this.field_146289_q.func_78276_b(this.entry.getName(), x + 52 - offset / 2, y - 6, GuiTheme.CURRENT_THEME.textColor);
            }
            else {
                final float vv = 130.0f / offset;
                GL11.glPushMatrix();
                GL11.glTranslatef(x + 52 - offset / 2 * vv, y - 6.0f * vv, 0.0f);
                GL11.glScalef(vv, vv, vv);
                this.field_146289_q.func_78276_b(this.entry.getName(), 0, 0, GuiTheme.CURRENT_THEME.textColor);
                GL11.glPopMatrix();
            }
            y += 25;
        }
        GlStateManager.func_179147_l();
        if (pageParm.type == ManualPage.PageType.TEXT || pageParm.type == ManualPage.PageType.TEXT_CONCEALED) {
            this.drawTextPage(side, x, y - 10, pageParm.getTranslatedText());
        }
        else if (pageParm.type == ManualPage.PageType.NORMAL_CRAFTING) {
            this.drawCraftingPage(side, x - 4, y - 8, mx, my, pageParm);
        }
        else if (pageParm.type == ManualPage.PageType.SMELTING) {
            this.drawSmeltingPage(side, x - 4, y - 8, mx, my, pageParm);
        }
        else if (pageParm.type == ManualPage.PageType.COMPOUND_CRAFTING) {
            this.drawCompoundCraftingPage(side, x - 4, y - 8, mx, my, pageParm);
        }
        else if (pageParm.type.getRender() != null) {
            pageParm.type.getRender().render(pageParm, side, x - 4, y - 8, mx, my, this);
        }
        GL11.glAlphaFunc(516, 0.1f);
        GL11.glPopAttrib();
    }
    
    public void drawCompoundCraftingPage(final int side, final int x, final int y, final int mx, final int my, final ManualPage page) {
        final List r = (List)page.getRecipe();
        if (r != null) {
            final int dx = r.get(0);
            final int dy = r.get(1);
            final int dz = r.get(2);
            final int xoff = 64 - (dx * 16 + dz * 16) / 2;
            final int yoff = -dy * 25;
            final List items = r.get(3);
            GL11.glPushMatrix();
            final int start = side * 152;
            final String text = I18n.func_135052_a("recipe.hammercore:type.construct", new Object[0]);
            final int offset = this.field_146289_q.func_78256_a(text);
            this.field_146289_q.func_78276_b(text, x + start + 56 - offset / 2, y, 5263440);
            final int mposx = mx;
            final int mposy = my;
            UtilsFX.bindTexture(this.tex2);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            GL11.glDisable(2896);
            GL11.glPushMatrix();
            float sz = 0.0f;
            if (dy > 3) {
                sz = (dy - 3) * 0.2f;
                GL11.glTranslatef(x + start + xoff * (1.0f + sz), y + 108 + yoff * (1.0f - sz), 0.0f);
                GL11.glScalef(1.0f - sz, 1.0f - sz, 1.0f - sz);
            }
            else {
                GL11.glTranslatef((float)(x + start + xoff), (float)(y + 108 + yoff), 0.0f);
            }
            GL11.glPushMatrix();
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 0.5f);
            GL11.glEnable(3042);
            GL11.glTranslatef((float)(-8 - xoff), (float)(-119 + Math.max(3 - dx, 3 - dz) * 8 + dx * 4 + dz * 4 + dy * 50), 0.0f);
            GL11.glScalef(2.0f, 2.0f, 1.0f);
            this.func_73729_b(0, 0, 0, 72, 64, 44);
            GL11.glPopMatrix();
            int count = 0;
            GlStateManager.func_179140_f();
            for (int j = 0; j < dy; ++j) {
                for (int k = dz - 1; k >= 0; --k) {
                    for (int i = dx - 1; i >= 0; --i) {
                        final int px = i * 16 + k * 16;
                        final int py = -i * 8 + k * 8 + j * 50;
                        GL11.glPushMatrix();
                        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                        RenderHelper.func_74520_c();
                        GL11.glEnable(2884);
                        GL11.glTranslatef(0.0f, 0.0f, (float)(60 - j * 10));
                        if (items.get(count) != null) {
                            GuiManualRecipe.itemRenderer.func_180450_b(ItemStackUtil.cycleItemStack(items.get(count)), px, py);
                        }
                        RenderHelper.func_74520_c();
                        GL11.glPopMatrix();
                        ++count;
                    }
                }
            }
            GL11.glEnable(2896);
            GL11.glPopMatrix();
            count = 0;
            for (int j = 0; j < dy; ++j) {
                for (int k = dz - 1; k >= 0; --k) {
                    for (int i = dx - 1; i >= 0; --i) {
                        final int px = (int)(x + start + xoff * (1.0f + sz) + i * 16 * (1.0f - sz) + k * 16 * (1.0f - sz));
                        final int py = (int)(y + 108 + yoff * (1.0f - sz) - i * 8 * (1.0f - sz) + k * 8 * (1.0f - sz) + j * 50 * (1.0f - sz));
                        if (items.get(count) != null && mposx >= px && mposy >= py && mposx < px + 16.0f * (1.0f - sz) && mposy < py + 16.0f * (1.0f - sz)) {
                            final ItemStack stack = ItemStackUtil.cycleItemStack(items.get(count));
                            final List addtext = stack.func_82840_a((EntityPlayer)this.field_146297_k.field_71439_g, (ITooltipFlag)(this.field_146297_k.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
                            final Object[] ref = this.findRecipeReference(stack);
                            if (ref != null && (!this.entry.key.equals(ref[0]) || (side % 2 == 0 && (int)ref[1] != this.page) || (side % 2 == 1 && (int)ref[1] != this.page))) {
                                addtext.add("§8§o" + I18n.func_135052_a("recipe.hammercore:clickthrough", new Object[0]));
                                this.reference.add(Arrays.asList(mx, my, ref[0], ref[1]));
                            }
                            this.drawCustomTooltip(addtext, mx, my, 11);
                        }
                        ++count;
                    }
                }
            }
            GL11.glPopMatrix();
        }
    }
    
    public void drawCraftingPage(final int side, final int x, final int y, final int mx, final int my, final ManualPage pageParm) {
        IRecipe recipe = null;
        Object tr = null;
        final Object r = pageParm.getRecipe();
        if (r instanceof Object[]) {
            try {
                tr = ((Object[])r)[this.cycle];
            }
            catch (final Exception e) {
                this.cycle = 0;
                tr = ((Object[])r)[this.cycle];
            }
        }
        else {
            tr = r;
        }
        if (tr instanceof ShapedRecipes) {
            recipe = (IRecipe)tr;
        }
        else if (tr instanceof ShapelessRecipes) {
            recipe = (IRecipe)tr;
        }
        else if (tr instanceof ShapedOreRecipe) {
            recipe = (IRecipe)tr;
        }
        else if (tr instanceof ShapelessOreRecipe) {
            recipe = (IRecipe)tr;
        }
        if (recipe == null) {
            return;
        }
        GL11.glPushMatrix();
        final int start = side * 152;
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glTranslatef((float)(x + start), (float)y, 0.0f);
        GL11.glScalef(2.0f, 2.0f, 1.0f);
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        UtilsFX.bindTexture(this.tex2);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73729_b(2, 32, 60, 15, 52, 52);
        this.func_73729_b(20, 12, 20, 3, 16, 16);
        GL11.glPopMatrix();
        final int mposx = mx;
        final int mposy = my;
        GL11.glPushMatrix();
        GL11.glTranslated(0.0, 0.0, 100.0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        RenderHelper.func_74520_c();
        GL11.glEnable(2884);
        GuiManualRecipe.itemRenderer.func_180450_b(ItemStackUtil.cycleItemStack(recipe.func_77571_b()), x + 48 + start, y + 32);
        GuiManualRecipe.itemRenderer.func_180453_a(this.field_146297_k.field_71466_p, ItemStackUtil.cycleItemStack(recipe.func_77571_b()), x + 48 + start, y + 32, (String)null);
        RenderHelper.func_74520_c();
        GL11.glEnable(2896);
        GL11.glPopMatrix();
        if (mposx >= x + 48 + start && mposy >= y + 32 && mposx < x + 48 + start + 16 && mposy < y + 32 + 16) {
            this.drawCustomTooltip(ItemStackUtil.cycleItemStack(recipe.func_77571_b()).func_82840_a((EntityPlayer)this.field_146297_k.field_71439_g, (ITooltipFlag)(this.field_146297_k.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL)), mx, my, 11);
        }
        NonNullList<Ingredient> items = (NonNullList<Ingredient>)recipe.func_192400_c();
        if (recipe != null && (recipe instanceof ShapedRecipes || recipe instanceof ShapedOreRecipe)) {
            final String text = I18n.func_135052_a("recipe.hammercore:type.workbench", new Object[0]);
            final int offset = this.field_146289_q.func_78256_a(text);
            this.field_146289_q.func_78276_b(text, x + start + 56 - offset / 2, y, GuiTheme.CURRENT_THEME.textColor);
            int rw = 0;
            int rh = 0;
            if (recipe instanceof ShapedRecipes) {
                rw = ((ShapedRecipes)recipe).func_192403_f();
                rh = ((ShapedRecipes)recipe).func_192404_g();
                items = (NonNullList<Ingredient>)recipe.func_192400_c();
            }
            else {
                rw = ((ShapedOreRecipe)recipe).getWidth();
                rh = ((ShapedOreRecipe)recipe).getHeight();
                items = (NonNullList<Ingredient>)((ShapedOreRecipe)recipe).func_192400_c();
            }
            for (int i = 0; i < rw && i < 3; ++i) {
                for (int j = 0; j < rh && j < 3; ++j) {
                    final ItemStack stack = ItemStackUtil.cycleItemStack(items.get(i + j * rw));
                    if (!InterItemStack.isStackNull(stack)) {
                        GL11.glPushMatrix();
                        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                        RenderHelper.func_74520_c();
                        GL11.glEnable(2884);
                        GL11.glTranslated(0.0, 0.0, 100.0);
                        GuiManualRecipe.itemRenderer.func_180450_b(stack, x + start + 16 + i * 32, y + 76 + j * 32);
                        GuiManualRecipe.itemRenderer.func_180453_a(this.field_146297_k.field_71466_p, stack.func_77946_l().func_77979_a(1), x + start + 16 + i * 32, y + 76 + j * 32, (String)null);
                        RenderHelper.func_74520_c();
                        GL11.glEnable(2896);
                        GL11.glPopMatrix();
                    }
                }
            }
            for (int i = 0; i < rw && i < 3; ++i) {
                for (int j = 0; j < rh && j < 3; ++j) {
                    final ItemStack item = ItemStackUtil.cycleItemStack(items.get(i + j * rw));
                    if (!InterItemStack.isStackNull(item) && mposx >= x + 16 + start + i * 32 && mposy >= y + 76 + j * 32 && mposx < x + 16 + start + i * 32 + 16) {
                        if (mposy < y + 76 + j * 32 + 16) {
                            final List addtext = item.func_82840_a((EntityPlayer)this.field_146297_k.field_71439_g, (ITooltipFlag)(this.field_146297_k.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
                            final Object[] ref = this.findRecipeReference(item);
                            if (ref != null && (!this.entry.key.equals(ref[0]) || (side % 2 == 0 && (int)ref[1] != this.page) || (side % 2 == 1 && (int)ref[1] != this.page))) {
                                addtext.add("§8§o" + I18n.func_135052_a("recipe.hammercore:clickthrough", new Object[0]));
                                this.reference.add(Arrays.asList(mx, my, ref[0], ref[1]));
                            }
                            this.drawCustomTooltip(addtext, mx, my, 11);
                        }
                    }
                }
            }
        }
        if (recipe != null && (recipe instanceof ShapelessRecipes || recipe instanceof ShapelessOreRecipe)) {
            final String text = I18n.func_135052_a("recipe.hammercore:type.workbenchshapeless", new Object[0]);
            final int offset = this.field_146289_q.func_78256_a(text);
            this.field_146289_q.func_78276_b(text, x + start + 56 - offset / 2, y, GuiTheme.CURRENT_THEME.textColor);
            for (int i = 0; i < items.size() && i < 9; ++i) {
                if (items.get(i) != null) {
                    GL11.glPushMatrix();
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                    RenderHelper.func_74520_c();
                    GL11.glEnable(2884);
                    GL11.glTranslated(0.0, 0.0, 100.0);
                    GuiManualRecipe.itemRenderer.func_180450_b(ItemStackUtil.cycleItemStack(items.get(i)), x + start + 16 + i % 3 * 32, y + 76 + i / 3 * 32);
                    GuiManualRecipe.itemRenderer.func_180453_a(this.field_146297_k.field_71466_p, ItemStackUtil.cycleItemStack(items.get(i)).func_77946_l().func_77979_a(1), x + start + 16 + i % 3 * 32, y + 76 + i / 3 * 32, (String)null);
                    RenderHelper.func_74520_c();
                    GL11.glEnable(2896);
                    GL11.glPopMatrix();
                }
            }
            for (int i = 0; i < items.size() && i < 9; ++i) {
                if (items.get(i) != null && mposx >= x + 16 + start + i % 3 * 32 && mposy >= y + 76 + i / 3 * 32 && mposx < x + 16 + start + i % 3 * 32 + 16) {
                    if (mposy < y + 76 + i / 3 * 32 + 16) {
                        final List addtext2 = ItemStackUtil.cycleItemStack(items.get(i)).func_82840_a((EntityPlayer)this.field_146297_k.field_71439_g, (ITooltipFlag)(this.field_146297_k.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
                        final Object[] ref2 = this.findRecipeReference(ItemStackUtil.cycleItemStack(items.get(i)));
                        if (ref2 != null && (!this.entry.key.equals(ref2[0]) || (side % 2 == 0 && (int)ref2[1] != this.page) || (side % 2 == 1 && (int)ref2[1] != this.page))) {
                            addtext2.add("§8§o" + I18n.func_135052_a("recipe.hammercore:clickthrough", new Object[0]));
                            this.reference.add(Arrays.asList(mx, my, ref2[0], ref2[1]));
                        }
                        this.drawCustomTooltip(addtext2, mx, my, 11);
                    }
                }
            }
        }
        GL11.glPopMatrix();
    }
    
    public void drawSmeltingPage(final int side, final int x, final int y, final int mx, final int my, final ManualPage pageParm) {
        final ItemStack in = (ItemStack)pageParm.getRecipe();
        ItemStack out = null;
        if (!InterItemStack.isStackNull(in)) {
            out = FurnaceRecipes.func_77602_a().func_151395_a(in);
        }
        if (!InterItemStack.isStackNull(out)) {
            GL11.glPushMatrix();
            final int start = side * 152;
            final String text = I18n.func_135052_a("recipe.hammercore:type.smelting", new Object[0]);
            final int offset = this.field_146289_q.func_78256_a(text);
            this.field_146289_q.func_78276_b(text, x + start + 56 - offset / 2, y, GuiTheme.CURRENT_THEME.textColor);
            UtilsFX.bindTexture(this.tex2);
            GL11.glPushMatrix();
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            GL11.glEnable(3042);
            GL11.glTranslatef((float)(x + start), (float)(y + 28), 0.0f);
            GL11.glScalef(2.0f, 2.0f, 1.0f);
            this.func_73729_b(0, 0, 0, 192, 56, 64);
            GL11.glPopMatrix();
            final int mposx = mx;
            final int mposy = my;
            GL11.glPushMatrix();
            GL11.glTranslated(0.0, 0.0, 100.0);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            RenderHelper.func_74520_c();
            GL11.glEnable(2884);
            GuiManualRecipe.itemRenderer.func_180450_b(in, x + 48 + start, y + 64);
            GuiManualRecipe.itemRenderer.func_180453_a(this.field_146297_k.field_71466_p, in, x + 48 + start, y + 64, (String)null);
            RenderHelper.func_74520_c();
            GL11.glEnable(2896);
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            GL11.glTranslated(0.0, 0.0, 100.0);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            RenderHelper.func_74520_c();
            GL11.glEnable(2884);
            GuiManualRecipe.itemRenderer.func_180450_b(out, x + 48 + start, y + 144);
            GuiManualRecipe.itemRenderer.func_180453_a(this.field_146297_k.field_71466_p, out, x + 48 + start, y + 144, (String)null);
            RenderHelper.func_74520_c();
            GL11.glEnable(2896);
            GL11.glPopMatrix();
            if (mposx >= x + 48 + start && mposy >= y + 64 && mposx < x + 48 + start + 16 && mposy < y + 64 + 16) {
                final List addtext = in.func_82840_a((EntityPlayer)this.field_146297_k.field_71439_g, (ITooltipFlag)(this.field_146297_k.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
                final Object[] ref = this.findRecipeReference(in);
                if (ref != null && (!this.entry.key.equals(ref[0]) || (side % 2 == 0 && (int)ref[1] != this.page) || (side % 2 == 1 && (int)ref[1] != this.page))) {
                    addtext.add("§8§o" + I18n.func_135052_a("recipe.hammercore:clickthrough", new Object[0]));
                    this.reference.add(Arrays.asList(mx, my, ref[0], ref[1]));
                }
                this.drawCustomTooltip(addtext, mx, my, 11);
            }
            if (mposx >= x + 48 + start && mposy >= y + 144 && mposx < x + 48 + start + 16 && mposy < y + 144 + 16) {
                this.drawCustomTooltip(out.func_82840_a((EntityPlayer)this.field_146297_k.field_71439_g, (ITooltipFlag)(this.field_146297_k.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL)), mx, my, 11);
            }
            GL11.glPopMatrix();
        }
    }
    
    public void drawTextPage(final int side, final int x, final int y, final String text) {
        this.sx += x + 8 + side * 152;
        this.sy += y + 59;
        GL11.glPushMatrix();
        RenderHelper.func_74518_a();
        GL11.glEnable(3042);
        UtilsFX.bindTexture(GuiManualRecipe.field_110324_m);
        final List tip = this.fr.drawSplitString(text, x - 15 + side * 152, y, 139, GuiTheme.CURRENT_THEME.textColor, (Gui)this, this);
        if (tip != null && !tip.isEmpty()) {
            final LinkedList<String> nl = new LinkedList<String>();
            for (final Object o : tip) {
                if ((o + "").startsWith("@") && nl.isEmpty()) {
                    continue;
                }
                nl.add(o + "");
            }
            nl.push("");
            nl.push("");
            UtilsFX.drawCustomTooltip(this, GuiManualRecipe.itemRenderer, this.field_146289_q, nl, this.mx, this.my, 10);
            if ((tip.get(0) + "").startsWith("@")) {
                final String str = (tip.remove(0) + "").substring(1);
                final int li = str.lastIndexOf(":");
                final ManualEntry res = HammerManual.getById(str.substring(0, li));
                if (res != null) {
                    int width = 0;
                    for (final String s : nl) {
                        width = Math.max(width, this.field_146289_q.func_78256_a(s));
                    }
                    final int drawY = this.my + nl.size() * this.field_146289_q.field_78288_b / 2 - 8;
                    if (res.icon_item != null) {
                        GL11.glPushMatrix();
                        GL11.glTranslated((double)(this.mx + width / 2 - 8), (double)(drawY - 20), 370.0);
                        GL11.glEnable(3042);
                        GL11.glBlendFunc(770, 771);
                        RenderHelper.func_74520_c();
                        GL11.glDisable(2896);
                        GL11.glEnable(32826);
                        GL11.glEnable(2903);
                        GL11.glEnable(2896);
                        if (res.icon_item instanceof URLLocation) {
                            UtilsFX.bindTextureURL(((URLLocation)res.icon_item).url);
                            RenderUtil.drawFullTexturedModalRect(0.0, 0.0, 16.0, 16.0);
                        }
                        else {
                            this.field_146297_k.func_175599_af().func_180450_b(ItemStackUtil.cycleItemStack(res.icon_item), 0, 0);
                        }
                        GL11.glDisable(2896);
                        GL11.glDepthMask(true);
                        GL11.glEnable(2929);
                        GL11.glPopMatrix();
                        RenderHelper.func_74520_c();
                    }
                    else if (res.icon_resource != null) {
                        GL11.glPushMatrix();
                        GL11.glTranslated((double)(this.mx + width / 2 - 8), (double)(drawY - 20), 370.0);
                        GL11.glEnable(3042);
                        GL11.glBlendFunc(770, 771);
                        GL11.glColor3f(1.0f, 1.0f, 1.0f);
                        this.field_146297_k.field_71446_o.func_110577_a(res.icon_resource);
                        UtilsFX.drawTexturedQuadFull(0, 0, this.field_73735_i);
                        GL11.glPopMatrix();
                    }
                    this.reference.add(Arrays.asList(this.mx, this.my, res.key, Integer.parseInt(str.substring(li + 1))));
                }
            }
        }
        GL11.glPopMatrix();
        this.sx -= x + 8 + side * 152;
        this.sy -= y + 59;
    }
    
    protected void func_73864_a(final int par1, final int par2, final int par3) throws IOException {
        final int var4 = (this.field_146294_l - this.paneWidth) / 2;
        final int var5 = (this.field_146295_m - this.paneHeight) / 2;
        int mx = par1 - (var4 + 261);
        int my = par2 - (var5 + 189);
        if (this.page < this.maxPages - 2 && mx >= 0 && my >= 0 && mx < 14 && my < 10) {
            this.page += 2;
            this.lastCycle = 0L;
            this.cycle = -1;
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
        }
        mx = par1 - (var4 - 17);
        my = par2 - (var5 + 189);
        if (this.page >= 2 && mx >= 0 && my >= 0 && mx < 14 && my < 10) {
            this.page -= 2;
            this.lastCycle = 0L;
            this.cycle = -1;
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
        }
        if (!GuiManualRecipe.history.isEmpty()) {
            mx = par1 - (var4 + 118);
            my = par2 - (var5 + 189);
            if (mx >= 0 && my >= 0 && mx < 20 && my < 12) {
                this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
                final Object[] o = GuiManualRecipe.history.pop();
                this.field_146297_k.func_147108_a((GuiScreen)new GuiManualRecipe(ManualCategories.getEntry((String)o[0]), (int)o[1], this.guiMapX, this.guiMapY));
            }
        }
        if (this.reference.size() > 0) {
            for (final List coords : this.reference) {
                if (par1 >= coords.get(0) && par2 >= coords.get(1) && par1 < coords.get(0) + 16) {
                    if (par2 >= coords.get(1) + 16) {
                        continue;
                    }
                    this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
                    GuiManualRecipe.history.push(new Object[] { this.entry.key, this.page });
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiManualRecipe(ManualCategories.getEntry(coords.get(2)), coords.get(3), this.guiMapX, this.guiMapY));
                }
            }
        }
        super.func_73864_a(par1, par2, par3);
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    public Object[] findRecipeReference(final ItemStack item) {
        return ManualItemHelper.getCraftingRecipeKey(item);
    }
    
    public void drawTexturedModalRectScaled(final int par1, final int par2, final int par3, final int par4, final int par5, final int par6, final float scale) {
        GL11.glPushMatrix();
        final float var7 = 0.00390625f;
        final float var8 = 0.00390625f;
        final Tessellator var9 = Tessellator.func_178181_a();
        GL11.glTranslatef(par1 + par5 / 2.0f, par2 + par6 / 2.0f, 0.0f);
        GL11.glScalef(1.0f + scale, 1.0f + scale, 1.0f);
        final BufferBuilder b = var9.func_178180_c();
        b.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        b.func_181662_b((double)(-par5 / 2.0f), (double)(par6 / 2.0f), (double)this.field_73735_i).func_187315_a((double)((par3 + 0) * var7), (double)((par4 + par6) * var8)).func_181675_d();
        b.func_181662_b((double)(par5 / 2.0f), (double)(par6 / 2.0f), (double)this.field_73735_i).func_187315_a((double)((par3 + par5) * var7), (double)((par4 + par6) * var8)).func_181675_d();
        b.func_181662_b((double)(par5 / 2.0f), (double)(-par6 / 2.0f), (double)this.field_73735_i).func_187315_a((double)((par3 + par5) * var7), (double)((par4 + 0) * var8)).func_181675_d();
        b.func_181662_b((double)(-par5 / 2.0f), (double)(-par6 / 2.0f), (double)this.field_73735_i).func_187315_a((double)((par3 + 0) * var7), (double)((par4 + 0) * var8)).func_181675_d();
        var9.func_78381_a();
        GL11.glPopMatrix();
    }
    
    public int getStartX() {
        return this.sx;
    }
    
    public int getStartY() {
        return this.sy;
    }
    
    public int getMouseX() {
        return this.mx;
    }
    
    public int getMouseY() {
        return this.my;
    }
    
    public void renderStack(final ItemStack stack, final int x, final int y, final int width, final int height, final int side, final boolean addClickTooltip) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)x, (double)y, 0.0);
        GL11.glScaled(width / 16.0, height / 16.0, 1.0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        RenderHelper.func_74520_c();
        GL11.glEnable(2884);
        GuiManualRecipe.itemRenderer.func_180450_b(stack, 0, 0);
        GuiManualRecipe.itemRenderer.func_180453_a(this.field_146297_k.field_71466_p, stack, 0, 0, (String)null);
        RenderHelper.func_74520_c();
        GL11.glEnable(2896);
        GL11.glPopMatrix();
        if (this.mx >= x && this.my >= y && this.mx < x + width && this.my < y + height) {
            final List addtext = stack.func_82840_a((EntityPlayer)this.field_146297_k.field_71439_g, (ITooltipFlag)(this.field_146297_k.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
            final Object[] ref = this.findRecipeReference(stack);
            if (addClickTooltip && ref != null && (!this.entry.key.equals(ref[0]) || (side % 2 == 0 && (int)ref[1] != this.page) || (side % 2 == 1 && (int)ref[1] != this.page))) {
                addtext.add("§8§o" + I18n.func_135052_a("recipe.hammercore:clickthrough", new Object[0]));
                this.reference.add(Arrays.asList(this.mx, this.my, ref[0], ref[1]));
            }
            this.drawCustomTooltip(addtext, this.mx, this.my, 11);
        }
    }
    
    static {
        GuiManualRecipe.itemRenderer = Minecraft.func_71410_x().func_175599_af();
        GuiManualRecipe.history = new LinkedList<Object[]>();
        GuiManualRecipe.cache = new ConcurrentHashMap<Integer, ItemStack>();
    }
    
    class C2D
    {
        int x;
        int y;
        
        C2D(final int x, final int y) {
            this.x = x;
            this.y = y;
        }
    }
}
