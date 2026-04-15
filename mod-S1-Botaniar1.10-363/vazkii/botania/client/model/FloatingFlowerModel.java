// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model;

import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Collection;
import java.util.function.Consumer;
import java.util.ArrayList;
import javax.vecmath.Quat4f;
import javax.vecmath.Vector3f;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.ModelManager;
import vazkii.botania.common.Botania;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import vazkii.botania.api.BotaniaAPIClient;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.common.property.IUnlistedProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import javax.vecmath.Tuple4f;
import javax.vecmath.Vector4f;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraftforge.client.model.pipeline.VertexTransformer;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.BakedQuad;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import java.util.List;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.HashBasedTable;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import vazkii.botania.api.item.IFloatingFlower;
import com.google.common.collect.Table;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class FloatingFlowerModel implements IBakedModel
{
    private static final String MUNDANE_PREFIX = "botania:shimmeringFlower_";
    private final Table<IFloatingFlower.IslandType, String, CompositeBakedModel> CACHE;
    private final ItemOverrideList itemHandler;
    
    public FloatingFlowerModel() {
        this.CACHE = (Table<IFloatingFlower.IslandType, String, CompositeBakedModel>)HashBasedTable.create();
        this.itemHandler = new ItemOverrideList((List)ImmutableList.of()) {
            @Nonnull
            public IBakedModel handleItemState(@Nonnull final IBakedModel model, final ItemStack stack, final World world, final EntityLivingBase entity) {
                final IFloatingFlower.IslandType islandType = IFloatingFlower.IslandType.GRASS;
                String identifier;
                if (Block.func_149634_a(stack.func_77973_b()) == ModBlocks.floatingSpecialFlower) {
                    identifier = ItemBlockSpecialFlower.getType(stack);
                }
                else {
                    identifier = "botania:shimmeringFlower_" + stack.func_77952_i();
                }
                return (IBakedModel)FloatingFlowerModel.this.getModel(islandType, identifier);
            }
        };
    }
    
    protected static BakedQuad transform(final BakedQuad quad, final TRSRTransformation transform) {
        final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(DefaultVertexFormats.field_176599_b);
        final IVertexConsumer consumer = (IVertexConsumer)new VertexTransformer(builder) {
            public void put(final int element, final float... data) {
                final VertexFormatElement formatElement = DefaultVertexFormats.field_176599_b.func_177348_c(element);
                switch (formatElement.func_177375_c()) {
                    case POSITION: {
                        final float[] newData = new float[4];
                        final Vector4f vec = new Vector4f(data);
                        transform.getMatrix().transform((Tuple4f)vec);
                        vec.get(newData);
                        this.parent.put(element, newData);
                        break;
                    }
                    default: {
                        this.parent.put(element, data);
                        break;
                    }
                }
            }
        };
        quad.pipe(consumer);
        return (BakedQuad)builder.build();
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing face, final long rand) {
        if (state.func_177230_c() != ModBlocks.floatingSpecialFlower && state.func_177230_c() != ModBlocks.floatingFlower) {
            return Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178126_b().func_174951_a().func_188616_a(state, face, rand);
        }
        final IExtendedBlockState realState = (IExtendedBlockState)state;
        final IFloatingFlower.IslandType islandType = (IFloatingFlower.IslandType)realState.getValue((IUnlistedProperty)BotaniaStateProps.ISLAND_TYPE);
        String identifier;
        if (state.func_177230_c() == ModBlocks.floatingSpecialFlower) {
            identifier = (String)realState.getValue((IUnlistedProperty)BotaniaStateProps.SUBTILE_ID);
        }
        else {
            identifier = "botania:shimmeringFlower_" + ((EnumDyeColor)state.func_177229_b((IProperty)BotaniaStateProps.COLOR)).func_176765_a();
        }
        return this.getModel(islandType, identifier).func_188616_a(state, face, rand);
    }
    
    private CompositeBakedModel getModel(IFloatingFlower.IslandType islandType, String identifier) {
        final ModelManager modelManager = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178083_a();
        if (islandType == null) {
            islandType = IFloatingFlower.IslandType.GRASS;
        }
        if (identifier == null) {
            identifier = "";
        }
        if (this.CACHE.contains((Object)islandType, (Object)identifier)) {
            return (CompositeBakedModel)this.CACHE.get((Object)islandType, (Object)identifier);
        }
        IBakedModel islandModel;
        try {
            islandModel = ModelLoaderRegistry.getModel((ResourceLocation)BotaniaAPIClient.getRegisteredIslandTypeModels().get(islandType)).bake((IModelState)TRSRTransformation.identity(), DefaultVertexFormats.field_176599_b, ModelLoader.defaultTextureGetter());
        }
        catch (final Exception e) {
            islandModel = modelManager.func_174951_a();
        }
        IBakedModel flowerModel;
        if (identifier.startsWith("botania:shimmeringFlower_")) {
            final int meta = Integer.parseInt(identifier.substring(identifier.indexOf("botania:shimmeringFlower_") + "botania:shimmeringFlower_".length()));
            flowerModel = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178089_a(new ItemStack(ModBlocks.shinyFlower, 1, meta));
        }
        else {
            final ItemStack stack = ItemBlockSpecialFlower.ofType(identifier);
            final IBakedModel specialFlowerModel = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178089_a(stack);
            flowerModel = specialFlowerModel.func_188617_f().handleItemState(specialFlowerModel, stack, (World)null, (EntityLivingBase)null);
        }
        final CompositeBakedModel model = new CompositeBakedModel(flowerModel, islandModel);
        Botania.LOGGER.debug("Cached floating flower model for islandtype {} and flowertype {}", (Object)islandType, (Object)identifier);
        this.CACHE.put((Object)islandType, (Object)identifier, (Object)model);
        return model;
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return this.itemHandler;
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    @Nonnull
    public TextureAtlasSprite func_177554_e() {
        return Minecraft.func_71410_x().func_147117_R().func_110572_b("minecraft:blocks/dirt");
    }
    
    @Nonnull
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    private static class CompositeBakedModel implements IBakedModel
    {
        private final IBakedModel flower;
        private final IBakedModel island;
        private final List<BakedQuad> genQuads;
        private final Map<EnumFacing, List<BakedQuad>> faceQuads;
        
        public CompositeBakedModel(final IBakedModel flower, final IBakedModel island) {
            this.faceQuads = new EnumMap<EnumFacing, List<BakedQuad>>(EnumFacing.class);
            this.flower = flower;
            this.island = island;
            final ImmutableList.Builder<BakedQuad> genBuilder = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
            final TRSRTransformation transform = TRSRTransformation.blockCenterToCorner(new TRSRTransformation(new Vector3f(0.0f, 0.2f, 0.0f), (Quat4f)null, new Vector3f(0.5f, 0.5f, 0.5f), (Quat4f)null));
            for (final EnumFacing e : EnumFacing.field_82609_l) {
                this.faceQuads.put(e, new ArrayList<BakedQuad>());
            }
            flower.func_188616_a((IBlockState)null, (EnumFacing)null, 0L).stream().map(q -> FloatingFlowerModel.transform(q, transform)).forEach(genBuilder::add);
            for (final EnumFacing e : EnumFacing.field_82609_l) {
                final List<BakedQuad> faceQ = this.faceQuads.get(e);
                flower.func_188616_a((IBlockState)null, e, 0L).stream().map(input -> FloatingFlowerModel.transform(input, transform)).forEach(faceQ::add);
            }
            genBuilder.addAll((Iterable)island.func_188616_a((IBlockState)null, (EnumFacing)null, 0L));
            for (final EnumFacing e : EnumFacing.field_82609_l) {
                this.faceQuads.get(e).addAll(island.func_188616_a((IBlockState)null, e, 0L));
            }
            this.genQuads = (List<BakedQuad>)genBuilder.build();
        }
        
        @Nonnull
        public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing face, final long rand) {
            return (face == null) ? this.genQuads : this.faceQuads.get(face);
        }
        
        public boolean func_177555_b() {
            return this.flower.func_177555_b();
        }
        
        public boolean func_177556_c() {
            return this.flower.func_177556_c();
        }
        
        public boolean func_188618_c() {
            return this.flower.func_188618_c();
        }
        
        @Nonnull
        public TextureAtlasSprite func_177554_e() {
            return this.flower.func_177554_e();
        }
        
        @Nonnull
        public ItemCameraTransforms func_177552_f() {
            return this.flower.func_177552_f();
        }
        
        @Nonnull
        public ItemOverrideList func_188617_f() {
            return ItemOverrideList.field_188022_a;
        }
        
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
            final Pair<? extends IBakedModel, Matrix4f> pair = (Pair<? extends IBakedModel, Matrix4f>)this.island.handlePerspective(cameraTransformType);
            if (pair != null && pair.getRight() != null) {
                return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, pair.getRight());
            }
            return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, (Object)TRSRTransformation.identity().getMatrix());
        }
    }
}
