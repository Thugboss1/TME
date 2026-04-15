// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.inventory.Container;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.util.ResourceLocation;

public abstract class GuiContainerNPCInterface2 extends GuiContainerNPCInterface
{
    private ResourceLocation background;
    private ResourceLocation defaultBackground;
    private GuiNpcMenu menu;
    public int menuYOffset;
    
    public GuiContainerNPCInterface2(final EntityNPCInterface npc, final Container cont) {
        this(npc, cont, -1);
    }
    
    public GuiContainerNPCInterface2(final EntityNPCInterface npc, final Container cont, final int activeMenu) {
        super(npc, cont);
        this.background = new ResourceLocation("customnpcs", "textures/gui/menubg.png");
        this.defaultBackground = new ResourceLocation("customnpcs", "textures/gui/menubg.png");
        this.menuYOffset = 0;
        this.field_146999_f = 420;
        this.menu = new GuiNpcMenu((GuiScreen)this, activeMenu, npc);
        this.title = "";
    }
    
    public void setBackground(final String texture) {
        this.background = ((texture == null) ? null : new ResourceLocation("customnpcs", "textures/gui/" + texture));
    }
    
    public void setDefaeultBackground(final String texture) {
        this.defaultBackground = ((texture == null) ? null : new ResourceLocation("customnpcs", "textures/gui/" + texture));
    }
    
    @Override
    public ResourceLocation getResource(final String texture) {
        return new ResourceLocation("customnpcs", "textures/gui/" + texture);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.menu.initGui(this.field_147003_i, this.field_147009_r + this.menuYOffset, this.field_146999_f);
    }
    
    @Override
    protected void func_73864_a(final int i, final int j, final int k) throws IOException {
        super.func_73864_a(i, j, k);
        if (!this.hasSubGui()) {
            this.menu.mouseClicked(i, j, k);
        }
    }
    
    public void delete() {
        this.npc.delete();
        this.displayGuiScreen(null);
        this.field_146297_k.func_71381_h();
    }
    
    @Override
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.drawGuiBackground(partialTicks, mouseX, mouseY);
        this.drawGuiMenu(partialTicks, mouseX, mouseY);
        super.func_146976_a(partialTicks, mouseX, mouseY);
    }
    
    protected void drawGuiBackground(final float partialTicks, final int mouseX, final int mouseY) {
        this.func_146276_q_();
        if (this.background != null) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146297_k.field_71446_o.func_110577_a(this.background);
            this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, 256, 256);
        }
        if (this.defaultBackground != null) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146297_k.field_71446_o.func_110577_a(this.defaultBackground);
            this.func_73729_b(this.field_147003_i + this.field_146999_f - 200, this.field_147009_r, 26, 0, 200, 220);
        }
    }
    
    protected void drawGuiMenu(final float partialTicks, final int mouseX, final int mouseY) {
        this.menu.drawElements(this.field_146289_q, mouseX, mouseY, this.field_146297_k, partialTicks);
    }
}
