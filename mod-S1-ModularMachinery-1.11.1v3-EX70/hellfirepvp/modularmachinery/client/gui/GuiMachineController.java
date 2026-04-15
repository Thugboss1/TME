// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client.gui;

import hellfirepvp.modularmachinery.common.machine.DynamicMachine;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.client.model.animation.Animation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import hellfirepvp.modularmachinery.common.tiles.TileMachineController;
import net.minecraft.util.ResourceLocation;
import hellfirepvp.modularmachinery.common.container.ContainerController;

public class GuiMachineController extends GuiContainerBase<ContainerController>
{
    public static final ResourceLocation TEXTURES_CONTROLLER;
    private TileMachineController controller;
    
    public GuiMachineController(final TileMachineController controller, final EntityPlayer opening) {
        super(new ContainerController(controller, opening));
        this.controller = controller;
    }
    
    @Override
    protected void setWidthHeight() {
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        GlStateManager.func_179094_E();
        final double scale = 0.72;
        GlStateManager.func_179139_a(scale, scale, scale);
        final int offsetX = 12;
        int offsetY = 12;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final FontRenderer fr = this.field_146289_q;
        final int redstone = this.controller.func_145831_w().func_175676_y(this.controller.func_174877_v());
        if (redstone > 0) {
            final String drawnStop = I18n.func_135052_a("gui.controller.status.redstone_stopped", new Object[0]);
            final List<String> out = fr.func_78271_c(drawnStop, MathHelper.func_76128_c(135.0 * (1.0 / scale)));
            for (final String draw : out) {
                offsetY += 10;
                fr.func_78276_b(draw, offsetX, offsetY, 16777215);
                offsetY += 10;
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179121_F();
            return;
        }
        final DynamicMachine machine = this.controller.getBlueprintMachine();
        if (machine != null) {
            final String drawnHead = I18n.func_135052_a("gui.controller.blueprint", new Object[] { "" });
            final List<String> out2 = fr.func_78271_c(machine.getLocalizedName(), MathHelper.func_76128_c(135.0 * (1.0 / scale)));
            fr.func_78276_b(drawnHead, offsetX, offsetY, 16777215);
            for (final String draw2 : out2) {
                offsetY += 10;
                fr.func_78276_b(draw2, offsetX, offsetY, 16777215);
            }
            offsetY += 15;
        }
        else {
            final String drawnHead = I18n.func_135052_a("gui.controller.blueprint", new Object[] { I18n.func_135052_a("gui.controller.blueprint.none", new Object[0]) });
            fr.func_78276_b(drawnHead, offsetX, offsetY, 16777215);
            offsetY += 15;
        }
        final DynamicMachine found = this.controller.getFoundMachine();
        if (found != null) {
            final String drawnHead2 = I18n.func_135052_a("gui.controller.structure", new Object[] { "" });
            final List<String> out3 = fr.func_78271_c(found.getLocalizedName(), MathHelper.func_76128_c(135.0 * (1.0 / scale)));
            fr.func_78276_b(drawnHead2, offsetX, offsetY, 16777215);
            for (final String draw3 : out3) {
                offsetY += 10;
                fr.func_78276_b(draw3, offsetX, offsetY, 16777215);
            }
            offsetY += 15;
        }
        else {
            final String drawnHead2 = I18n.func_135052_a("gui.controller.structure", new Object[] { I18n.func_135052_a("gui.controller.structure.none", new Object[0]) });
            fr.func_78276_b(drawnHead2, offsetX, offsetY, 16777215);
            offsetY += 15;
        }
        final String status = I18n.func_135052_a("gui.controller.status", new Object[0]);
        fr.func_78276_b(status, offsetX, offsetY, 16777215);
        final String statusKey = this.controller.getCraftingStatus().getUnlocMessage();
        final List<String> out4 = fr.func_78271_c(I18n.func_135052_a(statusKey, new Object[0]), MathHelper.func_76128_c(135.0 * (1.0 / scale)));
        for (final String draw4 : out4) {
            offsetY += 10;
            fr.func_78276_b(draw4, offsetX, offsetY, 16777215);
        }
        offsetY += 15;
        if (this.controller.hasActiveRecipe()) {
            int percProgress = MathHelper.func_76141_d(this.controller.getCurrentActiveRecipeProgress(Animation.getPartialTickTime()) * 100.0f);
            percProgress = MathHelper.func_76125_a(percProgress, 0, 100);
            final String progressStr = I18n.func_135052_a("gui.controller.status.crafting.progress", new Object[] { percProgress + "%" });
            fr.func_78276_b(progressStr, offsetX, offsetY, 16777215);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiMachineController.TEXTURES_CONTROLLER);
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    static {
        TEXTURES_CONTROLLER = new ResourceLocation("modularmachinery", "textures/gui/guicontroller.png");
    }
}
