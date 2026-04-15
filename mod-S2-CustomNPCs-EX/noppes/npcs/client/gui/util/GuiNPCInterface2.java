// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.util.ResourceLocation;

public abstract class GuiNPCInterface2 extends GuiNPCInterface
{
    private ResourceLocation background;
    private GuiNpcMenu menu;
    
    public GuiNPCInterface2(final EntityNPCInterface npc) {
        this(npc, -1);
    }
    
    public GuiNPCInterface2(final EntityNPCInterface npc, final int activeMenu) {
        super(npc);
        this.background = new ResourceLocation("customnpcs:textures/gui/menubg.png");
        this.xSize = 420;
        this.ySize = 200;
        this.menu = new GuiNpcMenu(this, activeMenu, npc);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.menu.initGui(this.guiLeft, this.guiTop, this.xSize);
    }
    
    @Override
    public void func_73864_a(final int i, final int j, final int k) {
        if (!this.hasSubGui()) {
            this.menu.mouseClicked(i, j, k);
        }
        super.func_73864_a(i, j, k);
    }
    
    @Override
    public abstract void save();
    
    @Override
    public void func_73863_a(final int i, final int j, final float f) {
        if (this.drawDefaultBackground) {
            this.func_146276_q_();
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(this.background);
        this.func_73729_b(this.guiLeft, this.guiTop, 0, 0, 200, 220);
        this.func_73729_b(this.guiLeft + this.xSize - 230, this.guiTop, 26, 0, 230, 220);
        int x = i;
        int y = j;
        if (this.hasSubGui()) {
            y = (x = 0);
        }
        this.menu.drawElements(this.getFontRenderer(), x, y, this.field_146297_k, f);
        final boolean bo = this.drawDefaultBackground;
        this.drawDefaultBackground = false;
        super.func_73863_a(i, j, f);
        this.drawDefaultBackground = bo;
    }
}
