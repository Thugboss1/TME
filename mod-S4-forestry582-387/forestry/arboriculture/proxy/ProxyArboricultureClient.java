// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.proxy;

import com.google.common.collect.Maps;
import java.util.HashSet;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.client.renderer.block.model.multipart.Multipart;
import forestry.arboriculture.models.MultipartModel;
import net.minecraftforge.client.model.IModel;
import net.minecraft.util.ResourceLocation;
import forestry.core.models.SimpleRetexturedModel;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.google.common.collect.ImmutableMap;
import forestry.api.arboriculture.IWoodType;
import com.google.common.collect.UnmodifiableIterator;
import forestry.api.arboriculture.WoodBlockKind;
import net.minecraft.util.registry.IRegistry;
import forestry.arboriculture.models.WoodTextureManager;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.ItemMeshDefinition;
import java.util.Iterator;
import forestry.arboriculture.blocks.BlockArbSlab;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import forestry.arboriculture.models.WoodModelLoader;
import forestry.arboriculture.models.ModelDefaultLeavesFruit;
import forestry.arboriculture.blocks.BlockDefaultLeavesFruit;
import forestry.arboriculture.models.ModelDefaultLeaves;
import forestry.arboriculture.blocks.BlockDefaultLeaves;
import forestry.arboriculture.models.ModelDecorativeLeaves;
import forestry.arboriculture.blocks.BlockDecorativeLeaves;
import forestry.core.models.ModelManager;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.IBakedModel;
import forestry.core.models.BlockModelEntry;
import forestry.arboriculture.ModuleArboriculture;
import forestry.arboriculture.models.ModelLeaves;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.arboriculture.IWoodItemMeshDefinition;
import net.minecraft.item.Item;
import forestry.api.arboriculture.IWoodStateMapper;
import forestry.arboriculture.IWoodTyped;
import java.util.Map;
import forestry.core.models.WoodModelEntry;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ProxyArboricultureClient extends ProxyArboriculture
{
    private static final Set<WoodModelEntry> woodModelEntrys;
    private static final Map<IWoodTyped, IWoodStateMapper> stateMappers;
    private static final Map<Item, IWoodItemMeshDefinition> shapers;
    
    @Override
    public void initializeModels() {
        final ModelResourceLocation blockModelLocation = new ModelResourceLocation("forestry:leaves");
        final ModelResourceLocation itemModelLocation = new ModelResourceLocation("forestry:leaves", "inventory");
        final BlockModelEntry blockModelIndex = new BlockModelEntry(blockModelLocation, itemModelLocation, (IBakedModel)new ModelLeaves(), (Block)ModuleArboriculture.getBlocks().leaves);
        ModelManager.getInstance().registerCustomBlockModel(blockModelIndex);
        for (final BlockDecorativeLeaves leaves : ModuleArboriculture.getBlocks().leavesDecorative) {
            final String resourceName = "forestry:leaves.decorative." + leaves.getBlockNumber();
            final ModelResourceLocation blockModelLocation2 = new ModelResourceLocation(resourceName);
            final ModelResourceLocation itemModeLocation = new ModelResourceLocation(resourceName, "inventory");
            final BlockModelEntry blockModelIndex2 = new BlockModelEntry(blockModelLocation2, itemModeLocation, (IBakedModel)new ModelDecorativeLeaves(), leaves);
            ModelManager.getInstance().registerCustomBlockModel(blockModelIndex2);
        }
        for (final BlockDefaultLeaves leaves2 : ModuleArboriculture.getBlocks().leavesDefault) {
            final String resourceName = "forestry:leaves.default." + leaves2.getBlockNumber();
            final ModelResourceLocation blockModelLocation2 = new ModelResourceLocation(resourceName);
            final ModelResourceLocation itemModeLocation = new ModelResourceLocation(resourceName, "inventory");
            final BlockModelEntry blockModelIndex2 = new BlockModelEntry(blockModelLocation2, itemModeLocation, (IBakedModel)new ModelDefaultLeaves(), (Block)leaves2);
            ModelManager.getInstance().registerCustomBlockModel(blockModelIndex2);
        }
        for (final BlockDefaultLeavesFruit leaves3 : ModuleArboriculture.getBlocks().leavesDefaultFruit) {
            final String resourceName = "forestry:leaves.default.fruit." + leaves3.getBlockNumber();
            final ModelResourceLocation blockModelLocation2 = new ModelResourceLocation(resourceName);
            final ModelResourceLocation itemModeLocation = new ModelResourceLocation(resourceName, "inventory");
            final BlockModelEntry blockModelIndex2 = new BlockModelEntry(blockModelLocation2, itemModeLocation, (IBakedModel)new ModelDefaultLeavesFruit(), (Block)leaves3);
            ModelManager.getInstance().registerCustomBlockModel(blockModelIndex2);
        }
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)WoodModelLoader.INSTANCE);
        for (final BlockArbSlab slab : ModuleArboriculture.getBlocks().slabsDouble) {
            this.registerWoodModel(slab, true);
        }
        for (final BlockArbSlab slab : ModuleArboriculture.getBlocks().slabsDoubleFireproof) {
            this.registerWoodModel(slab, true);
        }
    }
    
    public static void registerWoodMeshDefinition(final Item item, final IWoodItemMeshDefinition definition) {
        ModelManager.getInstance().registerItemModel(item, (ItemMeshDefinition)definition);
        ProxyArboricultureClient.shapers.put(item, definition);
    }
    
    public static void registerWoodStateMapper(final Block block, final IWoodStateMapper stateMapper) {
        if (block instanceof IWoodTyped) {
            final IWoodTyped woodTyped = (IWoodTyped)block;
            ModelLoader.setCustomStateMapper(block, (IStateMapper)stateMapper);
            ProxyArboricultureClient.stateMappers.put(woodTyped, stateMapper);
        }
    }
    
    @SubscribeEvent
    public <T extends Block & IWoodTyped> void onModelBake(final ModelBakeEvent event) {
        final IRegistry<ModelResourceLocation, IBakedModel> registry = (IRegistry<ModelResourceLocation, IBakedModel>)event.getModelRegistry();
        for (final WoodModelEntry<T> entry : ProxyArboricultureClient.woodModelEntrys) {
            final T woodTyped = entry.woodTyped;
            final WoodBlockKind woodKind = woodTyped.getBlockKind();
            final IWoodStateMapper woodMapper = ProxyArboricultureClient.stateMappers.get(woodTyped);
            for (final IBlockState blockState : woodTyped.func_176194_O().func_177619_a()) {
                IWoodType woodType;
                ItemStack itemStack;
                if (entry.withVariants) {
                    final int meta = woodTyped.func_176201_c(blockState);
                    woodType = woodTyped.getWoodType(meta);
                    itemStack = new ItemStack((Block)woodTyped, 1, meta);
                }
                else {
                    woodType = woodTyped.getWoodType(0);
                    itemStack = new ItemStack((Block)woodTyped);
                }
                final IWoodItemMeshDefinition definition = ProxyArboricultureClient.shapers.get(itemStack.func_77973_b());
                final ImmutableMap<String, String> textures = WoodTextureManager.getTextures(woodType, woodKind);
                if (definition != null) {
                    this.retextureItemModel(registry, textures, woodType, woodKind, itemStack, definition);
                }
                if (woodMapper != null) {
                    this.retexturBlockModel(registry, textures, woodType, woodKind, blockState, woodMapper);
                }
            }
        }
    }
    
    private void retextureItemModel(final IRegistry<ModelResourceLocation, IBakedModel> registry, final ImmutableMap<String, String> textures, final IWoodType woodType, final WoodBlockKind woodKind, final ItemStack itemStack, final IWoodItemMeshDefinition woodDefinition) {
        if (woodKind != WoodBlockKind.DOOR) {
            final ResourceLocation defaultModelLocation = woodDefinition.getDefaultModelLocation(itemStack);
            final IModel basicItemModel = ModelLoaderRegistry.getModelOrMissing(defaultModelLocation);
            final ModelResourceLocation basicItemLocation = woodDefinition.func_178113_a(itemStack);
            final IModel retextureModel = woodKind.retextureModel(basicItemModel, woodType, textures);
            registry.func_82595_a((Object)basicItemLocation, (Object)new SimpleRetexturedModel(retextureModel));
        }
    }
    
    private void retexturBlockModel(final IRegistry<ModelResourceLocation, IBakedModel> registry, final ImmutableMap<String, String> textures, final IWoodType woodType, final WoodBlockKind woodKind, final IBlockState blockState, final IWoodStateMapper woodMapper) {
        final ModelResourceLocation defaultModelResourceLocation = woodMapper.getDefaultModelResourceLocation(blockState);
        final IModel basicModel = ModelLoaderRegistry.getModelOrMissing((ResourceLocation)defaultModelResourceLocation);
        if (basicModel instanceof MultipartModel) {
            final MultipartModel multipartModel = (MultipartModel)basicModel;
            final Multipart multipart = multipartModel.getMultipart();
            multipart.func_188138_a(blockState.func_177230_c().func_176194_O());
        }
        final ModelResourceLocation basicLocation = woodMapper.getModelLocation(blockState);
        final IModel retextureModel = woodKind.retextureModel(basicModel, woodType, textures);
        registry.func_82595_a((Object)basicLocation, (Object)new SimpleRetexturedModel(retextureModel));
    }
    
    @Override
    public <T extends Block & IWoodTyped> void registerWoodModel(final T woodTyped, final boolean withVariants) {
        ProxyArboricultureClient.woodModelEntrys.add(new WoodModelEntry(woodTyped, withVariants));
    }
    
    @Override
    public int getFoliageColorBasic() {
        return ColorizerFoliage.func_77468_c();
    }
    
    @Override
    public int getFoliageColorBirch() {
        return ColorizerFoliage.func_77469_b();
    }
    
    @Override
    public int getFoliageColorPine() {
        return ColorizerFoliage.func_77466_a();
    }
    
    static {
        woodModelEntrys = new HashSet<WoodModelEntry>();
        stateMappers = Maps.newIdentityHashMap();
        shapers = Maps.newHashMap();
    }
}
