// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.transmitter;

import java.util.Locale;
import net.minecraftforge.client.model.pipeline.LightUtil;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import mekanism.common.ColourRGBA;
import net.minecraft.client.renderer.BufferBuilder;
import java.util.Iterator;
import java.util.Set;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.client.model.Attributes;
import java.util.List;
import java.util.Collections;
import java.util.HashMap;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.client.model.obj.OBJLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.Map;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import java.util.function.Function;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import mekanism.common.tile.transmitter.TileEntityTransmitter;

public abstract class RenderTransmitterBase<T extends TileEntityTransmitter> extends TileEntitySpecialRenderer<T>
{
    public static Function<ResourceLocation, TextureAtlasSprite> textureGetterFlipV;
    private static OBJModel contentsModel;
    private static Map<String, IBakedModel> contentsMap;
    protected Minecraft mc;
    
    public RenderTransmitterBase() {
        this.mc = Minecraft.func_71410_x();
        if (RenderTransmitterBase.contentsModel == null) {
            try {
                RenderTransmitterBase.contentsModel = (OBJModel)OBJLoader.INSTANCE.loadModel(MekanismUtils.getResource(MekanismUtils.ResourceType.MODEL, "transmitter_contents.obj"));
            }
            catch (final Exception e) {
                throw new RuntimeException(e);
            }
            RenderTransmitterBase.contentsMap = buildModelMap(RenderTransmitterBase.contentsModel);
        }
    }
    
    public static Map<String, IBakedModel> buildModelMap(final OBJModel objModel) {
        final Map<String, IBakedModel> modelParts = new HashMap<String, IBakedModel>();
        final Set<String> keys = objModel.getMatLib().getGroups().keySet();
        if (!keys.isEmpty()) {
            for (final String key : keys) {
                if (!modelParts.containsKey(key)) {
                    modelParts.put(key, objModel.bake((IModelState)new OBJModel.OBJState((List)Collections.singletonList(key), false), Attributes.DEFAULT_BAKED_FORMAT, (Function)RenderTransmitterBase.textureGetterFlipV));
                }
            }
        }
        return modelParts;
    }
    
    public void renderTransparency(final BufferBuilder renderer, final TextureAtlasSprite icon, final IBakedModel cc, final ColourRGBA color) {
        if (!renderer.field_179010_r) {
            renderer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
        }
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            for (BakedQuad quad : cc.func_188616_a((IBlockState)null, side, 0L)) {
                quad = MekanismRenderer.iconTransform(quad, icon);
                LightUtil.renderQuadColor(renderer, quad, color.argb());
            }
        }
        for (BakedQuad quad2 : cc.func_188616_a((IBlockState)null, (EnumFacing)null, 0L)) {
            quad2 = MekanismRenderer.iconTransform(quad2, icon);
            LightUtil.renderQuadColor(renderer, quad2, color.argb());
        }
    }
    
    public IBakedModel getModelForSide(final TileEntityTransmitter part, final EnumFacing side) {
        final String sideName = side.name().toLowerCase(Locale.ROOT);
        final String typeName = part.getConnectionType(side).name().toUpperCase();
        final String name = sideName + typeName;
        return RenderTransmitterBase.contentsMap.get(name);
    }
    
    static {
        RenderTransmitterBase.textureGetterFlipV = (Function<ResourceLocation, TextureAtlasSprite>)(location -> DummyAtlasTextureFlipV.instance);
        RenderTransmitterBase.contentsMap = new HashMap<String, IBakedModel>();
    }
    
    private static class DummyAtlasTextureFlipV extends TextureAtlasSprite
    {
        public static DummyAtlasTextureFlipV instance;
        
        protected DummyAtlasTextureFlipV() {
            super("dummyFlipV");
        }
        
        public float func_94214_a(final double u) {
            return (float)u / 16.0f;
        }
        
        public float func_94207_b(final double v) {
            return (float)v / -16.0f;
        }
        
        static {
            DummyAtlasTextureFlipV.instance = new DummyAtlasTextureFlipV();
        }
    }
}
