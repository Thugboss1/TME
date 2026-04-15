// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.player;

import noppes.npcs.client.CustomNpcResourceListener;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.controllers.RecipeController;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.inventory.Container;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.containers.ContainerCarpentryBench;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.gui.util.GuiContainerNPCInterface;

public class GuiNpcCarpentryBench extends GuiContainerNPCInterface
{
    private final ResourceLocation resource;
    private ContainerCarpentryBench container;
    private GuiNpcButton button;
    
    public GuiNpcCarpentryBench(final ContainerCarpentryBench container) {
        super(null, container);
        this.resource = new ResourceLocation("customnpcs", "textures/gui/carpentry.png");
        this.container = container;
        this.title = "";
        this.field_146291_p = false;
        this.closeOnEsc = true;
        this.field_147000_g = 180;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addButton(this.button = new GuiNpcButton(0, this.field_147003_i + 158, this.field_147009_r + 4, 12, 20, "..."));
    }
    
    @Override
    public void buttonEvent(final GuiButton guibutton) {
        this.displayGuiScreen(new GuiRecipes());
    }
    
    @Override
    protected void func_146976_a(final float f, final int i, final int j) {
        this.button.field_146124_l = (RecipeController.instance != null && !RecipeController.instance.anvilRecipes.isEmpty());
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(this.resource);
        final int l = (this.field_146294_l - this.field_146999_f) / 2;
        final int i2 = (this.field_146295_m - this.field_147000_g) / 2;
        final String title = I18n.func_74838_a("tile.npccarpentybench.name");
        this.func_73729_b(l, i2, 0, 0, this.field_146999_f, this.field_147000_g);
        super.func_146976_a(f, i, j);
        this.field_146289_q.func_78276_b(title, this.field_147003_i + 4, this.field_147009_r + 4, CustomNpcResourceListener.DefaultTextColor);
        this.field_146289_q.func_78276_b(I18n.func_74838_a("container.inventory"), this.field_147003_i + 4, this.field_147009_r + 87, CustomNpcResourceListener.DefaultTextColor);
    }
    
    @Override
    public void save() {
    }
}
