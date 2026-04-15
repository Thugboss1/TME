// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import com.google.common.collect.Lists;
import hellfirepvp.modularmachinery.client.util.EnergyDisplayUtil;
import net.minecraft.entity.player.EntityPlayer;
import hellfirepvp.modularmachinery.common.tiles.base.TileEnergyHatch;
import net.minecraft.util.ResourceLocation;
import hellfirepvp.modularmachinery.common.container.ContainerEnergyHatch;

public class GuiContainerEnergyHatch extends GuiContainerBase<ContainerEnergyHatch>
{
    public static final ResourceLocation TEXTURES_ENERGY_HATCH;
    private TileEnergyHatch energyHatch;
    
    public GuiContainerEnergyHatch(final TileEnergyHatch tileFluidTank, final EntityPlayer opening) {
        super(new ContainerEnergyHatch(tileFluidTank, opening));
        this.energyHatch = tileFluidTank;
    }
    
    @Override
    protected void setWidthHeight() {
    }
    
    protected void func_191948_b(final int x, final int z) {
        super.func_191948_b(x, z);
        final int offsetX = (this.field_146294_l - this.field_146999_f) / 2;
        final int offsetZ = (this.field_146295_m - this.field_147000_g) / 2;
        if (x >= 15 + offsetX && x <= 35 + offsetX && z >= 10 + offsetZ && z <= 71 + offsetZ) {
            final long currentEnergy = EnergyDisplayUtil.type.formatEnergyForDisplay(this.energyHatch.getCurrentEnergy());
            final long maxEnergy = EnergyDisplayUtil.type.formatEnergyForDisplay(this.energyHatch.getMaxEnergy());
            final List<String> text = Lists.newArrayList();
            text.add(I18n.func_135052_a("tooltip.energyhatch.charge", new Object[] { String.valueOf(currentEnergy), String.valueOf(maxEnergy), I18n.func_135052_a(EnergyDisplayUtil.type.getUnlocalizedFormat(), new Object[0]) }));
            final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
            this.drawHoveringText((List)text, x, z, (font == null) ? this.field_146289_q : font);
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        final float percFilled = this.energyHatch.getCurrentEnergy() / (float)this.energyHatch.getMaxEnergy();
        final int pxFilled = MathHelper.func_76123_f(percFilled * 61.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiContainerEnergyHatch.TEXTURES_ENERGY_HATCH);
        this.func_73729_b(15, 71 - pxFilled, 196, 61 - pxFilled, 20, pxFilled);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiContainerEnergyHatch.TEXTURES_ENERGY_HATCH);
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    static {
        TEXTURES_ENERGY_HATCH = new ResourceLocation("modularmachinery", "textures/gui/guibar.png");
    }
}
