// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models;

import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import java.util.Map;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.client.model.IModel;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.util.vector.Vector3f;
import com.google.common.collect.Lists;
import net.minecraftforge.common.property.IUnlistedProperty;
import blusunrize.immersiveengineering.api.IEEnums;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import java.util.HashMap;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class ModelConfigurableSides implements IBakedModel
{
    private static final String MODEL_PREFIX = "conf_sides_";
    private static final String RESOURCE_LOCATION = "models/block/smartmodel/conf_sides_";
    private static HashMap<String, ITextureNamer> TYPES;
    public static HashMap<String, List<BakedQuad>> modelCache;
    final String name;
    public TextureAtlasSprite[][] textures;
    static final ItemCameraTransforms defaultTransforms;
    
    public ModelConfigurableSides(final String name, final TextureAtlasSprite[][] textures) {
        this.name = name;
        this.textures = textures;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        final TextureAtlasSprite[] tex = new TextureAtlasSprite[6];
        for (int i = 0; i < tex.length; ++i) {
            tex[i] = this.textures[i][0];
        }
        final char[] keyArray = "000000".toCharArray();
        if (state instanceof IExtendedBlockState) {
            final IExtendedBlockState extended = (IExtendedBlockState)state;
            for (int j = 0; j < IEProperties.SIDECONFIG.length; ++j) {
                if (extended.getUnlistedNames().contains(IEProperties.SIDECONFIG[j])) {
                    final IEEnums.SideConfig config = (IEEnums.SideConfig)extended.getValue((IUnlistedProperty)IEProperties.SIDECONFIG[j]);
                    if (config != null) {
                        final int c = config.ordinal();
                        tex[j] = this.textures[j][c];
                        keyArray[j] = Character.forDigit(c, 10);
                    }
                }
            }
        }
        final String key = this.name + String.copyValueOf(keyArray);
        if (!ModelConfigurableSides.modelCache.containsKey(key)) {
            ModelConfigurableSides.modelCache.put(key, bakeQuads(tex));
        }
        return ModelConfigurableSides.modelCache.get(key);
    }
    
    private static List<BakedQuad> bakeQuads(final TextureAtlasSprite[] sprites) {
        final List<BakedQuad> quads = Lists.newArrayListWithExpectedSize(6);
        final float[] colour = { 1.0f, 1.0f, 1.0f, 1.0f };
        Vector3f[] vertices = { new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.0f, 0.0f, 1.0f), new Vector3f(1.0f, 0.0f, 1.0f), new Vector3f(1.0f, 0.0f, 0.0f) };
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, vertices, EnumFacing.DOWN, sprites[0], new double[] { 0.0, 16.0, 16.0, 0.0 }, colour, true));
        vertices = new Vector3f[] { new Vector3f(0.0f, 1.0f, 0.0f), new Vector3f(0.0f, 1.0f, 1.0f), new Vector3f(1.0f, 1.0f, 1.0f), new Vector3f(1.0f, 1.0f, 0.0f) };
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, vertices, EnumFacing.UP, sprites[1], new double[] { 0.0, 0.0, 16.0, 16.0 }, colour, false));
        vertices = new Vector3f[] { new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f(1.0f, 1.0f, 0.0f), new Vector3f(0.0f, 1.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f) };
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, vertices, EnumFacing.NORTH, sprites[2], new double[] { 0.0, 16.0, 16.0, 0.0 }, colour, true));
        vertices = new Vector3f[] { new Vector3f(1.0f, 0.0f, 1.0f), new Vector3f(1.0f, 1.0f, 1.0f), new Vector3f(0.0f, 1.0f, 1.0f), new Vector3f(0.0f, 0.0f, 1.0f) };
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, vertices, EnumFacing.SOUTH, sprites[3], new double[] { 16.0, 16.0, 0.0, 0.0 }, colour, false));
        vertices = new Vector3f[] { new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.0f, 1.0f, 0.0f), new Vector3f(0.0f, 1.0f, 1.0f), new Vector3f(0.0f, 0.0f, 1.0f) };
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, vertices, EnumFacing.WEST, sprites[4], new double[] { 0.0, 16.0, 16.0, 0.0 }, colour, true));
        vertices = new Vector3f[] { new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f(1.0f, 1.0f, 0.0f), new Vector3f(1.0f, 1.0f, 1.0f), new Vector3f(1.0f, 0.0f, 1.0f) };
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, vertices, EnumFacing.EAST, sprites[5], new double[] { 16.0, 16.0, 0.0, 0.0 }, colour, false));
        return quads;
    }
    
    public boolean func_177555_b() {
        return true;
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.textures[0][0];
    }
    
    public ItemCameraTransforms func_177552_f() {
        return ModelConfigurableSides.defaultTransforms;
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    static {
        (ModelConfigurableSides.TYPES = new HashMap<String, ITextureNamer>()).put("all6_", new ITextureNamer() {});
        ModelConfigurableSides.TYPES.put("s_", new ITextureNamer() {
            @Override
            public String nameFromSide(final EnumFacing side, final IEEnums.SideConfig cfg) {
                return "side";
            }
        });
        ModelConfigurableSides.TYPES.put("hud_", new ITextureNamer() {
            @Override
            public String nameFromSide(final EnumFacing side, final IEEnums.SideConfig cfg) {
                return (side.ordinal() < 2) ? side.func_176610_l() : "side";
            }
        });
        ModelConfigurableSides.TYPES.put("hv_", new ITextureNamer() {
            @Override
            public String nameFromSide(final EnumFacing side, final IEEnums.SideConfig cfg) {
                return (side.ordinal() < 2) ? "up" : "side";
            }
        });
        ModelConfigurableSides.TYPES.put("ud_", new ITextureNamer() {
            @Override
            public String nameFromSide(final EnumFacing side, final IEEnums.SideConfig cfg) {
                return (side.ordinal() < 2) ? side.func_176610_l() : "side";
            }
            
            @Override
            public String nameFromCfg(final EnumFacing side, final IEEnums.SideConfig cfg) {
                return (side.ordinal() < 2) ? cfg.getTextureName() : null;
            }
        });
        ModelConfigurableSides.TYPES.put("v_", new ITextureNamer() {
            @Override
            public String nameFromSide(final EnumFacing side, final IEEnums.SideConfig cfg) {
                return (side.ordinal() < 2) ? "up" : "side";
            }
            
            @Override
            public String nameFromCfg(final EnumFacing side, final IEEnums.SideConfig cfg) {
                return (side.ordinal() < 2) ? cfg.getTextureName() : null;
            }
        });
        ModelConfigurableSides.modelCache = new HashMap<String, List<BakedQuad>>();
        defaultTransforms = new ItemCameraTransforms(new ItemTransformVec3f(new Vector3f(75.0f, 45.0f, 0.0f), new Vector3f(0.0f, 0.25f, 0.0f), new Vector3f(0.375f, 0.375f, 0.375f)), new ItemTransformVec3f(new Vector3f(75.0f, 45.0f, 0.0f), new Vector3f(0.0f, 0.15625f, 0.0f), new Vector3f(0.375f, 0.375f, 0.375f)), new ItemTransformVec3f(new Vector3f(0.0f, 45.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.4f, 0.4f, 0.4f)), new ItemTransformVec3f(new Vector3f(0.0f, 225.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.4f, 0.4f, 0.4f)), new ItemTransformVec3f(new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(1.0f, 1.0f, 1.0f)), new ItemTransformVec3f(new Vector3f(30.0f, 225.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.625f, 0.625f, 0.625f)), new ItemTransformVec3f(new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.0f, 0.1875f, 0.0f), new Vector3f(0.25f, 0.25f, 0.25f)), new ItemTransformVec3f(new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.5f, 0.5f, 0.5f)));
    }
    
    public static class Loader implements ICustomModelLoader
    {
        public void func_110549_a(final IResourceManager resourceManager) {
            ModelConfigurableSides.modelCache.clear();
        }
        
        public boolean accepts(final ResourceLocation modelLocation) {
            return modelLocation.func_110623_a().contains("models/block/smartmodel/conf_sides_");
        }
        
        public IModel loadModel(final ResourceLocation modelLocation) {
            final String resourcePath = modelLocation.func_110623_a();
            int pos = resourcePath.indexOf("conf_sides_");
            if (pos >= 0) {
                pos += "conf_sides_".length();
                String name;
                final String sub = name = resourcePath.substring(pos);
                String type = null;
                final ImmutableMap.Builder<String, ResourceLocation> builder = (ImmutableMap.Builder<String, ResourceLocation>)ImmutableMap.builder();
                for (final Map.Entry<String, ITextureNamer> e : ModelConfigurableSides.TYPES.entrySet()) {
                    if (sub.startsWith(e.getKey())) {
                        type = e.getKey();
                        name = sub.substring(type.length());
                        for (final EnumFacing f : EnumFacing.field_82609_l) {
                            for (final IEEnums.SideConfig cfg : IEEnums.SideConfig.values()) {
                                final String key = f.func_176610_l() + "_" + cfg.getTextureName();
                                final String tex = name + "_" + e.getValue().getTextureName(f, cfg);
                                builder.put((Object)key, (Object)new ResourceLocation("immersiveengineering", "blocks/" + tex));
                            }
                        }
                    }
                }
                return (IModel)new ConfigSidesModelBase(name, type, (ImmutableMap<String, ResourceLocation>)builder.build());
            }
            return ModelLoaderRegistry.getMissingModel();
        }
    }
    
    private static class ConfigSidesModelBase implements IModel
    {
        final String name;
        final String type;
        ImmutableMap<String, ResourceLocation> textures;
        
        public ConfigSidesModelBase(final String name, final String type, final ImmutableMap<String, ResourceLocation> textures) {
            this.name = name;
            this.type = type;
            this.textures = textures;
        }
        
        public Collection<ResourceLocation> getDependencies() {
            return (Collection<ResourceLocation>)ImmutableList.of();
        }
        
        public Collection<ResourceLocation> getTextures() {
            return (Collection<ResourceLocation>)this.textures.values();
        }
        
        public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
            final TextureAtlasSprite[][] tex = new TextureAtlasSprite[6][3];
            for (final EnumFacing f : EnumFacing.field_82609_l) {
                for (final IEEnums.SideConfig cfg : IEEnums.SideConfig.values()) {
                    final ResourceLocation rl = (ResourceLocation)this.textures.get((Object)(f.func_176610_l() + "_" + cfg.getTextureName()));
                    if (rl != null) {
                        tex[f.ordinal()][cfg.ordinal()] = ApiUtils.getRegisterSprite(ClientUtils.mc().func_147117_R(), rl);
                    }
                }
            }
            return (IBakedModel)new ModelConfigurableSides(this.name, tex);
        }
        
        public IModel retexture(final ImmutableMap<String, String> textures) {
            String newName = this.name;
            final ImmutableMap.Builder<String, ResourceLocation> builder = (ImmutableMap.Builder<String, ResourceLocation>)ImmutableMap.builder();
            for (final EnumFacing f : EnumFacing.field_82609_l) {
                for (final IEEnums.SideConfig cfg : IEEnums.SideConfig.values()) {
                    final String key = f.func_176610_l() + "_" + cfg.getTextureName();
                    ResourceLocation rl = (ResourceLocation)this.textures.get((Object)key);
                    if (textures.containsKey((Object)key)) {
                        rl = new ResourceLocation((String)textures.get((Object)key));
                    }
                    else if (textures.containsKey((Object)f.func_176610_l())) {
                        final ITextureNamer namer = ModelConfigurableSides.TYPES.get(this.type);
                        rl = new ResourceLocation((String)textures.get((Object)f.func_176610_l()));
                        if (namer != null) {
                            final String c = namer.nameFromCfg(f, cfg);
                            if (c != null) {
                                rl = new ResourceLocation((String)textures.get((Object)f.func_176610_l()) + "_" + c);
                            }
                        }
                    }
                    else if (textures.containsKey((Object)"name")) {
                        final ITextureNamer namer = ModelConfigurableSides.TYPES.get(this.type);
                        newName = (String)textures.get((Object)"name");
                        if (namer != null) {
                            rl = new ResourceLocation(newName + "_" + namer.getTextureName(f, cfg));
                        }
                    }
                    builder.put((Object)key, (Object)rl);
                }
            }
            return (IModel)new ConfigSidesModelBase(newName, this.type, (ImmutableMap<String, ResourceLocation>)builder.build());
        }
    }
    
    interface ITextureNamer
    {
        default String getTextureName(final EnumFacing side, final IEEnums.SideConfig cfg) {
            final String s = this.nameFromSide(side, cfg);
            final String c = this.nameFromCfg(side, cfg);
            if (s != null && c != null) {
                return s + "_" + c;
            }
            if (s != null) {
                return s;
            }
            if (c != null) {
                return c;
            }
            return "";
        }
        
        default String nameFromSide(final EnumFacing side, final IEEnums.SideConfig cfg) {
            return side.func_176610_l();
        }
        
        default String nameFromCfg(final EnumFacing side, final IEEnums.SideConfig cfg) {
            return cfg.getTextureName();
        }
    }
}
