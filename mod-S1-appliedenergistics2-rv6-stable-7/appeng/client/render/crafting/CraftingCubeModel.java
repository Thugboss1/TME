// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.crafting;

import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Collection;
import appeng.block.crafting.BlockCraftingUnit;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.IModel;

class CraftingCubeModel implements IModel
{
    private static final ResourceLocation RING_CORNER;
    private static final ResourceLocation RING_SIDE_HOR;
    private static final ResourceLocation RING_SIDE_VER;
    private static final ResourceLocation UNIT_BASE;
    private static final ResourceLocation LIGHT_BASE;
    private static final ResourceLocation ACCELERATOR_LIGHT;
    private static final ResourceLocation STORAGE_1K_LIGHT;
    private static final ResourceLocation STORAGE_4K_LIGHT;
    private static final ResourceLocation STORAGE_16K_LIGHT;
    private static final ResourceLocation STORAGE_64K_LIGHT;
    private static final ResourceLocation MONITOR_BASE;
    private static final ResourceLocation MONITOR_LIGHT_DARK;
    private static final ResourceLocation MONITOR_LIGHT_MEDIUM;
    private static final ResourceLocation MONITOR_LIGHT_BRIGHT;
    private final BlockCraftingUnit.CraftingUnitType type;
    
    CraftingCubeModel(final BlockCraftingUnit.CraftingUnitType type) {
        this.type = type;
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)Collections.emptyList();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)ImmutableList.of((Object)CraftingCubeModel.RING_CORNER, (Object)CraftingCubeModel.RING_SIDE_HOR, (Object)CraftingCubeModel.RING_SIDE_VER, (Object)CraftingCubeModel.UNIT_BASE, (Object)CraftingCubeModel.LIGHT_BASE, (Object)CraftingCubeModel.ACCELERATOR_LIGHT, (Object)CraftingCubeModel.STORAGE_1K_LIGHT, (Object)CraftingCubeModel.STORAGE_4K_LIGHT, (Object)CraftingCubeModel.STORAGE_16K_LIGHT, (Object)CraftingCubeModel.STORAGE_64K_LIGHT, (Object)CraftingCubeModel.MONITOR_BASE, (Object)CraftingCubeModel.MONITOR_LIGHT_DARK, (Object[])new ResourceLocation[] { CraftingCubeModel.MONITOR_LIGHT_MEDIUM, CraftingCubeModel.MONITOR_LIGHT_BRIGHT });
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final TextureAtlasSprite ringCorner = bakedTextureGetter.apply(CraftingCubeModel.RING_CORNER);
        final TextureAtlasSprite ringSideHor = bakedTextureGetter.apply(CraftingCubeModel.RING_SIDE_HOR);
        final TextureAtlasSprite ringSideVer = bakedTextureGetter.apply(CraftingCubeModel.RING_SIDE_VER);
        switch (this.type) {
            case UNIT: {
                return (IBakedModel)new UnitBakedModel(format, ringCorner, ringSideHor, ringSideVer, bakedTextureGetter.apply(CraftingCubeModel.UNIT_BASE));
            }
            case ACCELERATOR:
            case STORAGE_1K:
            case STORAGE_4K:
            case STORAGE_16K:
            case STORAGE_64K: {
                return (IBakedModel)new LightBakedModel(format, ringCorner, ringSideHor, ringSideVer, bakedTextureGetter.apply(CraftingCubeModel.LIGHT_BASE), getLightTexture(bakedTextureGetter, this.type));
            }
            case MONITOR: {
                return (IBakedModel)new MonitorBakedModel(format, ringCorner, ringSideHor, ringSideVer, bakedTextureGetter.apply(CraftingCubeModel.UNIT_BASE), bakedTextureGetter.apply(CraftingCubeModel.MONITOR_BASE), bakedTextureGetter.apply(CraftingCubeModel.MONITOR_LIGHT_DARK), bakedTextureGetter.apply(CraftingCubeModel.MONITOR_LIGHT_MEDIUM), bakedTextureGetter.apply(CraftingCubeModel.MONITOR_LIGHT_BRIGHT));
            }
            default: {
                throw new IllegalArgumentException("Unsupported crafting unit type: " + this.type);
            }
        }
    }
    
    private static TextureAtlasSprite getLightTexture(final Function<ResourceLocation, TextureAtlasSprite> textureGetter, final BlockCraftingUnit.CraftingUnitType type) {
        switch (type) {
            case ACCELERATOR: {
                return textureGetter.apply(CraftingCubeModel.ACCELERATOR_LIGHT);
            }
            case STORAGE_1K: {
                return textureGetter.apply(CraftingCubeModel.STORAGE_1K_LIGHT);
            }
            case STORAGE_4K: {
                return textureGetter.apply(CraftingCubeModel.STORAGE_4K_LIGHT);
            }
            case STORAGE_16K: {
                return textureGetter.apply(CraftingCubeModel.STORAGE_16K_LIGHT);
            }
            case STORAGE_64K: {
                return textureGetter.apply(CraftingCubeModel.STORAGE_64K_LIGHT);
            }
            default: {
                throw new IllegalArgumentException("Crafting unit type " + type + " does not use a light texture.");
            }
        }
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    private static ResourceLocation texture(final String name) {
        return new ResourceLocation("appliedenergistics2", "blocks/crafting/" + name);
    }
    
    static {
        RING_CORNER = texture("ring_corner");
        RING_SIDE_HOR = texture("ring_side_hor");
        RING_SIDE_VER = texture("ring_side_ver");
        UNIT_BASE = texture("unit_base");
        LIGHT_BASE = texture("light_base");
        ACCELERATOR_LIGHT = texture("accelerator_light");
        STORAGE_1K_LIGHT = texture("storage_1k_light");
        STORAGE_4K_LIGHT = texture("storage_4k_light");
        STORAGE_16K_LIGHT = texture("storage_16k_light");
        STORAGE_64K_LIGHT = texture("storage_64k_light");
        MONITOR_BASE = texture("monitor_base");
        MONITOR_LIGHT_DARK = texture("monitor_light_dark");
        MONITOR_LIGHT_MEDIUM = texture("monitor_light_medium");
        MONITOR_LIGHT_BRIGHT = texture("monitor_light_bright");
    }
}
