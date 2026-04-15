// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client.gui;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.common.Optional;
import mekanism.api.gas.GasStack;
import hellfirepvp.modularmachinery.common.util.HybridGasTank;
import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import com.google.common.collect.Lists;
import hellfirepvp.modularmachinery.common.base.Mods;
import java.io.IOException;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import hellfirepvp.modularmachinery.common.network.PktInteractFluidTankGui;
import hellfirepvp.modularmachinery.ModularMachinery;
import net.minecraft.entity.player.EntityPlayer;
import hellfirepvp.modularmachinery.common.tiles.base.TileFluidTank;
import net.minecraft.util.ResourceLocation;
import hellfirepvp.modularmachinery.common.container.ContainerFluidHatch;

public class GuiContainerFluidHatch extends GuiContainerBase<ContainerFluidHatch>
{
    public static final ResourceLocation TEXTURES_FLUID_HATCH;
    private TileFluidTank tank;
    
    public GuiContainerFluidHatch(final TileFluidTank tileFluidTank, final EntityPlayer opening) {
        super(new ContainerFluidHatch(tileFluidTank, opening));
        this.tank = tileFluidTank;
    }
    
    @Override
    protected void setWidthHeight() {
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        final int offsetX = (this.field_146294_l - this.field_146999_f) / 2;
        final int offsetZ = (this.field_146295_m - this.field_147000_g) / 2;
        if (mouseButton == 0 && mouseX >= 15 + offsetX && mouseX <= 35 + offsetX && mouseY >= 10 + offsetZ && mouseY <= 71 + offsetZ) {
            final ItemStack held = this.field_146297_k.field_71439_g.field_71071_by.func_70445_o();
            if (!held.func_190926_b()) {
                ModularMachinery.NET_CHANNEL.sendToServer((IMessage)new PktInteractFluidTankGui());
            }
        }
    }
    
    protected void func_191948_b(final int x, final int z) {
        super.func_191948_b(x, z);
        final int offsetX = (this.field_146294_l - this.field_146999_f) / 2;
        final int offsetZ = (this.field_146295_m - this.field_147000_g) / 2;
        if (x >= 15 + offsetX && x <= 35 + offsetX && z >= 10 + offsetZ && z <= 71 + offsetZ) {
            if (Mods.MEKANISM.isPresent()) {
                this.drawMekTooltip(x, z);
            }
            else {
                final List<String> text = Lists.newArrayList();
                final FluidStack content = this.tank.getTank().getFluid();
                int amt;
                if (content == null || content.amount <= 0) {
                    text.add(I18n.func_135052_a("tooltip.fluidhatch.empty", new Object[0]));
                    amt = 0;
                }
                else {
                    text.add(content.getLocalizedName());
                    amt = content.amount;
                }
                text.add(I18n.func_135052_a("tooltip.fluidhatch.tank", new Object[] { String.valueOf(amt), String.valueOf(this.tank.getTank().getCapacity()) }));
                final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
                this.drawHoveringText((List)text, x, z, (font == null) ? this.field_146289_q : font);
            }
        }
    }
    
