// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.transmitter;

import net.minecraft.block.Block;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import mekanism.common.tile.transmitter.TileEntityTransmitter;
import mekanism.common.ColourRGBA;
import net.minecraft.init.Blocks;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.renderer.Tessellator;
import mekanism.common.tile.transmitter.TileEntitySidedPipe;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.common.transmitters.grid.FluidNetwork;
import mekanism.common.config.MekanismConfig;
import mekanism.client.render.MekanismRenderer;
import mekanism.client.render.FluidRenderMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import mekanism.common.tile.transmitter.TileEntityMechanicalPipe;

public class RenderMechanicalPipe extends RenderTransmitterBase<TileEntityMechanicalPipe>
{
    private static final int stages = 100;
    private static final double height = 0.45;
    private static final double offset = 0.015;
    private static Int2ObjectMap<FluidRenderMap<MekanismRenderer.DisplayInteger[]>> cachedLiquids;
    
    public static void onStitch() {
        RenderMechanicalPipe.cachedLiquids.clear();
    }
    
    public void render(final TileEntityMechanicalPipe pipe, final double x, final double y, final double z, final float partialTick, final int destroyStage, final float alpha) {
        if (MekanismConfig.current().client.opaqueTransmitters.val()) {
            return;
        }
        float targetScale;
        Fluid fluid;
        FluidStack fluidStack;
        if (pipe.getTransmitter().hasTransmitterNetwork()) {
            final FluidNetwork network = pipe.getTransmitter().getTransmitterNetwork();
            targetScale = network.fluidScale;
            fluid = network.refFluid;
            fluidStack = network.buffer;
        }
        else {
            targetScale = pipe.buffer.getFluidAmount() / (float)pipe.buffer.getCapacity();
            fluidStack = pipe.getBuffer();
            fluid = ((fluidStack == null) ? null : fluidStack.getFluid());
        }
        if (Math.abs(pipe.currentScale - targetScale) > 0.01) {
            pipe.currentScale = (12.0f * pipe.currentScale + targetScale) / 13.0f;
        }
        else {
            pipe.currentScale = targetScale;
        }
        final float scale = Math.min(pipe.currentScale, 1.0f);
        if (scale > 0.01 && fluid != null) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179089_o();
            GlStateManager.func_179140_f();
            MekanismRenderer.GlowInfo glowInfo;
            if (fluidStack != null) {
                glowInfo = MekanismRenderer.enableGlow(fluidStack);
                MekanismRenderer.color(fluidStack);
            }
            else {
                glowInfo = MekanismRenderer.enableGlow(fluid);
                MekanismRenderer.color(fluid);
            }
            this.func_147499_a(TextureMap.field_110575_b);
            GlStateManager.func_179109_b((float)x, (float)y, (float)z);
            final boolean gas = (fluidStack == null) ? fluid.isGaseous() : fluid.isGaseous(fluidStack);
            for (final EnumFacing side : EnumFacing.field_82609_l) {
                if (pipe.getConnectionType(side) == TileEntitySidedPipe.ConnectionType.NORMAL) {
                    this.renderDisplayLists(this.getListAndRender(side, fluidStack), scale, gas);
                }
                else if (pipe.getConnectionType(side) != TileEntitySidedPipe.ConnectionType.NONE) {
                    GlStateManager.func_179109_b(0.5f, 0.5f, 0.5f);
                    final Tessellator tessellator = Tessellator.func_178181_a();
                    final BufferBuilder worldRenderer = tessellator.func_178180_c();
                    if (this.renderFluidInOut(worldRenderer, side, pipe)) {
                        tessellator.func_78381_a();
                    }
                    GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
                }
            }
            this.renderDisplayLists(this.getListAndRender(null, fluidStack), scale, gas);
            MekanismRenderer.resetColor();
            MekanismRenderer.disableGlow(glowInfo);
            GlStateManager.func_179145_e();
            GlStateManager.func_179129_p();
            GlStateManager.func_179121_F();
        }
    }
    
    private void renderDisplayLists(final MekanismRenderer.DisplayInteger[] displayLists, final float scale, final boolean gas) {
        if (displayLists != null) {
            if (gas) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, scale);
                displayLists[99].render();
                MekanismRenderer.resetColor();
            }
            else {
                displayLists[Math.max(3, (int)(scale * 99.0f))].render();
            }
        }
    }
    
    private MekanismRenderer.DisplayInteger[] getListAndRender(final EnumFacing side, final FluidStack fluid) {
        if (fluid == null) {
            return null;
        }
        final int sideOrdinal = (side != null) ? side.ordinal() : 6;
        if (RenderMechanicalPipe.cachedLiquids.containsKey(sideOrdinal) && ((FluidRenderMap)RenderMechanicalPipe.cachedLiquids.get(sideOrdinal)).containsKey((Object)fluid)) {
            return (MekanismRenderer.DisplayInteger[])((FluidRenderMap)RenderMechanicalPipe.cachedLiquids.get(sideOrdinal)).get((Object)fluid);
        }
        final MekanismRenderer.Model3D toReturn = new MekanismRenderer.Model3D();
        toReturn.baseBlock = (Block)Blocks.field_150355_j;
        toReturn.setTexture(MekanismRenderer.getFluidTexture(fluid, MekanismRenderer.FluidType.STILL));
        if (side != null) {
            toReturn.setSideRender(side, false);
            toReturn.setSideRender(side.func_176734_d(), false);
        }
        final MekanismRenderer.DisplayInteger[] displays = new MekanismRenderer.DisplayInteger[100];
        if (RenderMechanicalPipe.cachedLiquids.containsKey(sideOrdinal)) {
            ((FluidRenderMap)RenderMechanicalPipe.cachedLiquids.get(sideOrdinal)).put((Object)fluid, (Object)displays);
        }
        else {
            final FluidRenderMap<MekanismRenderer.DisplayInteger[]> map = new FluidRenderMap<MekanismRenderer.DisplayInteger[]>();
            map.put((Object)fluid, (Object)displays);
            RenderMechanicalPipe.cachedLiquids.put(sideOrdinal, (Object)map);
        }
        for (int i = 0; i < 100; ++i) {
            displays[i] = MekanismRenderer.DisplayInteger.createAndStart();
            switch (sideOrdinal) {
                case 6: {
                    toReturn.minX = 0.265;
                    toReturn.minY = 0.265;
                    toReturn.minZ = 0.265;
                    toReturn.maxX = 0.735;
                    toReturn.maxY = 0.265 + i / 100.0f * 0.45;
                    toReturn.maxZ = 0.735;
                    break;
                }
                case 0: {
                    toReturn.minX = 0.5 - i / 100.0f * 0.45 / 2.0;
                    toReturn.minY = 0.0;
                    toReturn.minZ = 0.5 - i / 100.0f * 0.45 / 2.0;
                    toReturn.maxX = 0.5 + i / 100.0f * 0.45 / 2.0;
                    toReturn.maxY = 0.265;
                    toReturn.maxZ = 0.5 + i / 100.0f * 0.45 / 2.0;
                    break;
                }
                case 1: {
                    toReturn.minX = 0.5 - i / 100.0f * 0.45 / 2.0;
                    toReturn.minY = 0.235 + i / 100.0f * 0.45;
                    toReturn.minZ = 0.5 - i / 100.0f * 0.45 / 2.0;
                    toReturn.maxX = 0.5 + i / 100.0f * 0.45 / 2.0;
                    toReturn.maxY = 1.0;
                    toReturn.maxZ = 0.5 + i / 100.0f * 0.45 / 2.0;
                    break;
                }
                case 2: {
                    toReturn.minX = 0.265;
                    toReturn.minY = 0.265;
                    toReturn.minZ = 0.0;
                    toReturn.maxX = 0.735;
                    toReturn.maxY = 0.265 + i / 100.0f * 0.45;
                    toReturn.maxZ = 0.265;
                    break;
                }
                case 3: {
                    toReturn.minX = 0.265;
                    toReturn.minY = 0.265;
                    toReturn.minZ = 0.735;
                    toReturn.maxX = 0.735;
                    toReturn.maxY = 0.265 + i / 100.0f * 0.45;
                    toReturn.maxZ = 1.0;
                    break;
                }
                case 4: {
                    toReturn.minX = 0.0;
                    toReturn.minY = 0.265;
                    toReturn.minZ = 0.265;
                    toReturn.maxX = 0.265;
                    toReturn.maxY = 0.265 + i / 100.0f * 0.45;
                    toReturn.maxZ = 0.735;
                    break;
                }
                case 5: {
                    toReturn.minX = 0.735;
                    toReturn.minY = 0.265;
                    toReturn.minZ = 0.265;
                    toReturn.maxX = 1.0;
                    toReturn.maxY = 0.265 + i / 100.0f * 0.45;
                    toReturn.maxZ = 0.735;
                    break;
                }
            }
            MekanismRenderer.renderObject(toReturn);
            MekanismRenderer.DisplayInteger.endList();
        }
        return displays;
    }
    
    public boolean renderFluidInOut(final BufferBuilder renderer, final EnumFacing side, final TileEntityMechanicalPipe pipe) {
        if (pipe != null && pipe.getTransmitter() != null && pipe.getTransmitter().getTransmitterNetwork() != null) {
            this.func_147499_a(TextureMap.field_110575_b);
            final FluidNetwork fn = pipe.getTransmitter().getTransmitterNetwork();
            TextureAtlasSprite tex;
            if (fn.buffer != null) {
                tex = MekanismRenderer.getFluidTexture(fn.buffer, MekanismRenderer.FluidType.STILL);
            }
            else {
                tex = MekanismRenderer.getBaseFluidTexture(fn.refFluid, MekanismRenderer.FluidType.STILL);
            }
            final int color = (fn.buffer != null) ? fn.buffer.getFluid().getColor(fn.buffer) : fn.refFluid.getColor();
            final ColourRGBA c = new ColourRGBA(1.0, 1.0, 1.0, pipe.currentScale);
            if (color != -1) {
                c.setRGBFromInt(color);
            }
            this.renderTransparency(renderer, tex, this.getModelForSide(pipe, side), c);
            return true;
        }
        return false;
    }
    
    static {
        RenderMechanicalPipe.cachedLiquids = (Int2ObjectMap<FluidRenderMap<MekanismRenderer.DisplayInteger[]>>)new Int2ObjectArrayMap(7);
    }
}
