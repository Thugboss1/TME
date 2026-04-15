// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.models;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import forestry.api.core.ForestryAPI;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.registry.IRegistry;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import forestry.core.utils.ModelUtil;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import com.google.common.base.Preconditions;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.item.Item;
import java.util.HashSet;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraftforge.common.model.IModelState;
import forestry.core.items.IColoredItem;
import forestry.core.blocks.IColoredBlock;
import forestry.api.core.IStateMapperRegister;
import forestry.api.core.IItemModelRegister;
import java.util.Set;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;

@SideOnly(Side.CLIENT)
public class ModelManager implements IModelManager
{
    private static final ModelManager instance;
    private final List<BlockModelEntry> customBlockModels;
    private final List<ModelEntry> customModels;
    private final Set<IItemModelRegister> itemModelRegisters;
    private final Set<IStateMapperRegister> stateMapperRegisters;
    private final Set<IColoredBlock> blockColorList;
    private final Set<IColoredItem> itemColorList;
    @Nullable
    private IModelState defaultBlockState;
    @Nullable
    private IModelState defaultItemState;
    
    public ModelManager() {
        this.customBlockModels = new ArrayList<BlockModelEntry>();
        this.customModels = new ArrayList<ModelEntry>();
        this.itemModelRegisters = new HashSet<IItemModelRegister>();
        this.stateMapperRegisters = new HashSet<IStateMapperRegister>();
        this.blockColorList = new HashSet<IColoredBlock>();
        this.itemColorList = new HashSet<IColoredItem>();
    }
    
    public static ModelManager getInstance() {
        return ModelManager.instance;
    }
    
    @Override
    public void registerItemModel(final Item item, final int meta, final String identifier) {
        ModelLoader.setCustomModelResourceLocation(item, meta, this.getModelLocation(identifier));
    }
    
    @Override
    public void registerItemModel(final Item item, final int meta, final String modID, final String identifier) {
        ModelLoader.setCustomModelResourceLocation(item, meta, this.getModelLocation(modID, identifier));
    }
    
    @Override
    public void registerItemModel(final Item item, final int meta) {
        ModelLoader.setCustomModelResourceLocation(item, meta, this.getModelLocation(item));
    }
    
    @Override
    public void registerItemModel(final Item item, final ItemMeshDefinition definition) {
        ModelLoader.setCustomMeshDefinition(item, definition);
    }
    
    @Override
    public ModelResourceLocation getModelLocation(final Item item) {
        final ResourceLocation resourceLocation = item.getRegistryName();
        Preconditions.checkNotNull((Object)resourceLocation);
        final String itemName = resourceLocation.func_110623_a();
        return this.getModelLocation(itemName);
    }
    
    @Override
    public ModelResourceLocation getModelLocation(final String identifier) {
        return this.getModelLocation("forestry", identifier);
    }
    
