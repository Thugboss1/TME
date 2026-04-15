// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy.wires;

import net.minecraftforge.client.model.IModel;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.client.renderer.vertex.VertexFormat;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.HashMap;
import com.google.common.collect.ImmutableSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.function.Function;
import net.minecraft.block.state.IBlockState;
import java.util.function.Predicate;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.common.util.IELogger;
import net.minecraftforge.fml.common.Loader;
import blusunrize.immersiveengineering.client.models.smart.ConnLoader;
import javax.annotation.Nullable;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import java.util.Map;

public final class WireApi
{
    public static final Map<WireType, FeedthroughModelInfo> INFOS;
    public static final Map<String, Set<WireType>> WIRES_BY_CATEGORY;
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static void registerConnectorForRender(final String key, final ResourceLocation baseModel, @Nullable final ImmutableMap<String, String> texReplacement) {
        if (ConnLoader.baseModels.containsKey(key)) {
            IELogger.warn((Object)("Tried to register connector model for " + key + " twice. Active mod: " + Loader.instance().activeModContainer().getModId()));
        }
        ConnLoader.baseModels.put(key, baseModel);
        if (texReplacement != null) {
            ConnLoader.textureReplacements.put(key, texReplacement);
        }
    }
    
    @Deprecated
    public static void registerFeedthroughForWiretype(final WireType w, final ResourceLocation model, final ImmutableMap<String, String> texRepl, final ResourceLocation texLoc, final float[] uvs, final double connLength, final Predicate<IBlockState> matches, final float dmgPerEnergy, final float maxDmg, final Function<Float, Float> postProcessDmg) {
        WireApi.INFOS.put(w, new FeedthroughModelInfo(model, texRepl, texLoc, uvs, connLength, connLength, matches, dmgPerEnergy, maxDmg, postProcessDmg));
    }
    
    @Deprecated
    public static void registerFeedthroughForWiretype(final WireType w, final ResourceLocation model, final ImmutableMap<String, String> texRepl, final ResourceLocation texLoc, final float[] uvs, final double connLength, final double connOffset, final Predicate<IBlockState> matches, final float dmgPerEnergy, final float maxDmg, final Function<Float, Float> postProcessDmg) {
        WireApi.INFOS.put(w, new FeedthroughModelInfo(model, texRepl, texLoc, uvs, connLength, connOffset, matches, dmgPerEnergy, maxDmg, postProcessDmg));
    }
    
    @Deprecated
    public static void registerFeedthroughForWiretype(final WireType w, final ResourceLocation model, final ResourceLocation texLoc, final float[] uvs, final double connLength, final Predicate<IBlockState> matches, final float dmgPerEnergy, final float maxDmg, final Function<Float, Float> postProcessDmg) {
        WireApi.INFOS.put(w, new FeedthroughModelInfo(model, (ImmutableMap<String, String>)ImmutableMap.of(), texLoc, uvs, connLength, connLength, matches, dmgPerEnergy, maxDmg, postProcessDmg));
    }
    
    public static void registerFeedthroughForWiretype(final WireType w, final ResourceLocation model, final ImmutableMap<String, String> texRepl, final ResourceLocation texLoc, final float[] uvs, final double connLength, final IBlockState conn, final float dmgPerEnergy, final float maxDmg, final Function<Float, Float> postProcessDmg) {
        WireApi.INFOS.put(w, new FeedthroughModelInfo(model, texRepl, texLoc, uvs, connLength, connLength, conn, dmgPerEnergy, maxDmg, postProcessDmg));
    }
    
    public static void registerFeedthroughForWiretype(final WireType w, final ResourceLocation model, final ImmutableMap<String, String> texRepl, final ResourceLocation texLoc, final float[] uvs, final double connLength, final double connOffset, final IBlockState conn, final float dmgPerEnergy, final float maxDmg, final Function<Float, Float> postProcessDmg) {
        WireApi.INFOS.put(w, new FeedthroughModelInfo(model, texRepl, texLoc, uvs, connLength, connOffset, conn, dmgPerEnergy, maxDmg, postProcessDmg));
    }
    
    public static void registerFeedthroughForWiretype(final WireType w, final ResourceLocation model, final ResourceLocation texLoc, final float[] uvs, final double connLength, final IBlockState conn, final float dmgPerEnergy, final float maxDmg, final Function<Float, Float> postProcessDmg) {
        WireApi.INFOS.put(w, new FeedthroughModelInfo(model, (ImmutableMap<String, String>)ImmutableMap.of(), texLoc, uvs, connLength, connLength, conn, dmgPerEnergy, maxDmg, postProcessDmg));
    }
    
