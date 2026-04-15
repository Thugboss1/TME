// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import mekanism.client.render.MekanismRenderer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

@SideOnly(Side.CLIENT)
public abstract class GuiEmbeddedGaugeTile<TILE extends TileEntityContainerBlock> extends GuiMekanismTile<TILE>
{
    protected GuiEmbeddedGaugeTile(final TILE tile, final Container container) {
        super(tile, container);
    }
    
    protected abstract ResourceLocation getGaugeResource();
    
    protected void displayGauge(final int xPos, final int yPos, final int scale, final FluidStack fluid) {
        this.displayGauge(xPos, yPos, scale, fluid, 0);
    }
    
    protected void displayGauge(final int xPos, final int yPos, int scale, final FluidStack fluid, final int side) {
        if (fluid == null) {
            return;
        }
        int start = 0;
        MekanismRenderer.color(fluid);
        final TextureAtlasSprite fluidTexture = MekanismRenderer.getFluidTexture(fluid, MekanismRenderer.FluidType.STILL);
        this.field_146297_k.field_71446_o.func_110577_a(TextureMap.field_110575_b);
        int renderRemaining;
        do {
            if (scale > 16) {
                renderRemaining = 16;
                scale -= 16;
            }
            else {
                renderRemaining = scale;
                scale = 0;
            }
            this.func_175175_a(this.field_147003_i + xPos, this.field_147009_r + yPos + 58 - renderRemaining - start, fluidTexture, 16, renderRemaining);
            start += 16;
        } while (renderRemaining != 0 && scale != 0);
        MekanismRenderer.resetColor();
        this.field_146297_k.field_71446_o.func_110577_a(this.getGaugeResource());
        this.func_73729_b(this.field_147003_i + xPos, this.field_147009_r + yPos, 176, (side == 0) ? 0 : 54, 16, 54);
    }
}
