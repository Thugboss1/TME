// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;
import java.util.Collection;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Optional;
import net.minecraftforge.client.model.ItemLayerModel;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import com.rwtema.extrautils2.utils.helpers.QuadHelper;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import net.minecraft.item.Item;
import net.minecraft.crash.CrashReport;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.List;
import javax.vecmath.Matrix4f;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.EnumMap;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.function.Supplier;
import com.rwtema.extrautils2.backend.IXUItem;
import gnu.trove.map.hash.TIntObjectHashMap;
import net.minecraft.client.renderer.block.model.BakedQuad;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.WeakHashMap;

public class PassthruModelItem extends NullModel
{
    public static WeakHashMap<TextureAtlasSprite, ImmutableList<BakedQuad>> quads2dcache;
    public static WeakHashMap<TextureAtlasSprite, ImmutableList<BakedQuad>> pseudoQuads2dCache;
    public static WeakHashMap<TextureAtlasSprite, ImmutableList<BakedQuad>> quads3dcache;
    public static TIntObjectHashMap<WeakHashMap<BakedQuad, BakedQuad>> tintedQuads;
    protected final IXUItem item;
    protected Supplier<ModelLayer> modelFactory;
    protected ItemOverrideList overrideList;
    
    public PassthruModelItem(final IXUItem item) {
        this(item, item.renderAsTool() ? Transforms.itemToolsTransforms : Transforms.itemTransforms);
    }
    
    public PassthruModelItem(final IXUItem item, final EnumMap<ItemCameraTransforms.TransformType, Matrix4f> transforms) {
        this(item, () -> new ModelLayer(transforms));
    }
    
    public PassthruModelItem(final IXUItem item, final Supplier<ModelLayer> model) {
        this.overrideList = new ItemOverrideList((List)ImmutableList.of()) {
            @Nonnull
            public IBakedModel handleItemState(@Nonnull final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                try {
                    final ModelLayer model = PassthruModelItem.this.modelFactory.get();
                    PassthruModelItem.this.item.addQuads(model, stack, world, entity);
                    return (IBakedModel)model;
                }
                catch (final Throwable throwable) {
                    final CrashReport crashreport = CrashReport.func_85055_a(throwable, "Getting model for itemstack");
                    final CrashReportCategory crashreportcategory = crashreport.func_85058_a("Item being processed");
                    crashreportcategory.func_71507_a("Item ID", (Object)Item.func_150891_b(stack.func_77973_b()));
                    crashreportcategory.func_71507_a("Item data", (Object)stack.func_77960_j());
                    crashreportcategory.func_189529_a("Item name", stack::func_82833_r);
                    throw new ReportedException(crashreport);
                }
            }
        };
        this.item = item;
        this.modelFactory = model;
    }
    
    public static boolean isTransparent(final int[] pixels, final int uMax, final int vMax, final int u, final int v) {
        return (pixels[u + (vMax - 1 - v) * uMax] >> 24 & 0xFF) == 0x0;
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return this.overrideList;
    }
    
    @Nonnull
    @Override
    public TextureAtlasSprite func_177554_e() {
        return this.item.getBaseTexture();
    }
    
