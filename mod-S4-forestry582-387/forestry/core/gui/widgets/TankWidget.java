// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.widgets;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.core.IToolPipette;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import forestry.core.fluids.StandardTank;
import forestry.core.gui.tooltips.ToolTip;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nullable;
import net.minecraft.inventory.Container;
import forestry.farming.gui.ContainerFarm;
import forestry.core.gui.IContainerLiquidTanks;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class TankWidget extends Widget
{
    private int overlayTexX;
    private int overlayTexY;
    private int slot;
    protected boolean drawOverlay;
    
    public TankWidget(final WidgetManager manager, final int xPos, final int yPos, final int slot) {
        super(manager, xPos, yPos);
        this.overlayTexX = 176;
        this.overlayTexY = 0;
        this.slot = 0;
        this.drawOverlay = true;
        this.slot = slot;
        this.height = 58;
    }
    
    public TankWidget setOverlayOrigin(final int x, final int y) {
        this.overlayTexX = x;
        this.overlayTexY = y;
        return this;
    }
    
    @Nullable
    public IFluidTank getTank() {
        final Container container = this.manager.gui.field_147002_h;
        if (container instanceof IContainerLiquidTanks) {
            return ((IContainerLiquidTanks)container).getTank(this.slot);
        }
        if (container instanceof ContainerFarm) {
            return ((ContainerFarm)container).getTank(this.slot);
        }
        return null;
    }
    
    @Override
    public void draw(final int startX, final int startY) {
        GlStateManager.func_179084_k();
        final IFluidTank tank = this.getTank();
        if (tank == null || tank.getCapacity() <= 0) {
            return;
        }
        final FluidStack contents = tank.getFluid();
        final Minecraft minecraft = Minecraft.func_71410_x();
        final TextureManager textureManager = minecraft.func_110434_K();
        if (contents != null && contents.amount > 0 && contents.getFluid() != null) {
            final Fluid fluid = contents.getFluid();
            if (fluid != null) {
                final TextureMap textureMapBlocks = minecraft.func_147117_R();
                final ResourceLocation fluidStill = fluid.getStill();
                TextureAtlasSprite fluidStillSprite = null;
                if (fluidStill != null) {
                    fluidStillSprite = textureMapBlocks.getTextureExtry(fluidStill.toString());
                }
                if (fluidStillSprite == null) {
                    fluidStillSprite = textureMapBlocks.func_174944_f();
                }
                final int fluidColor = fluid.getColor(contents);
                int scaledAmount = contents.amount * this.height / tank.getCapacity();
                if (contents.amount > 0 && scaledAmount < 1) {
                    scaledAmount = 1;
                }
                if (scaledAmount > this.height) {
                    scaledAmount = this.height;
                }
                textureManager.func_110577_a(TextureMap.field_110575_b);
                setGLColorFromInt(fluidColor);
                final int xTileCount = this.width / 16;
                final int xRemainder = this.width - xTileCount * 16;
                final int yTileCount = scaledAmount / 16;
                final int yRemainder = scaledAmount - yTileCount * 16;
                final int yStart = startY + this.height;
                for (int xTile = 0; xTile <= xTileCount; ++xTile) {
                    for (int yTile = 0; yTile <= yTileCount; ++yTile) {
                        final int width = (xTile == xTileCount) ? xRemainder : 16;
                        final int height = (yTile == yTileCount) ? yRemainder : 16;
                        final int x = startX + xTile * 16;
                        final int y = yStart - (yTile + 1) * 16;
                        if (width > 0 && height > 0) {
                            final int maskTop = 16 - height;
                            final int maskRight = 16 - width;
                            drawFluidTexture(x + this.xPos, y + this.yPos, fluidStillSprite, maskTop, maskRight, 100.0);
                        }
                    }
                }
            }
        }
        if (this.drawOverlay) {
            GlStateManager.func_179141_d();
            GlStateManager.func_179097_i();
            textureManager.func_110577_a(this.manager.gui.textureFile);
            this.manager.gui.func_73729_b(startX + this.xPos, startY + this.yPos, this.overlayTexX, this.overlayTexY, 16, 60);
            GlStateManager.func_179126_j();
            GlStateManager.func_179118_c();
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        final IFluidTank tank = this.getTank();
        if (!(tank instanceof StandardTank)) {
            return null;
        }
        final StandardTank standardTank = (StandardTank)tank;
        return standardTank.getToolTip();
    }
    
    private static void setGLColorFromInt(final int color) {
        final float red = (color >> 16 & 0xFF) / 255.0f;
        final float green = (color >> 8 & 0xFF) / 255.0f;
        final float blue = (color & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(red, green, blue, 1.0f);
    }
    
    private static void drawFluidTexture(final double xCoord, final double yCoord, final TextureAtlasSprite textureSprite, final int maskTop, final int maskRight, final double zLevel) {
        final double uMin = textureSprite.func_94209_e();
        double uMax = textureSprite.func_94212_f();
        final double vMin = textureSprite.func_94206_g();
        double vMax = textureSprite.func_94210_h();
        uMax -= maskRight / 16.0 * (uMax - uMin);
        vMax -= maskTop / 16.0 * (vMax - vMin);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(xCoord, yCoord + 16.0, zLevel).func_187315_a(uMin, vMax).func_181675_d();
        buffer.func_181662_b(xCoord + 16.0 - maskRight, yCoord + 16.0, zLevel).func_187315_a(uMax, vMax).func_181675_d();
        buffer.func_181662_b(xCoord + 16.0 - maskRight, yCoord + maskTop, zLevel).func_187315_a(uMax, vMin).func_181675_d();
        buffer.func_181662_b(xCoord, yCoord + maskTop, zLevel).func_187315_a(uMin, vMin).func_181675_d();
        tessellator.func_78381_a();
    }
    
    @Override
    public void handleMouseClick(final int mouseX, final int mouseY, final int mouseButton) {
        final EntityPlayer player = (EntityPlayer)this.manager.minecraft.field_71439_g;
        final ItemStack itemstack = player.field_71071_by.func_70445_o();
        if (itemstack.func_190926_b()) {
            return;
        }
        final Item held = itemstack.func_77973_b();
        final Container container = this.manager.gui.field_147002_h;
        if (held instanceof IToolPipette && container instanceof IContainerLiquidTanks) {
            ((IContainerLiquidTanks)container).handlePipetteClickClient(this.slot, player);
        }
    }
}
