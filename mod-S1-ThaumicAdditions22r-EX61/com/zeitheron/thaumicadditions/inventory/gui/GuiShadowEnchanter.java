// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.gui;

import net.minecraft.enchantment.EnchantmentData;
import org.lwjgl.input.Mouse;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.client.settings.KeyBinding;
import com.zeitheron.hammercore.compat.jei.IJeiHelper;
import java.util.List;
import java.util.Arrays;
import net.minecraft.util.text.TextFormatting;
import java.io.IOException;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import thaumcraft.common.lib.SoundsTC;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.thaumicadditions.net.PacketHandleShadowLvl;
import com.zeitheron.hammercore.net.HCNet;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import java.util.stream.Collectors;
import net.minecraft.enchantment.Enchantment;
import java.util.Map;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import com.zeitheron.thaumicadditions.tiles.TileShadowEnchanter;
import net.minecraft.inventory.Container;
import net.minecraft.client.gui.GuiButton;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import com.zeitheron.thaumicadditions.api.ShadowEnchantment;
import java.awt.Rectangle;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.thaumicadditions.inventory.container.ContainerShadowEnchanter;
import com.zeitheron.hammercore.client.gui.GuiWTFMojang;

public class GuiShadowEnchanter extends GuiWTFMojang<ContainerShadowEnchanter>
{
    public static final ResourceLocation tex;
    static final int RECIPE_Y = 16;
    static final int SELECT_Y = 53;
    static final int Y_DELTA = 37;
    int enchantmentScroll;
    int essentiaScroll;
    float lift;
    final Rectangle enchantmentArea;
    ShadowEnchantment hoveredEnch;
    ShadowEnchantment selectedEnch;
    AspectList aspects;
    Aspect[] aspectArray;
    Aspect hoveredAspect;
    GuiButton uplvl;
    GuiButton downlvl;
    final Rectangle cacheRect;
    
    public GuiShadowEnchanter(final ContainerShadowEnchanter inventorySlotsIn) {
        super((Container)inventorySlotsIn);
        this.lift = 37.0f;
        this.enchantmentArea = new Rectangle();
        this.cacheRect = new Rectangle();
        this.field_146999_f = 176;
        this.field_147000_g = 186;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.func_189646_b(this.uplvl = new GuiButton(0, this.field_147003_i + 151, this.field_147009_r + 41, 18, 20, "+"));
        this.func_189646_b(this.downlvl = new GuiButton(1, this.field_147003_i + 151, this.field_147009_r + 81, 18, 20, "-"));
    }
    
