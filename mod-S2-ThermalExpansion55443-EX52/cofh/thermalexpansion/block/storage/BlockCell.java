// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.storage;

import cofh.thermalfoundation.item.ItemUpgrade;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.init.Blocks;
import cofh.thermalfoundation.item.ItemMaterial;
import cofh.thermalexpansion.item.ItemFrame;
import cofh.thermalexpansion.ThermalExpansion;
import cofh.core.block.BlockCore;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.client.renderer.block.model.IBakedModel;
import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.model.bakery.CCBakeryModel;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import cofh.core.util.StateMapper;
import cofh.thermalexpansion.render.BakeryCell;
import codechicken.lib.model.bakery.generation.IBakery;
import codechicken.lib.model.bakery.ModelBakery;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import cofh.core.util.helpers.ReconfigurableHelper;
import cofh.core.util.helpers.BlockHelper;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.thermalexpansion.init.TEProps;
import codechicken.lib.model.bakery.ModelErrorStateProperty;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import codechicken.lib.model.bakery.IBakeryProvider;
import cofh.core.render.IModelRegister;
import cofh.thermalexpansion.block.BlockTEBase;

public class BlockCell extends BlockTEBase implements IModelRegister, IBakeryProvider
{
    public static boolean enable;
    public static boolean enableCreative;
    public static boolean enableSecurity;
    public static boolean enableClassicRecipes;
    public static boolean enableUpgradeKitCrafting;
    public static ItemStack[] cell;
    public static ItemStack cellCreative;
    public static ItemBlockCell itemBlock;
    
    public BlockCell() {
        super(Material.field_151573_f);
        this.func_149663_c("cell");
        this.func_149711_c(15.0f);
        this.func_149752_b(25.0f);
        this.func_180632_j(this.func_176194_O().func_177621_b());
    }
    
