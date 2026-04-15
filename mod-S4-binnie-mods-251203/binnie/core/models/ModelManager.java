// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.models;

import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.client.Minecraft;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.SimpleModelState;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import java.util.Optional;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.common.model.TRSRTransformation;
import com.google.common.collect.Maps;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.registry.IRegistry;
import forestry.core.utils.ModelUtil;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ModelBakeEvent;
import java.util.Iterator;
import forestry.api.core.ForestryAPI;
import java.util.ArrayList;
import forestry.core.items.IColoredItem;
import forestry.core.blocks.IColoredBlock;
import forestry.api.core.IStateMapperRegister;
import forestry.api.core.IItemModelRegister;
import net.minecraftforge.common.model.IModelState;
import forestry.api.core.ISpriteRegister;
import forestry.core.models.BlockModelEntry;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;

@SideOnly(Side.CLIENT)
public class ModelManager implements IModelManager
{
    private static final List<BlockModelEntry> customBlockModels;
    private static final List<ISpriteRegister> spriteRegister;
    private static IModelState defaultFenceState;
    private final String modID;
    private final List<IItemModelRegister> itemModelRegisters;
    private final List<IStateMapperRegister> stateMapperRegisters;
    private final List<IColoredBlock> blockColorList;
    private final List<IColoredItem> itemColorList;
    
    public ModelManager(final String modID) {
        this.itemModelRegisters = new ArrayList<IItemModelRegister>();
        this.stateMapperRegisters = new ArrayList<IStateMapperRegister>();
        this.blockColorList = new ArrayList<IColoredBlock>();
        this.itemColorList = new ArrayList<IColoredItem>();
        this.modID = modID;
    }
    
    public static IModelState getDefaultFenceState() {
        return ModelManager.defaultFenceState;
    }
    
    @SideOnly(Side.CLIENT)
    public static void reloadSprites() {
        for (final ISpriteRegister spriteRegister : ModelManager.spriteRegister) {
            if (spriteRegister != null) {
                spriteRegister.registerSprites(ForestryAPI.textureManager);
            }
        }
    }
    
    public static void registerCustomModels(final ModelBakeEvent event) {
        final IRegistry<ModelResourceLocation, IBakedModel> registry = (IRegistry<ModelResourceLocation, IBakedModel>)event.getModelRegistry();
        for (final BlockModelEntry entry : ModelManager.customBlockModels) {
            registry.func_82595_a((Object)entry.blockModelLocation, (Object)entry.model);
            if (entry.itemModelLocation != null) {
                registry.func_82595_a((Object)entry.itemModelLocation, (Object)entry.model);
            }
        }
        final IModelState defaultBlockState = (IModelState)ModelUtil.loadModelState(new ResourceLocation("minecraft:models/block/block"));
        final IModelState defaultFenceState = (IModelState)ModelUtil.loadModelState(new ResourceLocation("minecraft:models/block/fence_inventory"));
        ModelManager.defaultFenceState = mergeStates(defaultBlockState, defaultFenceState);
    }
    
    private static IModelState mergeStates(final IModelState state, final IModelState secondaryState) {
        final Map<ItemCameraTransforms.TransformType, TRSRTransformation> tMap = Maps.newHashMap();
        final TRSRTransformation guiTransformation = secondaryState.apply((Optional)Optional.of(ItemCameraTransforms.TransformType.GUI)).get();
        tMap.putAll((Map<? extends ItemCameraTransforms.TransformType, ? extends TRSRTransformation>)PerspectiveMapWrapper.getTransforms(state));
        tMap.put(ItemCameraTransforms.TransformType.GUI, guiTransformation);
        return (IModelState)new SimpleModelState(ImmutableMap.copyOf((Map)tMap));
    }
    
    public static void registerCustomBlockModel(final BlockModelEntry index) {
        ModelManager.customBlockModels.add(index);
    }
    
    public void registerItemModel(final Item item, final int meta, final String identifier) {
        ModelLoader.setCustomModelResourceLocation(item, meta, this.getModelLocation(identifier));
    }
    
    public void registerItemModel(final Item item, final int meta, final String modID, final String identifier) {
        ModelLoader.setCustomModelResourceLocation(item, meta, this.getModelLocation(modID, identifier));
    }
    
    public void registerItemModel(final Item item, final int meta) {
        ModelLoader.setCustomModelResourceLocation(item, meta, this.getModelLocation(item));
    }
    
    public void registerItemModel(final Item item, final ItemMeshDefinition definition) {
        ModelLoader.setCustomMeshDefinition(item, definition);
    }
    
    public ModelResourceLocation getModelLocation(final Item item) {
        final String itemName = item.getRegistryName().func_110623_a();
        return this.getModelLocation(itemName);
    }
    
    public ModelResourceLocation getModelLocation(final String identifier) {
        return this.getModelLocation(this.modID, identifier);
    }
    
    public ModelResourceLocation getModelLocation(final String modID, final String identifier) {
        return new ModelResourceLocation(new ResourceLocation(modID, identifier), "inventory");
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
        if (block instanceof ISpriteRegister) {
            ModelManager.spriteRegister.add((ISpriteRegister)block);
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
        if (item instanceof ISpriteRegister) {
            ModelManager.spriteRegister.add((ISpriteRegister)item);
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
                itemModelRegister.registerModel(item, (IModelManager)this);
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
    
    static {
        customBlockModels = new ArrayList<BlockModelEntry>();
        spriteRegister = new ArrayList<ISpriteRegister>();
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
            if (block instanceof IColoredBlock) {
                return ((IColoredBlock)block).colorMultiplier(state, worldIn, pos, tintIndex);
            }
            return 16777215;
        }
        
        static {
            INSTANCE = new ColoredBlockBlockColor();
        }
    }
}