    static {
        PassthruModelItem.quads2dcache = new WeakHashMap<TextureAtlasSprite, ImmutableList<BakedQuad>>() {
            @Override
            public ImmutableList<BakedQuad> get(final Object key) {
                ImmutableList<BakedQuad> bakedQuads = (ImmutableList<BakedQuad>)super.get(key);
                if (bakedQuads == null) {
                    TextureAtlasSprite sprite = (TextureAtlasSprite)key;
                    if (sprite == null) {
                        sprite = Textures.MISSING_SPRITE;
                    }
                    final ImmutableList.Builder<BakedQuad> builder = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
                    builder.add((Object)QuadHelper.buildQuad(DefaultVertexFormats.field_176599_b, TRSRTransformation.identity(), EnumFacing.SOUTH, -1, 0.0f, 0.0f, 0.5f, sprite.func_94209_e(), sprite.func_94210_h(), 0.0f, 1.0f, 0.5f, sprite.func_94209_e(), sprite.func_94206_g(), 1.0f, 1.0f, 0.5f, sprite.func_94212_f(), sprite.func_94206_g(), 1.0f, 0.0f, 0.5f, sprite.func_94212_f(), sprite.func_94210_h(), sprite));
                    builder.add((Object)QuadHelper.buildQuad(DefaultVertexFormats.field_176599_b, TRSRTransformation.identity(), EnumFacing.NORTH, -1, 0.0f, 0.0f, 0.5f, sprite.func_94209_e(), sprite.func_94210_h(), 1.0f, 0.0f, 0.5f, sprite.func_94212_f(), sprite.func_94210_h(), 1.0f, 1.0f, 0.5f, sprite.func_94212_f(), sprite.func_94206_g(), 0.0f, 1.0f, 0.5f, sprite.func_94209_e(), sprite.func_94206_g(), sprite));
                    bakedQuads = (ImmutableList<BakedQuad>)builder.build();
                    this.put(sprite, bakedQuads);
                }
                return bakedQuads;
            }
        };
        PassthruModelItem.pseudoQuads2dCache = new WeakHashMap<TextureAtlasSprite, ImmutableList<BakedQuad>>() {
            @Override
            public ImmutableList<BakedQuad> get(final Object key) {
                ImmutableList<BakedQuad> bakedQuads = (ImmutableList<BakedQuad>)super.get(key);
                if (bakedQuads == null) {
                    TextureAtlasSprite sprite = (TextureAtlasSprite)key;
                    if (sprite == null) {
                        sprite = Textures.MISSING_SPRITE;
                    }
                    final ImmutableList.Builder<BakedQuad> builder = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
                    builder.add((Object)QuadHelper.buildQuad(DefaultVertexFormats.field_176599_b, TRSRTransformation.identity(), EnumFacing.SOUTH, -1, 0.0f, 0.0f, 0.46875f, sprite.func_94209_e(), sprite.func_94210_h(), 0.0f, 1.0f, 0.46875f, sprite.func_94209_e(), sprite.func_94206_g(), 1.0f, 1.0f, 0.46875f, sprite.func_94212_f(), sprite.func_94206_g(), 1.0f, 0.0f, 0.46875f, sprite.func_94212_f(), sprite.func_94210_h(), sprite));
                    builder.add((Object)QuadHelper.buildQuad(DefaultVertexFormats.field_176599_b, TRSRTransformation.identity(), EnumFacing.NORTH, -1, 0.0f, 0.0f, 0.53125f, sprite.func_94209_e(), sprite.func_94210_h(), 1.0f, 0.0f, 0.53125f, sprite.func_94212_f(), sprite.func_94210_h(), 1.0f, 1.0f, 0.53125f, sprite.func_94212_f(), sprite.func_94206_g(), 0.0f, 1.0f, 0.53125f, sprite.func_94209_e(), sprite.func_94206_g(), sprite));
                    bakedQuads = (ImmutableList<BakedQuad>)builder.build();
                    this.put(sprite, bakedQuads);
                }
                return bakedQuads;
            }
        };
        PassthruModelItem.quads3dcache = new WeakHashMap<TextureAtlasSprite, ImmutableList<BakedQuad>>() {
            @Override
            public ImmutableList<BakedQuad> get(final Object key) {
                ImmutableList<BakedQuad> bakedQuads = (ImmutableList<BakedQuad>)super.get(key);
                if (bakedQuads == null) {
                    TextureAtlasSprite sprite = (TextureAtlasSprite)key;
                    if (sprite == null) {
                        sprite = Textures.MISSING_SPRITE;
                    }
                    bakedQuads = (ImmutableList<BakedQuad>)ItemLayerModel.getQuadsForSprite(-1, sprite, DefaultVertexFormats.field_176599_b, (Optional)CompatHelper112.optionalOf(TRSRTransformation.identity()));
                    this.put(sprite, bakedQuads);
                }
                return bakedQuads;
            }
        };
        PassthruModelItem.tintedQuads = new TIntObjectHashMap<WeakHashMap<BakedQuad, BakedQuad>>() {
            public WeakHashMap<BakedQuad, BakedQuad> get(final int key) {
                WeakHashMap<BakedQuad, BakedQuad> weakHashMap = (WeakHashMap<BakedQuad, BakedQuad>)super.get(key);
                if (weakHashMap != null) {
                    return weakHashMap;
                }
                weakHashMap = new WeakHashMap<BakedQuad, BakedQuad>() {
                    @Override
                    public BakedQuad get(final Object quadKey) {
                        BakedQuad quadTint = super.get(quadKey);
                        if (quadTint != null) {
                            return quadTint;
                        }
                        final BakedQuad quad = (BakedQuad)quadKey;
                        quadTint = new BakedQuad(quad.func_178209_a(), key, quad.func_178210_d(), quad.func_187508_a(), quad.shouldApplyDiffuseLighting(), quad.getFormat());
                        this.put(quad, quadTint);
                        return quadTint;
                    }
                };
                this.put(key, (Object)weakHashMap);
                return weakHashMap;
            }
        };
    }
    
