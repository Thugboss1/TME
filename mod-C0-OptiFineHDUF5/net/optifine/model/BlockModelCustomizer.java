// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.model;

import com.google.common.collect.ImmutableList;
import net.optifine.NaturalTextures;
import net.optifine.ConnectedTextures;
import net.optifine.BetterGrass;
import net.optifine.SmartLeaves;
import net.optifine.render.RenderEnv;
import java.util.List;

public class BlockModelCustomizer
{
    private static final List<bvp> NO_QUADS;
    
    public static cfy getRenderModel(cfy modelIn, final awt stateIn, final RenderEnv renderEnv) {
        if (renderEnv.isSmartLeaves()) {
            modelIn = SmartLeaves.getLeavesModel(modelIn, stateIn);
        }
        return modelIn;
    }
    
    public static List<bvp> getRenderQuads(List<bvp> quads, final amy worldIn, final awt stateIn, final et posIn, final fa enumfacing, final amm layer, final long rand, final RenderEnv renderEnv) {
        if (enumfacing != null) {
            if (renderEnv.isSmartLeaves() && SmartLeaves.isSameLeaves(worldIn.o(posIn.a(enumfacing)), stateIn)) {
                return BlockModelCustomizer.NO_QUADS;
            }
            if (!renderEnv.isBreakingAnimation(quads) && Config.isBetterGrass()) {
                quads = BetterGrass.getFaceQuads(worldIn, stateIn, posIn, enumfacing, quads);
            }
        }
        final List<bvp> quadsNew = renderEnv.getListQuadsCustomizer();
        quadsNew.clear();
        for (int i = 0; i < quads.size(); ++i) {
            final bvp quad = quads.get(i);
            final bvp[] quadArr = getRenderQuads(quad, worldIn, stateIn, posIn, enumfacing, rand, renderEnv);
            if (i == 0 && quads.size() == 1 && quadArr.length == 1 && quadArr[0] == quad && quad.getQuadEmissive() == null) {
                return quads;
            }
            for (int q = 0; q < quadArr.length; ++q) {
                final bvp quadSingle = quadArr[q];
                quadsNew.add(quadSingle);
                if (quadSingle.getQuadEmissive() != null) {
                    renderEnv.getListQuadsOverlay(getEmissiveLayer(layer)).addQuad(quadSingle.getQuadEmissive(), stateIn);
                    renderEnv.setOverlaysRendered(true);
                }
            }
        }
        return quadsNew;
    }
    
    private static amm getEmissiveLayer(final amm layer) {
        if (layer == null || layer == amm.a) {
            return amm.b;
        }
        return layer;
    }
    
    private static bvp[] getRenderQuads(bvp quad, final amy worldIn, final awt stateIn, final et posIn, final fa enumfacing, final long rand, final RenderEnv renderEnv) {
        if (renderEnv.isBreakingAnimation(quad)) {
            return renderEnv.getArrayQuadsCtm(quad);
        }
        final bvp quadOriginal = quad;
        if (Config.isConnectedTextures()) {
            final bvp[] quads = ConnectedTextures.getConnectedTexture(worldIn, stateIn, posIn, quad, renderEnv);
            if (quads.length != 1 || quads[0] != quad) {
                return quads;
            }
        }
        if (Config.isNaturalTextures()) {
            quad = NaturalTextures.getNaturalTexture(posIn, quad);
            if (quad != quadOriginal) {
                return renderEnv.getArrayQuadsCtm(quad);
            }
        }
        return renderEnv.getArrayQuadsCtm(quad);
    }
    
    static {
        NO_QUADS = (List)ImmutableList.of();
    }
}