    @Nullable
    public static WireType getWireType(final IBlockState state) {
        for (final Map.Entry<WireType, FeedthroughModelInfo> entry : WireApi.INFOS.entrySet()) {
            if (entry.getValue().isValidConnector(state)) {
                return entry.getKey();
            }
        }
        return null;
    }
    
    public static void registerWireType(final WireType w) {
        final String category = w.getCategory();
        if (category != null) {
            if (!WireApi.WIRES_BY_CATEGORY.containsKey(category)) {
                WireApi.WIRES_BY_CATEGORY.put(category, new HashSet<WireType>());
            }
            WireApi.WIRES_BY_CATEGORY.get(category).add(w);
        }
    }
    
    public static boolean canMix(final WireType a, final WireType b) {
        final String cat = a.getCategory();
        return cat != null && cat.equals(b.getCategory());
    }
    
    public static Set<WireType> getWiresForType(@Nullable final String category) {
        if (category == null) {
            return (Set<WireType>)ImmutableSet.of();
        }
        return WireApi.WIRES_BY_CATEGORY.get(category);
    }
    
    static {
        INFOS = new HashMap<WireType, FeedthroughModelInfo>();
        WIRES_BY_CATEGORY = new HashMap<String, Set<WireType>>();
    }
    
    public static class FeedthroughModelInfo
    {
        public final ResourceLocation modelLoc;
        final ImmutableMap<String, String> texReplacements;
        public final float dmgPerEnergy;
        public final float maxDmg;
        public final Function<Float, Float> postProcessDmg;
        @Nullable
        public IBlockState conn;
        @SideOnly(Side.CLIENT)
        public IBakedModel model;
        final ResourceLocation texLoc;
        @SideOnly(Side.CLIENT)
        public TextureAtlasSprite tex;
        public final double[] uvs;
        public final double connLength;
        public final double connOffset;
        @Nullable
        private Predicate<IBlockState> matches;
        
        public FeedthroughModelInfo(final ResourceLocation model, final ImmutableMap<String, String> texRepl, final ResourceLocation texLoc, final float[] uvs, final double connLength, final double connOffset, @Nullable final Predicate<IBlockState> matches, final float dmgPerEnergy, final float maxDmg, final Function<Float, Float> postProcessDmg) {
            this.uvs = new double[4];
            this.modelLoc = model;
            this.texLoc = texLoc;
            for (int i = 0; i < 4; ++i) {
                this.uvs[i] = uvs[i];
            }
            this.texReplacements = texRepl;
            this.connLength = connLength;
            this.connOffset = connOffset;
            this.dmgPerEnergy = dmgPerEnergy;
            this.maxDmg = maxDmg;
            this.matches = matches;
            this.postProcessDmg = postProcessDmg;
        }
        
        public FeedthroughModelInfo(final ResourceLocation model, final ImmutableMap<String, String> texRepl, final ResourceLocation texLoc, final float[] uvs, final double connLength, final double connOffset, final IBlockState conn, final float dmgPerEnergy, final float maxDmg, final Function<Float, Float> postProcessDmg) {
            this(model, texRepl, texLoc, uvs, connLength, connOffset, (Predicate<IBlockState>)null, dmgPerEnergy, maxDmg, postProcessDmg);
            this.conn = conn;
        }
        
        public boolean isValidConnector(final IBlockState state) {
            if (this.matches != null) {
                return this.matches.test(state);
            }
            assert this.conn != null;
            if (state.func_177230_c() != this.conn.func_177230_c()) {
                return false;
            }
            for (final IProperty<?> p : state.func_177227_a()) {
                if (p != IEProperties.FACING_ALL && !state.func_177229_b((IProperty)p).equals(this.conn.func_177229_b((IProperty)p))) {
                    return false;
                }
            }
            return true;
        }
        
        public boolean canReplace() {
            return this.conn != null;
        }
        
        @SideOnly(Side.CLIENT)
        public void onResourceReload(final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter, final VertexFormat format) {
            IModel model;
            try {
                model = ModelLoaderRegistry.getModel(this.modelLoc);
            }
            catch (final Exception e) {
                e.printStackTrace();
                model = ModelLoaderRegistry.getMissingModel();
            }
            if (model instanceof OBJModel) {
                OBJModel obj = (OBJModel)model;
                obj = (OBJModel)obj.retexture((ImmutableMap)this.texReplacements);
                model = obj.process(ImmutableMap.of((Object)"flip-v", (Object)"true"));
            }
            this.model = model.bake(model.getDefaultState(), format, (Function)bakedTextureGetter);
            this.tex = Minecraft.func_71410_x().func_147117_R().func_110572_b(this.texLoc.toString());
        }
    }
}
