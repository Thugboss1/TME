// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.gui;

import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.thaumicadditions.net.PacketCrystalBagAspectClick;
import com.zeitheron.hammercore.net.HCNet;
import java.io.IOException;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.input.Mouse;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraft.client.resources.I18n;
import java.util.List;
import java.util.Arrays;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.inventory.Container;
import thaumcraft.api.aspects.Aspect;
import org.lwjgl.util.Rectangle;
import com.zeitheron.thaumicadditions.inventory.container.ContainerCrystalBag;
import com.zeitheron.hammercore.client.gui.GuiWTFMojang;

public class GuiCrystalBag extends GuiWTFMojang<ContainerCrystalBag>
{
    final Rectangle aspectArea;
    final Rectangle scrollArea;
    final Rectangle hoverArea;
    Aspect selectedAspect;
    public static int sortRule;
    int skipRows;
    int mouseX;
    int mouseY;
    int anchorX;
    int anchorY;
    
    public GuiCrystalBag(final ContainerCrystalBag c) {
        super((Container)c);
        this.aspectArea = new Rectangle();
        this.scrollArea = new Rectangle();
        this.hoverArea = new Rectangle();
        this.anchorX = -1;
        this.anchorY = -1;
        this.field_146999_f = 176;
        this.field_147000_g = 186;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.aspectArea.setBounds(this.field_147003_i + 10, this.field_147009_r + 15, 144, 72);
        this.scrollArea.setBounds(this.field_147003_i + 155, this.field_147009_r + 15, 11, 72);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((ContainerCrystalBag)this.getContainer()).player.field_71071_by.func_145748_c_().func_150260_c(), 8, this.field_147000_g - 96 + 2, 4210752);
        if (this.selectedAspect != null) {
            this.func_146283_a((List)Arrays.asList(this.selectedAspect.getName() + " (x" + ((ContainerCrystalBag)this.getContainer()).aspects.getAmount(this.selectedAspect) + ")", TextFormatting.DARK_GRAY + this.selectedAspect.getLocalizedDescription()), mouseX - this.field_147003_i, mouseY - this.field_147009_r);
        }
        this.hoverArea.setBounds(this.field_147003_i + 14, this.field_147009_r + 4, 10, 10);
        if (this.hoverArea.contains(mouseX, mouseY)) {
            this.func_146279_a(I18n.func_135052_a("tooltip.thaumadditions:cb_sort_rule." + GuiCrystalBag.sortRule, new Object[0]), mouseX - this.field_147003_i, mouseY - this.field_147009_r);
        }
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.mouseX = mouseX;
        this.mouseY = mouseY;
        this.selectedAspect = null;
        final AspectList aspects = ((ContainerCrystalBag)this.getContainer()).aspects;
        UtilsFX.bindTexture("thaumadditions", "textures/gui/crystal_bag.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        this.func_73729_b(this.field_147003_i + 14, this.field_147009_r + 4, GuiCrystalBag.sortRule / 2 * 10, 186 + GuiCrystalBag.sortRule % 2 * 10, 10, 10);
        GlStateManager.func_179097_i();
        final Aspect[] as = (GuiCrystalBag.sortRule / 2 == 1) ? aspects.getAspectsSortedByAmount() : aspects.getAspectsSortedByName();
        int e = 0;
        int j = 0;
        final boolean ifc = GuiCrystalBag.sortRule % 2 == 1;
        int i = ifc ? (aspects.size() - 1) : 0;
        while (true) {
            if (ifc) {
                if (i < 0) {
                    break;
                }
            }
            else if (i >= aspects.size()) {
                break;
            }
            if (this.skipRows * 8 > j) {
                ++j;
            }
            else {
                if (e / 8 > 3) {
                    break;
                }
                this.hoverArea.setBounds(this.field_147003_i + 10 + e % 8 * 18, this.field_147009_r + 15 + e / 8 * 18, 18, 18);
                final Aspect a = as[i];
                thaumcraft.client.lib.UtilsFX.drawTag(this.hoverArea.getX() + 1, this.hoverArea.getY() + 1, a, (float)aspects.getAmount(a), 0, 1.0);
                ++e;
                if (this.hoverArea.contains(mouseX, mouseY)) {
                    this.selectedAspect = a;
                }
                ++j;
            }
            i += (ifc ? -1 : 1);
        }
        UtilsFX.bindTexture("thaumadditions", "textures/gui/crystal_bag.png");
        if (this.aspectArea.contains(mouseX, mouseY)) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)this.aspectArea.getX(), (float)(this.aspectArea.getY() + this.aspectArea.getHeight()), 0.0f);
            GlStateManager.func_179114_b(-90.0f, 0.0f, 0.0f, 1.0f);
            this.func_73729_b(0, 0, 176, 12, 72, 144);
            GlStateManager.func_179121_F();
        }
        if (this.scrollArea.contains(mouseX, mouseY)) {
            this.func_73729_b(this.scrollArea.getX(), this.scrollArea.getY(), 176, 156, 11, 72);
        }
    }
    
    public void func_146274_d() throws IOException {
        final int dw = Mouse.getDWheel();
        if (dw != 0 && this.aspectArea.contains(this.mouseX, this.mouseY)) {
            final AspectList aspects = ((ContainerCrystalBag)this.getContainer()).aspects;
            final int rows = MathHelper.func_76123_f(aspects.size() / 8.0f);
            if (dw < 0) {
                this.skipRows = Math.min(this.skipRows - dw / 120, rows - 4);
            }
            else {
                this.skipRows = Math.max(0, this.skipRows - dw / 120);
            }
        }
        super.func_146274_d();
    }
    
    protected void func_146273_a(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        super.func_146273_a(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int state) {
        final int n = -1;
        this.anchorY = n;
        this.anchorX = n;
        super.func_146286_b(mouseX, mouseY, state);
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        this.anchorX = mouseX;
        this.anchorY = mouseY;
        this.hoverArea.setBounds(this.field_147003_i + 14, this.field_147009_r + 4, 10, 10);
        if (this.hoverArea.contains(mouseX, mouseY)) {
            GuiCrystalBag.sortRule = (GuiCrystalBag.sortRule + 1) % 4;
        }
        if (this.aspectArea.contains(mouseX, mouseY)) {
            HCNet.INSTANCE.sendToServer((IPacket)PacketCrystalBagAspectClick.create(this.selectedAspect, func_146272_n(), mouseButton));
        }
        super.func_73864_a(mouseX, mouseY, mouseButton);
    }
}
