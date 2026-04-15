// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.client;

import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import org.lwjgl.util.vector.Vector3f;
import net.minecraft.client.renderer.ItemMeshDefinition;
import java.util.function.Function;
import java.util.function.IntFunction;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.client.model.obj.OBJModel;
import java.lang.reflect.Field;
import java.util.function.Predicate;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import com.google.common.collect.Maps;
import net.minecraft.client.renderer.block.statemap.DefaultStateMapper;
import net.minecraft.init.Items;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.client.model.IModel;
import magicbees.MagicBees;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.client.renderer.block.model.ModelRotation;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.client.model.ItemLayerModel;
import java.util.Optional;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import magicbees.util.MagicBeesResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import magicbees.elec332.corerepack.util.MoonPhase;
import java.util.List;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import forestry.core.models.BlankModel;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import magicbees.client.tesr.TileEntityEffectJarRenderer;
import magicbees.tile.TileEntityEffectJar;
import magicbees.util.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiVideoSettings;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.Block;
import magicbees.init.BlockRegister;
import magicbees.bees.EnumBeeModifiers;
import magicbees.item.types.EnumNuggetType;
import magicbees.item.types.EnumResourceType;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import magicbees.init.ItemRegister;
import net.minecraftforge.client.model.obj.OBJLoader;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModelHandler
{
    private static final ModelResourceLocation moonDialModelLocation;
    public static final ModelResourceLocation effectJarModel;
    public static final ModelResourceLocation effectJarModelOld;
    private static final ResourceLocation someModel;
    private static ItemCameraTransforms itemTransform;
    private static boolean tesrRegistered;
    private static IBakedModel jarModel;
    private static ModelResourceLocation effectJarLink;
    private static final ItemCameraTransforms item;
    
    @SubscribeEvent
    public void loadModels(final ModelRegistryEvent event) {
        OBJLoader.INSTANCE.addDomain("magicbees");
        ModelLoader.registerItemVariants(ItemRegister.moonDial, new ResourceLocation[] { ModelHandler.someModel });
        setItemModelLocation(ItemRegister.moonDial, stack -> ModelHandler.moonDialModelLocation, new ModelResourceLocation[0]);
        setForestryModel(ItemRegister.combItem, "bee_combs");
        setForestryModel(ItemRegister.dropItem, "honey_drop");
        setForestryModel(ItemRegister.pollenItem, "pollen");
        setForestryModel(ItemRegister.propolisItem, "propolis");
        setForestryModel(ItemRegister.waxItem, "beeswax");
        setItemModels(ItemRegister.resourceItem, EnumResourceType.values().length, value -> {
            final EnumResourceType resourceType = EnumResourceType.values()[value];
            return createMRL(resourceType.toString().toLowerCase());
        });
        setItemModels(ItemRegister.orePartItem, EnumNuggetType.values().length, value -> {
            final EnumNuggetType resourceType2 = EnumNuggetType.values()[value];
            return createMRL("part" + resourceType2.toString().toLowerCase());
        });
        final ModelResourceLocation on = createMRL("mysteriousmagnet_on");
        final ModelResourceLocation off = createMRL("mysteriousmagnet_off");
        setItemModelLocation((Item)ItemRegister.mysteriousMagnet, stack -> ItemRegister.mysteriousMagnet.isMagnetActive(stack) ? on : off, new ModelResourceLocation[] { on, off });
        for (final EnumBeeModifiers modifier : EnumBeeModifiers.values()) {
            final Item item = ItemRegister.getBeeFrames().get(modifier);
            setItemModelLocation(item, createMRL("frame_" + modifier.getName().toLowerCase()));
        }
        setItemModelLocation(ItemRegister.manasteelgrafter, createMRL("manasteel_grafter"));
        setItemModelLocation(ItemRegister.manasteelScoop, createMRL("manasteel_scoop"));
        setItemModelLocation((Item)ItemRegister.jellyBaby, createMRL("jelly_babies"));
        linkItemTextureToBlock(BlockRegister.hiveBlock);
        linkItemTextureToBlock(BlockRegister.enchantedEarth);
        setItemModelLocation(Item.func_150898_a(BlockRegister.effectJar), ModelHandler.effectJarModel);
        this.registerTESRs();
    }
    
    private void registerTESRs() {
        MinecraftForge.EVENT_BUS.register((Object)new Object() {
            @SubscribeEvent
            public void onGuiButtonClicked(final GuiScreenEvent.ActionPerformedEvent.Post event) {
                if (!(event.getGui() instanceof GuiVideoSettings)) {
                    return;
                }
                if (Minecraft.func_71410_x().field_71474_y.field_74347_j && !ModelHandler.tesrRegistered) {
                    ModelHandler.this.registerFancyTESRs();
                }
            }
        });
        this.registerFancyTESRs();
    }
    
    private void registerFancyTESRs() {
        if (Minecraft.func_71410_x().field_71474_y.field_74347_j && !ModelHandler.tesrRegistered) {
            if (Config.fancyJarRenderer) {
                ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEntityEffectJar.class, (TileEntitySpecialRenderer)new TileEntityEffectJarRenderer());
            }
            ModelHandler.tesrRegistered = true;
        }
    }
    
    @SubscribeEvent
    public void loadSpecialModels(final ModelBakeEvent event) {
        ModelHandler.itemTransform = ModelHandler.item;
        event.getModelRegistry().func_82595_a((Object)ModelHandler.moonDialModelLocation, (Object)new BlankModel() {
            @Nonnull
            protected ItemOverrideList createOverrides() {
                return new ItemOverrideList(Collections.emptyList()) {
                    IBakedModel[] models = new IBakedModel[MoonPhase.values().length];
                    
                    @Nonnull
                    public IBakedModel handleItemState(@Nonnull final IBakedModel originalModel, final ItemStack stack, @Nullable World world, @Nullable final EntityLivingBase entity) {
                        if (world == null) {
                            world = (World)Minecraft.func_71410_x().field_71441_e;
                        }
                        final MoonPhase phase = MoonPhase.getMoonPhase(world);
                        final int i = phase.ordinal();
                        IBakedModel model = this.models[i];
                        if (model == null) {
                            model = (this.models[i] = (IBakedModel)new BlankModel() {
                                List<BakedQuad> quad = ItemLayerModel.getQuadsForSprite(0, (TextureAtlasSprite)ModelLoader.defaultTextureGetter().apply(new MagicBeesResourceLocation("items/moondial." + i)), DefaultVertexFormats.field_176599_b, (Optional)Optional.empty());
                                
                                @Nonnull
                                public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
                                    return (side == null) ? this.quad : super.func_188616_a(state, side, rand);
                                }
                                
                                @Nonnull
                                public ItemCameraTransforms func_177552_f() {
                                    return ModelHandler.itemTransform;
                                }
                            });
                        }
                        return model;
                    }
                };
            }
        });
        if (Config.oldJarModel) {
            final IBakedModel originalModel = (IBakedModel)event.getModelRegistry().func_82594_a((Object)ModelHandler.effectJarModel);
            if (originalModel == null) {
                throw new RuntimeException("Error creating model for Bee Collector's Jar");
            }
            IBakedModel replacement;
            try {
                final IModel model = OBJLoader.INSTANCE.loadModel((ResourceLocation)new MagicBeesResourceLocation("models/block/obj/effectjar.obj"));
                final IBakedModel oldModelBase = model.bake((IModelState)ModelRotation.X0_Y0, DefaultVertexFormats.field_176599_b, ModelLoader.defaultTextureGetter());
                final IBakedModel lidModel = getOBJParts(model, "jarLid");
                final IBakedModel baseModel = getOBJParts(model, "jarBase");
                final IBakedModel oldJarModel = (IBakedModel)new BlankModel() {
                    @Nonnull
                    protected ItemOverrideList createOverrides() {
                        return new ItemOverrideList(Collections.emptyList()) {
                            @Nonnull
                            public IBakedModel handleItemState(@Nonnull final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                                return oldModelBase;
                            }
                        };
                    }
                    
                    @Nonnull
                    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
                        final BlockRenderLayer layer = MinecraftForgeClient.getRenderLayer();
                        if (layer == null) {
                            return oldModelBase.func_188616_a(state, side, rand);
                        }
                        if (layer == BlockRenderLayer.TRANSLUCENT) {
                            return baseModel.func_188616_a(state, side, rand);
                        }
                        if (layer == BlockRenderLayer.SOLID) {
                            return lidModel.func_188616_a(state, side, rand);
                        }
                        return Collections.emptyList();
                    }
                };
                replacement = (IBakedModel)new BlankModel() {
                    @Nonnull
                    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
                        return (Config.oldJarModel ? oldJarModel : originalModel).func_188616_a(state, side, rand);
                    }
                };
            }
            catch (final Exception e) {
                replacement = originalModel;
                MagicBees.logger.error("Error loading models for Bee Collector's Jar, using backup...", (Throwable)e);
            }
            event.getModelRegistry().func_82595_a((Object)ModelHandler.effectJarModel, (Object)replacement);
        }
    }
    
    @SubscribeEvent
    public void registerTextures(final TextureStitchEvent event) {
        final TextureMap map = event.getMap();
        for (int i = 0; i < MoonPhase.values().length; ++i) {
            map.func_174942_a((ResourceLocation)new MagicBeesResourceLocation("items/moondial." + i));
        }
        map.func_174942_a((ResourceLocation)new MagicBeesResourceLocation("model/jartexture"));
    }
    
    private static void linkItemTextureToBlock(final Block block) {
        final Item item = Item.func_150898_a(block);
        if (item == null || item == Items.field_190931_a) {
            return;
        }
        ModelLoader.registerItemVariants(item, new ResourceLocation[] { ModelHandler.someModel });
        final IStateMapper stateMapper = (IStateMapper)new DefaultStateMapper();
        final Map<IBlockState, ModelResourceLocation> modelLocsIbs = stateMapper.func_178130_a(block);
        final Map<Integer, ModelResourceLocation> modelLocs = Maps.newHashMap();
        for (final IBlockState state : modelLocsIbs.keySet()) {
            modelLocs.put(state.func_177230_c().func_176201_c(state), modelLocsIbs.get(state));
        }
        setItemModelLocation(item, stack -> {
            final ModelResourceLocation loc = modelLocs.get(stack.func_77952_i());
            if (loc == null) {
                return (ModelResourceLocation)modelLocs.get(0);
            }
            else {
                return loc;
            }
        }, new ModelResourceLocation[0]);
    }
    
    private static IBakedModel getOBJParts(final IModel model, final String... parts) {
        final List<String> partsList = Lists.newArrayList((Object[])parts);
        return getOBJParts(model, partsList::contains);
    }
    
    private static IBakedModel getOBJParts(final ModelLoader modelLoader, final ModelResourceLocation location, final String... parts) {
        final List<String> partsList = Lists.newArrayList((Object[])parts);
        return getOBJParts(modelLoader, location, partsList::contains);
    }
    
    private static IBakedModel getOBJParts(final ModelLoader modelLoader, final ModelResourceLocation location, final Predicate<String> filter) {
        try {
            final Field f = ModelLoader.class.getDeclaredField("stateModels");
            f.setAccessible(true);
            final Map<ModelResourceLocation, IModel> stateModels = (Map<ModelResourceLocation, IModel>)f.get(modelLoader);
            final IModel model = stateModels.get(location);
            return getOBJParts(model, filter);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    private static IBakedModel getOBJParts(IModel model, final Predicate<String> filter) {
        try {
            if (!(model instanceof OBJModel)) {
                final Class clazz = Class.forName("net.minecraftforge.client.model.ModelLoader$WeightedRandomModel");
                final Field f2 = clazz.getDeclaredField("models");
                f2.setAccessible(true);
                model = ((List)f2.get(model)).get(0);
                if (!(model instanceof OBJModel)) {
                    throw new RuntimeException("No OBJ model found for " + model.toString());
                }
            }
            final OBJModel objModel = (OBJModel)model;
            final OBJModel.MaterialLibrary lib = objModel.getMatLib().makeLibWithReplacements(ImmutableMap.of());
            final Field f3 = OBJModel.MaterialLibrary.class.getDeclaredField("groups");
            f3.setAccessible(true);
            final Map<String, OBJModel.Group> map = Maps.newHashMap(lib.getGroups());
            lib.getGroups().forEach((s, group) -> {
                if (!filter.test(s)) {
                    map.remove(s);
                }
                return;
            });
            f3.set(lib, map);
            final OBJModel newModel = new OBJModel(lib, (ResourceLocation)new MagicBeesResourceLocation("neen"));
            return newModel.bake((IModelState)ModelRotation.X0_Y0, DefaultVertexFormats.field_176599_b, ModelLoader.defaultTextureGetter());
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    private static ModelResourceLocation createMRL(final String name) {
        return new ModelResourceLocation((ResourceLocation)new MagicBeesResourceLocation(name), "inventory");
    }
    
    private static void setForestryModel(final Item item, final String resource) {
        setItemModelLocation(item, new ModelResourceLocation(new ResourceLocation("forestry", resource), "inventory"));
    }
    
    private static void setItemModels(final Item item, final int types, final IntFunction<ModelResourceLocation> loc) {
        final ModelResourceLocation[] locs = new ModelResourceLocation[types];
        for (int i = 0; i < types; ++i) {
            locs[i] = loc.apply(i);
        }
        setItemModelLocation(item, stack -> {
            int d = stack.func_77952_i();
            if (d > types || d < 0) {
                d = 0;
            }
            return locs[d];
        }, locs);
    }
    
    private static void setItemModelLocation(final Item item, final ModelResourceLocation loc) {
        setItemModelLocation(item, stack -> loc, new ModelResourceLocation[] { loc });
    }
    
    private static void setItemModelLocation(final Item item, final Function<ItemStack, ModelResourceLocation> func, final ModelResourceLocation... vars) {
        ModelLoader.registerItemVariants(item, (ResourceLocation[])vars);
        ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)new ItemMeshDefinition() {
            @Nonnull
            public ModelResourceLocation func_178113_a(@Nonnull final ItemStack stack) {
                return func.apply(stack);
            }
        });
    }
    
    private static Vector3f applyTranslationScale(final Vector3f vec) {
        vec.scale(0.0625f);
        return vec;
    }
    
    static {
        moonDialModelLocation = new ModelResourceLocation((ResourceLocation)new MagicBeesResourceLocation("moondialworkaround"), "inventory");
        effectJarModel = new ModelResourceLocation((ResourceLocation)new MagicBeesResourceLocation("effectJar"), "normal");
        effectJarModelOld = new ModelResourceLocation((ResourceLocation)new MagicBeesResourceLocation("effectJar_old"), "normal");
        someModel = new ResourceLocation("stick");
        ModelHandler.tesrRegistered = false;
        ModelHandler.effectJarLink = new ModelResourceLocation((ResourceLocation)new MagicBeesResourceLocation("runtimeLoadedEffJarModelLink"), "normal");
        item = new ItemCameraTransforms(new ItemTransformVec3f(new Vector3f(0.0f, 0.0f, 0.0f), applyTranslationScale(new Vector3f(0.0f, 3.0f, 1.0f)), new Vector3f(0.55f, 0.55f, 0.55f)), new ItemTransformVec3f(new Vector3f(0.0f, 0.0f, 0.0f), applyTranslationScale(new Vector3f(0.0f, 3.0f, 1.0f)), new Vector3f(0.55f, 0.55f, 0.55f)), new ItemTransformVec3f(new Vector3f(0.0f, -90.0f, 25.0f), applyTranslationScale(new Vector3f(1.13f, 3.2f, 1.13f)), new Vector3f(0.68f, 0.68f, 0.68f)), new ItemTransformVec3f(new Vector3f(0.0f, -90.0f, 25.0f), applyTranslationScale(new Vector3f(1.13f, 3.2f, 1.13f)), new Vector3f(0.68f, 0.68f, 0.68f)), new ItemTransformVec3f(new Vector3f(0.0f, 180.0f, 0.0f), applyTranslationScale(new Vector3f(0.0f, 13.0f, 7.0f)), new Vector3f(1.0f, 1.0f, 1.0f)), ItemTransformVec3f.field_178366_a, new ItemTransformVec3f(new Vector3f(0.0f, 0.0f, 0.0f), applyTranslationScale(new Vector3f(0.0f, 2.0f, 0.0f)), new Vector3f(0.5f, 0.5f, 0.5f)), ItemTransformVec3f.field_178366_a);
    }
}