    protected BlockStateContainer func_180661_e() {
        final BlockStateContainer.Builder builder = new BlockStateContainer.Builder((Block)this);
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)TEProps.TILE_CELL });
        return builder.build();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (BlockCell.enable) {
            if (TEProps.creativeTabShowAllBlockLevels) {
                for (int j = 0; j <= 4; ++j) {
                    items.add((Object)BlockCell.itemBlock.setDefaultTag(new ItemStack((Block)this), j));
                }
            }
            else {
                items.add((Object)BlockCell.itemBlock.setDefaultTag(new ItemStack((Block)this), TEProps.creativeTabLevel));
            }
            if (TEProps.creativeTabShowCreative) {
                items.add((Object)BlockCell.itemBlock.setCreativeTag(new ItemStack((Block)this)));
            }
        }
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)new TileCell();
    }
    
    @Override
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase living, final ItemStack stack) {
        if (stack.func_77978_p() != null) {
            final TileCell tile = (TileCell)world.func_175625_s(pos);
            tile.isCreative = stack.func_77978_p().func_74767_n("Creative");
            tile.enchantHolding = (short)MathHelper.clamp(EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack), 0, 32767);
            tile.setLevel(stack.func_77978_p().func_74771_c("Level"));
            tile.amountRecv = stack.func_77978_p().func_74762_e("Recv");
            tile.amountSend = stack.func_77978_p().func_74762_e("Send");
            tile.setEnergyStored(stack.func_77978_p().func_74762_e("Energy"));
            final int facing = BlockHelper.determineXZPlaceFacing(living);
            final int storedFacing = ReconfigurableHelper.getFacing(stack);
            final byte[] sideCache = ReconfigurableHelper.getSideCache(stack, tile.getDefaultSides());
            tile.sideCache[0] = sideCache[0];
            tile.sideCache[1] = sideCache[1];
            tile.sideCache[facing] = sideCache[storedFacing];
            tile.sideCache[BlockHelper.getLeftSide(facing)] = sideCache[BlockHelper.getLeftSide(storedFacing)];
            tile.sideCache[BlockHelper.getRightSide(facing)] = sideCache[BlockHelper.getRightSide(storedFacing)];
            tile.sideCache[BlockHelper.getOppositeSide(facing)] = sideCache[BlockHelper.getOppositeSide(storedFacing)];
        }
        super.func_180633_a(world, pos, state, living, stack);
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public NBTTagCompound getItemStackTag(final IBlockAccess world, final BlockPos pos) {
        final NBTTagCompound retTag = super.getItemStackTag(world, pos);
        final TileCell tile = (TileCell)world.func_175625_s(pos);
        if (tile != null) {
            if (tile.enchantHolding > 0) {
                CoreEnchantments.addEnchantment(retTag, CoreEnchantments.holding, (int)tile.enchantHolding);
            }
            retTag.func_74768_a("Recv", tile.amountRecv);
            retTag.func_74768_a("Send", tile.amountSend);
        }
        return retTag;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || layer == BlockRenderLayer.TRANSLUCENT;
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ModelBakery.handleExtendedState((IExtendedBlockState)super.getExtendedState(state, world, pos), world, pos);
    }
    
    @SideOnly(Side.CLIENT)
    public IBakery getBakery() {
        return (IBakery)BakeryCell.INSTANCE;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final StateMapper mapper = new StateMapper("thermalexpansion", "cell", "cell");
        ModelLoader.setCustomModelResourceLocation((Item)BlockCell.itemBlock, 0, mapper.location);
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)mapper);
        ModelLoader.setCustomMeshDefinition((Item)BlockCell.itemBlock, (ItemMeshDefinition)mapper);
        ModelRegistryHelper.register(mapper.location, (IBakedModel)new CCBakeryModel());
        ModelBakery.registerBlockKeyGenerator((Block)this, state -> {
            final TileCell cell = (TileCell)state.getValue((IUnlistedProperty)TEProps.TILE_CELL);
            final StringBuilder builder = new StringBuilder(ModelBakery.defaultBlockKeyGenerator.generateKey(state));
            builder.append(",creative=").append(cell.isCreative);
            builder.append(",level=").append(cell.getLevel());
            builder.append(",holding=").append(cell.enchantHolding);
            builder.append(",facing=").append(cell.getFacing());
            builder.append(",scale=").append(cell.getLightValue());
            builder.append(",side_config{");
            for (final int i : cell.sideCache) {
                builder.append(",").append(i);
            }
            builder.append("}");
            return builder.toString();
        });
        ModelBakery.registerItemKeyGenerator((Item)BlockCell.itemBlock, stack -> ModelBakery.defaultItemKeyGenerator.generateKey(stack) + ",creative=" + BlockCell.itemBlock.isCreative(stack) + ",level=" + BlockCell.itemBlock.getLevel(stack));
    }
    
    public boolean preInit() {
        this.setRegistryName("cell");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        (BlockCell.itemBlock = new ItemBlockCell((BlockCore)this)).setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)BlockCell.itemBlock);
        TileCell.initialize();
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        BlockCell.cell = new ItemStack[5];
        for (int i = 0; i < 5; ++i) {
            BlockCell.cell[i] = BlockCell.itemBlock.setDefaultTag(new ItemStack((Block)this), i);
        }
        BlockCell.cellCreative = BlockCell.itemBlock.setCreativeTag(new ItemStack((Block)this));
        this.addRecipes();
        this.addUpgradeRecipes();
        this.addClassicRecipes();
        return true;
    }
    
    private void addRecipes() {
        if (BlockCell.enable) {
            RecipeHelper.addShapedRecipe(BlockCell.cell[0], new Object[] { " X ", "ICI", " P ", 'C', ItemFrame.frameCell0, 'I', "ingotLead", 'P', ItemMaterial.powerCoilElectrum, 'X', Blocks.field_150451_bX });
        }
    }
    
    private void addUpgradeRecipes() {
        if (!BlockCell.enableUpgradeKitCrafting || !BlockCell.enable) {
            return;
        }
        if (!BlockCell.enableClassicRecipes) {
            for (int j = 0; j < 4; ++j) {
                RecipeHelper.addShapelessUpgradeKitRecipe(BlockCell.cell[j + 1], new Object[] { BlockCell.cell[j], ItemUpgrade.upgradeIncremental[j] });
            }
            for (int j = 1; j < 4; ++j) {
                for (int k = 0; k <= j; ++k) {
                    RecipeHelper.addShapelessUpgradeKitRecipe(BlockCell.cell[j + 1], new Object[] { BlockCell.cell[k], ItemUpgrade.upgradeFull[j] });
                }
            }
        }
        for (int j = 0; j < 5; ++j) {
            RecipeHelper.addShapelessUpgradeKitRecipe(BlockCell.cellCreative, new Object[] { BlockCell.cell[j], ItemUpgrade.upgradeCreative });
        }
    }
    
    private void addClassicRecipes() {
        if (!BlockCell.enableClassicRecipes || !BlockCell.enable) {
            return;
        }
        RecipeHelper.addShapedRecipe(BlockCell.cell[1], new Object[] { "YXY", "ICI", "YPY", 'C', ItemFrame.frameCell0, 'I', "ingotLead", 'P', ItemMaterial.powerCoilElectrum, 'X', Blocks.field_150451_bX, 'Y', "ingotInvar" });
        RecipeHelper.addShapedRecipe(BlockCell.cell[1], new Object[] { " X ", "ICI", " P ", 'C', ItemFrame.frameCell1, 'I', "ingotLead", 'P', ItemMaterial.powerCoilElectrum, 'X', Blocks.field_150451_bX });
        RecipeHelper.addShapedRecipe(BlockCell.cell[2], new Object[] { " X ", "ICI", " P ", 'C', ItemFrame.frameCell2Filled, 'I', "ingotLead", 'P', ItemMaterial.powerCoilElectrum, 'X', "ingotSilver" });
        RecipeHelper.addShapedRecipe(BlockCell.cell[3], new Object[] { " X ", "ICI", " P ", 'C', ItemFrame.frameCell3Filled, 'I', "ingotLead", 'P', ItemMaterial.powerCoilElectrum, 'X', "ingotSilver" });
        RecipeHelper.addShapedRecipe(BlockCell.cell[4], new Object[] { " X ", "ICI", " P ", 'C', ItemFrame.frameCell4Filled, 'I', "ingotLead", 'P', ItemMaterial.powerCoilElectrum, 'X', "ingotSilver" });
        RecipeHelper.addShapedUpgradeRecipe(BlockCell.cell[1], new Object[] { " I ", "ICI", " I ", 'C', BlockCell.cell[0], 'I', "ingotInvar" });
        RecipeHelper.addShapedUpgradeRecipe(BlockCell.cell[3], new Object[] { " I ", "ICI", " I ", 'C', BlockCell.cell[2], 'I', "ingotSignalum" });
        RecipeHelper.addShapedUpgradeRecipe(BlockCell.cell[4], new Object[] { " I ", "ICI", " I ", 'C', BlockCell.cell[3], 'I', "ingotEnderium" });
    }
    
    static {
        BlockCell.enable = true;
        BlockCell.enableCreative = true;
        BlockCell.enableSecurity = true;
        BlockCell.enableClassicRecipes = false;
        BlockCell.enableUpgradeKitCrafting = false;
    }
}