    @Override
    public ModelResourceLocation getModelLocation(final String modID, final String identifier) {
        return new ModelResourceLocation(modID + ":" + identifier, "inventory");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerBlockClient(final Block block) {
        if (block instanceof IItemModelRegister) {
            this.itemModelRegisters.add((IItemModelRegister)block);
        }
        if (block instanceof IStateMapperRegister) {
            this.stateMapperRegisters.add((IStateMapperRegister)block);
        }
        if (block instanceof IColoredBlock) {
            this.blockColorList.add((IColoredBlock)block);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerItemClient(final Item item) {
        if (item instanceof IItemModelRegister) {
            this.itemModelRegisters.add((IItemModelRegister)item);
        }
        if (item instanceof IColoredItem) {
            this.itemColorList.add((IColoredItem)item);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        for (final IItemModelRegister itemModelRegister : this.itemModelRegisters) {
            Item item = null;
            if (itemModelRegister instanceof Block) {
                item = Item.func_150898_a((Block)itemModelRegister);
            }
            else if (itemModelRegister instanceof Item) {
                item = (Item)itemModelRegister;
            }
            if (item != null) {
                itemModelRegister.registerModel(item, this);
            }
        }
        for (final IStateMapperRegister stateMapperRegister : this.stateMapperRegisters) {
            stateMapperRegister.registerStateMapper();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerItemAndBlockColors() {
        final Minecraft minecraft = Minecraft.func_71410_x();
        final BlockColors blockColors = minecraft.func_184125_al();
        for (final IColoredBlock blockColor : this.blockColorList) {
            if (blockColor instanceof Block) {
                blockColors.func_186722_a((IBlockColor)ColoredBlockBlockColor.INSTANCE, new Block[] { (Block)blockColor });
            }
        }
        final ItemColors itemColors = minecraft.getItemColors();
        for (final IColoredItem itemColor : this.itemColorList) {
            if (itemColor instanceof Item) {
                itemColors.func_186730_a((IItemColor)ColoredItemItemColor.INSTANCE, new Item[] { (Item)itemColor });
            }
        }
    }
    
    public IModelState getDefaultBlockState() {
        if (this.defaultBlockState == null) {
            this.defaultBlockState = (IModelState)ModelUtil.loadModelState(new ResourceLocation("minecraft:models/block/block"));
        }
        return this.defaultBlockState;
    }
    
    public IModelState getDefaultItemState() {
        if (this.defaultItemState == null) {
            this.defaultItemState = (IModelState)ModelUtil.loadModelState(new ResourceLocation("minecraft:models/item/generated"));
        }
        return this.defaultItemState;
    }
    
    public void registerCustomBlockModel(final BlockModelEntry index) {
        this.customBlockModels.add(index);
        if (index.addStateMapper) {
            final StateMapperBase ignoreState = new BlockModeStateMapper(index);
            ModelLoader.setCustomStateMapper(index.block, (IStateMapper)ignoreState);
        }
    }
    
    public void registerCustomModel(final ModelEntry index) {
        this.customModels.add(index);
    }
    
    public void onBakeModels(final ModelBakeEvent event) {
        final IRegistry<ModelResourceLocation, IBakedModel> registry = (IRegistry<ModelResourceLocation, IBakedModel>)event.getModelRegistry();
        for (final BlockModelEntry entry : this.customBlockModels) {
            registry.func_82595_a((Object)entry.blockModelLocation, (Object)entry.model);
            if (entry.itemModelLocation != null) {
                registry.func_82595_a((Object)entry.itemModelLocation, (Object)entry.model);
            }
        }
        for (final ModelEntry entry2 : this.customModels) {
            registry.func_82595_a((Object)entry2.modelLocation, (Object)entry2.model);
        }
    }
    
    static {
        instance = new ModelManager();
        ForestryAPI.modelManager = ModelManager.instance;
    }
    
    @SideOnly(Side.CLIENT)
    private static class ColoredItemItemColor implements IItemColor
    {
        public static final ColoredItemItemColor INSTANCE;
        
        public int func_186726_a(final ItemStack stack, final int tintIndex) {
            final Item item = stack.func_77973_b();
            if (item instanceof IColoredItem) {
                return ((IColoredItem)item).getColorFromItemstack(stack, tintIndex);
            }
            return 16777215;
        }
        
        static {
            INSTANCE = new ColoredItemItemColor();
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static class ColoredBlockBlockColor implements IBlockColor
    {
        public static final ColoredBlockBlockColor INSTANCE;
        
        public int func_186720_a(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
            final Block block = state.func_177230_c();
            if (block instanceof IColoredBlock && worldIn != null && pos != null) {
                return ((IColoredBlock)block).colorMultiplier(state, worldIn, pos, tintIndex);
            }
            return 16777215;
        }
        
        static {
            INSTANCE = new ColoredBlockBlockColor();
        }
    }
    
    private static class BlockModeStateMapper extends StateMapperBase
    {
        private final BlockModelEntry index;
        
        public BlockModeStateMapper(final BlockModelEntry index) {
            this.index = index;
        }
        
        protected ModelResourceLocation func_178132_a(final IBlockState iBlockState) {
            return this.index.blockModelLocation;
        }
    }
}