    @Optional.Method(modid = "mekanism")
    private void drawMekTooltip(final int x, final int z) {
        final List<String> text = Lists.newArrayList();
        final FluidStack content = this.tank.getTank().getFluid();
        if (content == null || content.amount <= 0) {
            if (this.tank.getTank() instanceof HybridGasTank) {
                final GasStack gasContent = ((HybridGasTank)this.tank.getTank()).getGas();
                if (gasContent == null || gasContent.amount <= 0) {
                    text.add(I18n.func_135052_a("tooltip.fluidhatch.empty", new Object[0]));
                    final int amt = 0;
                    text.add(I18n.func_135052_a("tooltip.fluidhatch.tank", new Object[] { String.valueOf(amt), String.valueOf(this.tank.getTank().getCapacity()) }));
                }
                else {
                    if (Mods.MEKANISM.isPresent()) {
                        text.add(I18n.func_135052_a("tooltip.fluidhatch.gas", new Object[0]));
                    }
                    text.add(gasContent.getGas().getLocalizedName());
                    final int amt = gasContent.amount;
                    text.add(I18n.func_135052_a("tooltip.fluidhatch.tank.gas", new Object[] { String.valueOf(amt), String.valueOf(this.tank.getTank().getCapacity()) }));
                }
            }
            else {
                text.add(I18n.func_135052_a("tooltip.fluidhatch.empty", new Object[0]));
                final int amt = 0;
                text.add(I18n.func_135052_a("tooltip.fluidhatch.tank", new Object[] { String.valueOf(amt), String.valueOf(this.tank.getTank().getCapacity()) }));
            }
        }
        else {
            if (Mods.MEKANISM.isPresent()) {
                text.add(I18n.func_135052_a("tooltip.fluidhatch.fluid", new Object[0]));
            }
            text.add(content.getLocalizedName());
            final int amt = content.amount;
            text.add(I18n.func_135052_a("tooltip.fluidhatch.tank", new Object[] { String.valueOf(amt), String.valueOf(this.tank.getTank().getCapacity()) }));
        }
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        this.drawHoveringText((List)text, x, z, (font == null) ? this.field_146289_q : font);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        final FluidStack content = this.tank.getTank().getFluid();
        if (content != null && content.amount > 0) {
            final int fluidColor = content.getFluid().getColor(content);
            final float red = (fluidColor >> 16 & 0xFF) / 255.0f;
            final float green = (fluidColor >> 8 & 0xFF) / 255.0f;
            final float blue = (fluidColor & 0xFF) / 255.0f;
            float percFilled = content.amount / (float)this.tank.getTank().getCapacity();
            percFilled = MathHelper.func_76131_a(percFilled, 0.0f, 1.0f);
            final int pxFilled = MathHelper.func_76123_f(percFilled * 61.0f);
            GlStateManager.func_179131_c(red, green, blue, 1.0f);
            final ResourceLocation rl = content.getFluid().getStill(content);
            TextureAtlasSprite tas = Minecraft.func_71410_x().func_147117_R().getTextureExtry(rl.toString());
            if (tas == null) {
                tas = Minecraft.func_71410_x().func_147117_R().func_174944_f();
            }
            this.field_146297_k.func_110434_K().func_110577_a(TextureMap.field_110575_b);
            this.func_175175_a(15, 71 - pxFilled, tas, 20, pxFilled);
        }
        else if (Mods.MEKANISM.isPresent()) {
            this.drawMekGasContent();
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiContainerFluidHatch.TEXTURES_FLUID_HATCH);
        this.func_73729_b(15, 10, 176, 0, 20, 61);
    }
    
    @Optional.Method(modid = "mekanism")
    private void drawMekGasContent() {
        if (this.tank.getTank() instanceof HybridGasTank) {
            final GasStack gasContent = ((HybridGasTank)this.tank.getTank()).getGas();
            if (gasContent != null && gasContent.amount > 0) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                float percFilled = gasContent.amount / (float)this.tank.getTank().getCapacity();
                percFilled = MathHelper.func_76131_a(percFilled, 0.0f, 1.0f);
                final int pxFilled = MathHelper.func_76123_f(percFilled * 61.0f);
                TextureAtlasSprite tas = gasContent.getGas().getSprite();
                if (tas == null) {
                    tas = Minecraft.func_71410_x().func_147117_R().func_174944_f();
                }
                this.field_146297_k.func_110434_K().func_110577_a(TextureMap.field_110575_b);
                this.func_175175_a(15, 71 - pxFilled, tas, 20, pxFilled);
            }
        }
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiContainerFluidHatch.TEXTURES_FLUID_HATCH);
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    static {
        TEXTURES_FLUID_HATCH = new ResourceLocation("modularmachinery", "textures/gui/guibar.png");
    }
}
