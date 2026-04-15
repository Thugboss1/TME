// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render;

import net.minecraft.block.Block;
import java.util.HashMap;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.init.Blocks;
import java.util.Iterator;
import java.util.List;
import mekanism.api.Coord4D;
import java.util.ArrayList;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.common.tile.TileEntityDigitalMiner;
import java.util.Map;
import net.minecraft.client.Minecraft;

public final class MinerVisualRenderer
{
    private static final double offset = 0.01;
    private static Minecraft mc;
    private static Map<MinerRenderData, MekanismRenderer.DisplayInteger> cachedVisuals;
    
    public static void render(final TileEntityDigitalMiner miner) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)getX(miner.func_174877_v().func_177958_n()), (float)getY(miner.func_174877_v().func_177956_o()), (float)getZ(miner.func_174877_v().func_177952_p()));
        GlStateManager.func_179103_j(7425);
        GlStateManager.func_179118_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow();
        GlStateManager.func_179089_o();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.8f);
        MinerVisualRenderer.mc.func_110434_K().func_110577_a(TextureMap.field_110575_b);
        getList(new MinerRenderData(miner)).render();
        MekanismRenderer.resetColor();
        GlStateManager.func_179129_p();
        MekanismRenderer.disableGlow(glowInfo);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179121_F();
    }
    
    private static MekanismRenderer.DisplayInteger getList(final MinerRenderData data) {
        if (MinerVisualRenderer.cachedVisuals.containsKey(data)) {
            return MinerVisualRenderer.cachedVisuals.get(data);
        }
        final MekanismRenderer.DisplayInteger display = MekanismRenderer.DisplayInteger.createAndStart();
        MinerVisualRenderer.cachedVisuals.put(data, display);
        final List<MekanismRenderer.Model3D> models = new ArrayList<MekanismRenderer.Model3D>();
        if (data.radius <= 64) {
            for (int x = -data.radius; x <= data.radius; ++x) {
                for (int y = data.minY - data.yCoord; y <= data.maxY - data.yCoord; ++y) {
                    for (int z = -data.radius; z <= data.radius; ++z) {
                        if (x == -data.radius || x == data.radius || y == data.minY - data.yCoord || y == data.maxY - data.yCoord || z == -data.radius || z == data.radius) {
                            models.add(createModel(new Coord4D(x, y, z, MinerVisualRenderer.mc.field_71441_e.field_73011_w.getDimension())));
                        }
                    }
                }
            }
        }
        for (final MekanismRenderer.Model3D model : models) {
            MekanismRenderer.renderObject(model);
        }
        MekanismRenderer.DisplayInteger.endList();
        return display;
    }
    
    private static MekanismRenderer.Model3D createModel(final Coord4D rel) {
        final MekanismRenderer.Model3D toReturn = new MekanismRenderer.Model3D();
        toReturn.setBlockBounds(rel.x + 0.4, rel.y + 0.4, rel.z + 0.4, rel.x + 0.6, rel.y + 0.6, rel.z + 0.6);
        toReturn.baseBlock = (Block)Blocks.field_150355_j;
        toReturn.setTexture(MekanismRenderer.whiteIcon);
        return toReturn;
    }
    
    private static double getX(final int x) {
        return x - TileEntityRendererDispatcher.field_147554_b;
    }
    
    private static double getY(final int y) {
        return y - TileEntityRendererDispatcher.field_147555_c;
    }
    
    private static double getZ(final int z) {
        return z - TileEntityRendererDispatcher.field_147552_d;
    }
    
    static {
        MinerVisualRenderer.mc = Minecraft.func_71410_x();
        MinerVisualRenderer.cachedVisuals = new HashMap<MinerRenderData, MekanismRenderer.DisplayInteger>();
    }
    
    public static class MinerRenderData
    {
        public int minY;
        public int maxY;
        public int radius;
        public int yCoord;
        
        public MinerRenderData(final int min, final int max, final int rad, final int y) {
            this.minY = min;
            this.maxY = max;
            this.radius = rad;
            this.yCoord = y;
        }
        
        public MinerRenderData(final TileEntityDigitalMiner miner) {
            this(miner.minY, miner.maxY, miner.getRadius(), miner.func_174877_v().func_177956_o());
        }
        
        @Override
        public boolean equals(final Object data) {
            return data instanceof MinerRenderData && ((MinerRenderData)data).minY == this.minY && ((MinerRenderData)data).maxY == this.maxY && ((MinerRenderData)data).radius == this.radius && ((MinerRenderData)data).yCoord == this.yCoord;
        }
        
        @Override
        public int hashCode() {
            int code = 1;
            code = 31 * code + this.minY;
            code = 31 * code + this.maxY;
            code = 31 * code + this.radius;
            code = 31 * code + this.yCoord;
            return code;
        }
    }
}