    public void func_73876_c() {
        this.aspects = ((TileShadowEnchanter)((ContainerShadowEnchanter)this.getContainer()).t).calculateAspects();
        this.aspectArray = (Aspect[])((this.aspects != null) ? this.aspects.getAspectsSortedByAmount() : null);
        super.func_73876_c();
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        UtilsFX.bindTexture(GuiShadowEnchanter.tex);
        RenderUtil.drawTexturedModalRect((double)this.field_147003_i, (double)this.field_147009_r, 0.0, 0.0, (double)this.field_146999_f, (double)this.field_147000_g);
        AspectList left = ((TileShadowEnchanter)((ContainerShadowEnchanter)this.getContainer()).t).pending;
        if (left == null || left.size() == 0) {
            left = null;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(this.field_147003_i + 120), (float)(this.field_147009_r + 18), 0.0f);
        GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
        if (this.aspects != null && this.aspects.size() > 0) {
            final AspectList all = this.aspects.copy();
            final int tot = all.visSize();
            if (left != null) {
                float filledPart = 0.0f;
                for (final Aspect a : all.getAspectsSortedByName()) {
                    final int amt = all.getAmount(a) - left.getAmount(a);
                    if (amt > 0) {
                        final float part = amt / (float)tot;
                        final float u = part * 50.0f;
                        final float i = 50.0f - u;
                        ColorHelper.glColor1ia(0xFF000000 | a.getColor());
                        RenderUtil.drawTexturedModalRect(3.0, (double)(6.0f + i - filledPart * 50.0f), 176.0, (double)i, 8.0, (double)u);
                        RenderUtil.drawTexturedModalRect(3.0, (double)(6.0f + i - filledPart * 50.0f), 248.0, (double)(i + System.currentTimeMillis() % 256000L / 100.0f % 256.0f), 8.0, (double)u);
                        filledPart += part;
                    }
                }
            }
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtil.drawTexturedModalRect(0.0, 0.0, 190.0, 0.0, 14.0, 62.0);
        GlStateManager.func_179121_F();
        final TileShadowEnchanter t = (TileShadowEnchanter)((ContainerShadowEnchanter)this.getContainer()).t;
        final Map<Enchantment, Integer> lvlvs = t.enchants.stream().collect(Collectors.toMap(d -> d.field_76302_b, d -> d.field_76303_c));
        this.hoveredEnch = null;
        this.enchantmentArea.setBounds(this.field_147003_i + 20, this.field_147009_r + 16 + (int)this.lift, 130, 18);
        RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 20), (double)(this.field_147009_r + 16 + this.lift), 0.0, (double)this.field_147000_g, 130.0, 35.0);
        boolean clear = true;
        int xOff = 0;
        int sc = this.enchantmentScroll;
        int count = 0;
        for (final ShadowEnchantment se : ShadowEnchantment.getRegistry()) {
            if (t.isAplicableBy(se.enchantment, (EntityPlayer)this.field_146297_k.field_71439_g)) {
                if (this.selectedEnch == se) {
                    clear = false;
                }
                final int lvl = lvlvs.getOrDefault(se.enchantment, 0);
                if (sc > 0) {
                    --sc;
                }
                else {
                    UtilsFX.bindTexture(se.getIcon());
                    RenderUtil.drawFullTexturedModalRect((double)(this.field_147003_i + 21 + xOff), (double)(this.field_147009_r + 16 + this.lift + 1.0f), 16.0, 16.0);
                    this.cacheRect.setBounds(this.field_147003_i + 21 + xOff, this.field_147009_r + 16 + (int)this.lift + 1, 18, 18);
                    if (this.cacheRect.contains(mouseX, mouseY)) {
                        this.hoveredEnch = se;
                    }
                    if (lvl > 0) {
                        final String str = Integer.toString(lvl);
                        final float scale = 0.5f;
                        final float x = this.cacheRect.x + (this.cacheRect.width - (this.field_146289_q.func_78256_a(str) + 4) * scale);
                        final float y = this.cacheRect.y + this.cacheRect.height - (this.field_146289_q.field_78288_b + 3) * scale;
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179109_b(x, y, 0.0f);
                        GlStateManager.func_179152_a(scale, scale, scale);
                        this.field_146289_q.func_78276_b(str, -1, 0, -16777216);
                        this.field_146289_q.func_78276_b(str, 0, -1, -16777216);
                        this.field_146289_q.func_78276_b(str, 1, 0, -16777216);
                        this.field_146289_q.func_78276_b(str, 0, 1, -16777216);
                        this.field_146289_q.func_78276_b(str, 0, 0, -1);
                        GlStateManager.func_179121_F();
                    }
                    xOff += 16;
                    if (++count >= 8) {
                        break;
                    }
                    continue;
                }
            }
        }
        if (clear) {
            this.selectedEnch = null;
        }
        this.hoveredAspect = null;
        xOff = 0;
        int yOff = 0;
        int ai = 0;
        final AspectList render = (left != null) ? left : this.aspects;
        if (render != null) {
            for (final Aspect a2 : render.getAspectsSortedByName()) {
                final int amt2 = render.getAmount(a2);
                this.cacheRect.setBounds(this.field_147003_i + 21 + xOff, this.field_147009_r + 16 + (int)this.lift + 18 + yOff, 8, 8);
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b((float)(this.field_147003_i + 21 + xOff), this.field_147009_r + 16 + this.lift + 18.0f + yOff, 0.0f);
                GlStateManager.func_179139_a(0.5, 0.5, 0.5);
                thaumcraft.client.lib.UtilsFX.drawTag(0, 0, a2, (float)amt2, 0, 0.0);
                GlStateManager.func_179121_F();
                xOff += 8;
                if (xOff >= 128) {
                    yOff += 8;
                    xOff = 0;
                }
                if (++ai >= 32) {
                    break;
                }
                if (this.cacheRect.contains(mouseX, mouseY)) {
                    this.hoveredAspect = a2;
                }
            }
        }
        if (this.selectedEnch != null) {
            UtilsFX.bindTexture(this.selectedEnch.getIcon());
            RenderUtil.drawFullTexturedModalRect((double)(this.field_147003_i + 152), (double)(this.field_147009_r + 63), 16.0, 16.0);
            this.cacheRect.setBounds(this.field_147003_i + 152, this.field_147009_r + 63, 18, 18);
            final int lvl2 = lvlvs.getOrDefault(this.selectedEnch.enchantment, 0);
            final String str2 = Integer.toString(lvl2);
            final int x2 = this.cacheRect.x + (this.cacheRect.width - this.field_146289_q.func_78256_a(str2)) / 2;
            final int y2 = this.cacheRect.y + this.cacheRect.height - this.field_146289_q.field_78288_b;
            this.field_146289_q.func_78276_b(str2, x2 - 1, y2, -16777216);
            this.field_146289_q.func_78276_b(str2, x2, y2 - 1, -16777216);
            this.field_146289_q.func_78276_b(str2, x2 + 1, y2, -16777216);
            this.field_146289_q.func_78276_b(str2, x2, y2 + 1, -16777216);
            this.field_146289_q.func_78276_b(str2, x2, y2, -1);
            this.cacheRect.setBounds(this.field_147003_i + 152, this.field_147009_r + 63, 18, 18);
            if (this.cacheRect.contains(mouseX, mouseY)) {
                this.hoveredEnch = this.selectedEnch;
            }
        }
        if (t.infusing) {
            this.selectedEnch = null;
        }
        final GuiButton uplvl = this.uplvl;
        final GuiButton downlvl = this.downlvl;
        final boolean b = this.selectedEnch != null;
        downlvl.field_146124_l = b;
        uplvl.field_146124_l = b;
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (this.selectedEnch != null) {
            if (button == this.uplvl) {
                HCNet.INSTANCE.sendToServer((IPacket)PacketHandleShadowLvl.create(1, this.selectedEnch.enchantment));
                this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundsTC.hhon, 1.0f));
            }
            else if (button == this.downlvl) {
                HCNet.INSTANCE.sendToServer((IPacket)PacketHandleShadowLvl.create(2, this.selectedEnch.enchantment));
                this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundsTC.hhoff, 1.0f));
            }
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        if (this.hoveredEnch != null) {
            final Map<Enchantment, Integer> lvlvs = ((TileShadowEnchanter)((ContainerShadowEnchanter)this.getContainer()).t).enchants.stream().collect(Collectors.toMap(d -> d.field_76302_b, d -> d.field_76303_c));
            this.func_146279_a(this.hoveredEnch.enchantment.func_77316_c((int)lvlvs.getOrDefault(this.hoveredEnch.enchantment, 1)), mouseX - this.field_147003_i, mouseY - this.field_147009_r);
        }
        if (this.hoveredAspect != null) {
            AspectList left = ((TileShadowEnchanter)((ContainerShadowEnchanter)this.getContainer()).t).pending;
            if (left == null || left.size() == 0) {
                left = null;
            }
            final AspectList render = (left != null) ? left : this.aspects;
            final String count = (render != null) ? (" (x" + render.getAmount(this.hoveredAspect) + ")") : "";
            this.func_146283_a((List)Arrays.asList(this.hoveredAspect.getName() + count, TextFormatting.GRAY + this.hoveredAspect.getLocalizedDescription()), mouseX - this.field_147003_i, mouseY - this.field_147009_r);
        }
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.hoveredEnch != null && this.selectedEnch != this.hoveredEnch && !((TileShadowEnchanter)((ContainerShadowEnchanter)this.getContainer()).t).infusing) {
            this.selectedEnch = this.hoveredEnch;
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundsTC.clack, 1.0f));
        }
        if (this.selectedEnch != null) {}
        super.func_73864_a(mouseX, mouseY, mouseButton);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (this.hoveredAspect != null) {
            final IJeiHelper jei = IJeiHelper.instance();
            final KeyBinding r = (KeyBinding)Cast.cast(jei.getKeybind_showRecipes(), (Class)KeyBinding.class);
            final KeyBinding u = (KeyBinding)Cast.cast(jei.getKeybind_showUses(), (Class)KeyBinding.class);
            try {
                if (r != null && r.func_151463_i() == keyCode) {
                    jei.showRecipes((Object)new AspectList().add(this.hoveredAspect, 1));
                }
                if (u != null && u.func_151463_i() == keyCode) {
                    jei.showUses((Object)new AspectList().add(this.hoveredAspect, 1));
                }
            }
            catch (final Throwable t) {}
        }
        super.func_73869_a(typedChar, keyCode);
    }
    
    public void func_146274_d() throws IOException {
        final int dwheel = Mouse.getEventDWheel();
        if (dwheel != 0) {
            final int mouseX = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
            final int mouseY = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
            if (this.enchantmentArea.contains(mouseX, mouseY)) {
                int xOff = 0;
                int sc = this.enchantmentScroll;
                int count = 0;
                boolean canGoNext = false;
                for (final ShadowEnchantment se : ShadowEnchantment.getRegistry()) {
                    if (((TileShadowEnchanter)((ContainerShadowEnchanter)this.getContainer()).t).isAplicableBy(se.enchantment, (EntityPlayer)this.field_146297_k.field_71439_g)) {
                        if (sc > 0) {
                            --sc;
                        }
                        else {
                            xOff += 16;
                            if (++count >= 7) {
                                canGoNext = true;
                                break;
                            }
                            continue;
                        }
                    }
                }
                if (dwheel < 0 && canGoNext) {
                    ++this.enchantmentScroll;
                }
                if (dwheel > 0 && this.enchantmentScroll > 0) {
                    --this.enchantmentScroll;
                }
            }
        }
        super.func_146274_d();
    }
    
    static {
        tex = new ResourceLocation("thaumadditions", "textures/gui/shadow_enchanter.png");
    }
}