    public static class ModelLayer extends MutableModel
    {
        static ItemCameraTransforms.TransformType[] types;
        public MutableModel lowPolyVersion;
        
        public ModelLayer(final EnumMap<ItemCameraTransforms.TransformType, Matrix4f> itemTransforms) {
            super(itemTransforms);
            this.isGui3D = false;
            this.ambientOcclusion = false;
            this.lowPolyVersion = new MutableModel(itemTransforms);
            for (final ItemCameraTransforms.TransformType type : ModelLayer.types) {
                this.transformMap.put(type, (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this.lowPolyVersion, this.transformMap.get(type).getRight()));
            }
        }
        
        public void addBoxModel(final BoxModel boxModel) {
            for (final Box box : boxModel) {
                for (final EnumFacing facing : EnumFacing.values()) {
                    final List<BakedQuad> quads = box.getQuads(facing);
                    if (quads != null) {
                        this.addAllQuads(quads);
                    }
                }
                final List<BakedQuad> quads2 = box.getQuads(null);
                if (quads2 != null) {
                    this.addAllQuads(quads2);
                }
            }
        }
        
        @Override
        public void clear() {
            super.clear();
            this.lowPolyVersion.clear();
        }
        
        public void addSprite(final TextureAtlasSprite sprite) {
            this.generalQuads.addAll((Collection)PassthruModelItem.quads3dcache.get(sprite));
            this.lowPolyVersion.generalQuads.addAll((Collection)PassthruModelItem.quads2dcache.get(sprite));
        }
        
        public void addSprite(final TextureAtlasSprite sprite, final boolean draw3d) {
            if (this.tex == null) {
                this.tex = sprite;
            }
            this.generalQuads.addAll((Collection<? extends BakedQuad>)(draw3d ? PassthruModelItem.quads3dcache : PassthruModelItem.quads2dcache).get(sprite));
            this.lowPolyVersion.generalQuads.addAll((Collection)PassthruModelItem.quads2dcache.get(sprite));
        }
        
        public void addTintedSprite(final TextureAtlasSprite sprite, final boolean draw3d, final int tint) {
            if (tint == -1) {
                this.addSprite(sprite, draw3d);
            }
            else {
                for (final BakedQuad bakedQuad : (draw3d ? PassthruModelItem.quads3dcache : PassthruModelItem.quads2dcache).get(sprite)) {
                    this.generalQuads.add(((WeakHashMap)PassthruModelItem.tintedQuads.get(tint)).get(bakedQuad));
                }
                for (final BakedQuad bakedQuad : PassthruModelItem.quads2dcache.get(sprite)) {
                    this.lowPolyVersion.generalQuads.add(((WeakHashMap)PassthruModelItem.tintedQuads.get(tint)).get(bakedQuad));
                }
            }
        }
        
        public void addQuad(final BakedQuad quad) {
            this.generalQuads.add(quad);
            this.lowPolyVersion.generalQuads.add(quad);
        }
        
        public void addAllQuads(final Collection<BakedQuad> quads) {
            this.generalQuads.addAll(quads);
            this.lowPolyVersion.generalQuads.addAll(quads);
        }
        
        static {
            ModelLayer.types = new ItemCameraTransforms.TransformType[] { ItemCameraTransforms.TransformType.GUI, ItemCameraTransforms.TransformType.NONE };
        }
    }
}
