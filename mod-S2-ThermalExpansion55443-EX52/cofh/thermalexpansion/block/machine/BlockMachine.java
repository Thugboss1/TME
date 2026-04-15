// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.machine;

import net.minecraft.util.IStringSerializable;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalfoundation.item.ItemUpgrade;
import net.minecraft.init.Items;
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
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import codechicken.lib.texture.TextureUtils;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.thermalexpansion.render.BakeryMachine;
import codechicken.lib.model.bakery.generation.IBakery;
import codechicken.lib.model.bakery.ModelBakery;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import cofh.core.util.helpers.FluidHelper;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import cofh.core.util.helpers.ReconfigurableHelper;
import cofh.core.util.helpers.BlockHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.thermalexpansion.init.TEProps;
import codechicken.lib.model.bakery.ModelErrorStateProperty;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.PropertyEnum;
import codechicken.lib.texture.IWorldBlockTextureProvider;
import codechicken.lib.model.bakery.IBakeryProvider;
import cofh.core.render.IModelRegister;
import cofh.thermalexpansion.block.BlockTEBase;

public class BlockMachine extends BlockTEBase implements IModelRegister, IBakeryProvider, IWorldBlockTextureProvider
{
    public static final PropertyEnum<Type> VARIANT;
    public static boolean[] enable;
    public static boolean enableClassicRecipes;
    public static boolean enableUpgradeKitCrafting;
    public static ItemStack machineFurnace;
    public static ItemStack machinePulverizer;
    public static ItemStack machineSawmill;
    public static ItemStack machineSmelter;
    public static ItemStack machineInsolator;
    public static ItemStack machineCompactor;
    public static ItemStack machineCrucible;
    public static ItemStack machineRefinery;
    public static ItemStack machineTransposer;
    public static ItemStack machineCharger;
    public static ItemStack machineCentrifuge;
    public static ItemStack machineCrafter;
    public static ItemStack machineBrewer;
    public static ItemStack machineEnchanter;
    public static ItemStack machinePrecipitator;
    public static ItemStack machineExtruder;
    public static ItemBlockMachine itemBlock;
    
    public BlockMachine() {
        super(Material.field_151573_f);
        this.func_149663_c("machine");
        this.func_149711_c(15.0f);
        this.func_149752_b(25.0f);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockMachine.VARIANT, (Comparable)Type.FURNACE));
    }
    
    protected BlockStateContainer func_180661_e() {
        final BlockStateContainer.Builder builder = new BlockStateContainer.Builder((Block)this);
        builder.add(new IProperty[] { (IProperty)BlockMachine.VARIANT });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)TEProps.TILE_MACHINE });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)TEProps.BAKERY_WORLD });
        return builder.build();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (int i = 0; i < Type.values().length; ++i) {
            if (BlockMachine.enable[i]) {
                if (TEProps.creativeTabShowAllBlockLevels) {
                    for (int j = 0; j <= 4; ++j) {
                        items.add((Object)BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, i), j));
                    }
                }
                else {
                    items.add((Object)BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, i), TEProps.creativeTabLevel));
                }
                if (TEProps.creativeTabShowCreative) {
                    items.add((Object)BlockMachine.itemBlock.setCreativeTag(new ItemStack((Block)this, 1, i)));
                }
            }
        }
    }
    
    public String getUnlocalizedName(final ItemStack stack) {
        return "tile.thermalexpansion.machine." + Type.values()[ItemHelper.getItemDamage(stack)].func_176610_l() + ".name";
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockMachine.VARIANT, (Comparable)Type.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockMachine.VARIANT)).getMetadata();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockMachine.VARIANT)).getMetadata();
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        final int meta = state.func_177230_c().func_176201_c(state);
        if (meta >= Type.values().length) {
            return null;
        }
        switch (Type.values()[meta]) {
            case FURNACE: {
                return (TileEntity)new TileFurnace();
            }
            case PULVERIZER: {
                return (TileEntity)new TilePulverizer();
            }
            case SAWMILL: {
                return (TileEntity)new TileSawmill();
            }
            case SMELTER: {
                return (TileEntity)new TileSmelter();
            }
            case INSOLATOR: {
                return (TileEntity)new TileInsolator();
            }
            case COMPACTOR: {
                return (TileEntity)new TileCompactor();
            }
            case CRUCIBLE: {
                return (TileEntity)new TileCrucible();
            }
            case REFINERY: {
                return (TileEntity)new TileRefinery();
            }
            case TRANSPOSER: {
                return (TileEntity)new TileTransposer();
            }
            case CHARGER: {
                return (TileEntity)new TileCharger();
            }
            case CENTRIFUGE: {
                return (TileEntity)new TileCentrifuge();
            }
            case CRAFTER: {
                return (TileEntity)new TileCrafter();
            }
            case BREWER: {
                return (TileEntity)new TileBrewer();
            }
            case ENCHANTER: {
                return (TileEntity)new TileEnchanter();
            }
            case PRECIPITATOR: {
                return (TileEntity)new TilePrecipitator();
            }
            case EXTRUDER: {
                return (TileEntity)new TileExtruder();
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase living, final ItemStack stack) {
        if (stack.func_77978_p() != null) {
            final TileMachineBase tile = (TileMachineBase)world.func_175625_s(pos);
            tile.setLevel(stack.func_77978_p().func_74771_c("Level"));
            tile.readAugmentsFromNBT(stack.func_77978_p());
            tile.updateAugmentStatus();
            tile.setEnergyStored(stack.func_77978_p().func_74762_e("Energy"));
            final int facing = BlockHelper.determineXZPlaceFacing(living);
            final int storedFacing = ReconfigurableHelper.getFacing(stack);
            final byte[] sideCache = ReconfigurableHelper.getSideCache(stack, tile.getDefaultSides());
            for (int i = 0; i < sideCache.length; ++i) {
                if (sideCache[i] >= tile.getNumConfig(i)) {
                    sideCache[i] = 0;
                }
            }
            tile.sideCache[0] = sideCache[0];
            tile.sideCache[1] = sideCache[1];
            tile.sideCache[facing] = 0;
            tile.sideCache[BlockHelper.getLeftSide(facing)] = sideCache[BlockHelper.getLeftSide(storedFacing)];
            tile.sideCache[BlockHelper.getRightSide(facing)] = sideCache[BlockHelper.getRightSide(storedFacing)];
            tile.sideCache[BlockHelper.getOppositeSide(facing)] = sideCache[BlockHelper.getOppositeSide(storedFacing)];
        }
        super.func_180633_a(world, pos, state, living, stack);
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return true;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    @Override
    public boolean onBlockActivatedDelegate(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileMachineBase tile = (TileMachineBase)world.func_175625_s(pos);
        if (tile == null || !tile.canPlayerAccess(player)) {
            return false;
        }
        if (tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null)) {
            final ItemStack heldItem = player.func_184586_b(hand);
            final IFluidHandler handler = (IFluidHandler)tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null);
            if (FluidHelper.isFluidHandler(heldItem)) {
                FluidHelper.interactWithHandler(heldItem, handler, player, hand);
                return true;
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.SOLID || layer == BlockRenderLayer.CUTOUT;
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ModelBakery.handleExtendedState((IExtendedBlockState)super.getExtendedState(state, world, pos), world, pos);
    }
    
    public IBakery getBakery() {
        return (IBakery)BakeryMachine.INSTANCE;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTexture(final EnumFacing side, final ItemStack stack) {
        if (side == EnumFacing.DOWN) {
            return TETextures.MACHINE_BOTTOM;
        }
        if (side == EnumFacing.UP) {
            return TETextures.MACHINE_TOP;
        }
        return (side != EnumFacing.NORTH) ? TETextures.MACHINE_SIDE : TETextures.MACHINE_FACE[stack.func_77960_j() % Type.values().length];
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTexture(final EnumFacing side, final IBlockState state, final BlockRenderLayer layer, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileMachineBase) {
            final TileMachineBase tile = (TileMachineBase)tileEntity;
            return tile.getTexture(side.ordinal(), (layer != BlockRenderLayer.SOLID) ? 1 : 0);
        }
        return TextureUtils.getMissingSprite();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final StateMap.Builder stateMap = new StateMap.Builder();
        stateMap.func_178442_a(new IProperty[] { (IProperty)BlockMachine.VARIANT });
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)stateMap.func_178441_a());
        final ModelResourceLocation location = new ModelResourceLocation(this.getRegistryName(), "normal");
        for (final Type type : Type.values()) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), type.getMetadata(), location);
        }
        ModelRegistryHelper.register(location, (IBakedModel)new CCBakeryModel());
        ModelBakery.registerBlockKeyGenerator((Block)this, state -> {
            final TileMachineBase tile = (TileMachineBase)state.getValue((IUnlistedProperty)TEProps.TILE_MACHINE);
            final StringBuilder builder = new StringBuilder(state.func_177230_c().getRegistryName() + "|" + state.func_177230_c().func_176201_c((IBlockState)state));
            builder.append(",creative=").append(tile.isCreative);
            builder.append(",level=").append(tile.getLevel());
            builder.append(",facing=").append(tile.getFacing());
            builder.append(",active=").append(tile.isActive);
            builder.append(",side_config={");
            for (final int i : tile.sideCache) {
                builder.append(",").append(i);
            }
            builder.append("}");
            if (tile.hasFluidUnderlay() && tile.isActive) {
                final FluidStack stack = tile.getRenderFluid();
                builder.append(",fluid=").append((stack != null) ? Integer.valueOf(FluidHelper.getFluidHash(stack)) : tile.getTexture(tile.getFacing(), 0).func_94215_i());
            }
            return builder.toString();
        });
        ModelBakery.registerItemKeyGenerator((Item)BlockMachine.itemBlock, stack -> ModelBakery.defaultItemKeyGenerator.generateKey(stack) + ",creative=" + BlockMachine.itemBlock.isCreative(stack) + ",level=" + BlockMachine.itemBlock.getLevel(stack));
    }
    
    public boolean preInit() {
        this.setRegistryName("machine");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        (BlockMachine.itemBlock = new ItemBlockMachine((BlockCore)this)).setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)BlockMachine.itemBlock);
        TileMachineBase.config();
        TileFurnace.initialize();
        TilePulverizer.initialize();
        TileSawmill.initialize();
        TileSmelter.initialize();
        TileInsolator.initialize();
        TileCompactor.initialize();
        TileCrucible.initialize();
        TileRefinery.initialize();
        TileTransposer.initialize();
        TileCharger.initialize();
        TileCentrifuge.initialize();
        TileCrafter.initialize();
        TileBrewer.initialize();
        TileEnchanter.initialize();
        TilePrecipitator.initialize();
        TileExtruder.initialize();
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        BlockMachine.machineFurnace = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.FURNACE.getMetadata()));
        BlockMachine.machinePulverizer = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.PULVERIZER.getMetadata()));
        BlockMachine.machineSawmill = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.SAWMILL.getMetadata()));
        BlockMachine.machineSmelter = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.SMELTER.getMetadata()));
        BlockMachine.machineInsolator = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.INSOLATOR.getMetadata()));
        BlockMachine.machineCompactor = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.COMPACTOR.getMetadata()));
        BlockMachine.machineCrucible = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.CRUCIBLE.getMetadata()));
        BlockMachine.machineRefinery = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.REFINERY.getMetadata()));
        BlockMachine.machineTransposer = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.TRANSPOSER.getMetadata()));
        BlockMachine.machineCharger = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.CHARGER.getMetadata()));
        BlockMachine.machineCentrifuge = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.CENTRIFUGE.getMetadata()));
        BlockMachine.machineCrafter = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.CRAFTER.getMetadata()));
        BlockMachine.machineBrewer = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.BREWER.getMetadata()));
        BlockMachine.machineEnchanter = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.ENCHANTER.getMetadata()));
        BlockMachine.machinePrecipitator = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.PRECIPITATOR.getMetadata()));
        BlockMachine.machineExtruder = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.EXTRUDER.getMetadata()));
        this.addRecipes();
        this.addUpgradeRecipes();
        this.addClassicRecipes();
        return true;
    }
    
    private void addRecipes() {
        final String copperPart = "gearCopper";
        final String constantanPart = "gearConstantan";
        if (BlockMachine.enable[Type.FURNACE.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machineFurnace, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', copperPart, 'P', ItemMaterial.powerCoilGold, 'X', "dustRedstone", 'Y', Blocks.field_150336_V });
        }
        if (BlockMachine.enable[Type.PULVERIZER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machinePulverizer, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', copperPart, 'P', ItemMaterial.powerCoilGold, 'X', Blocks.field_150331_J, 'Y', Items.field_151145_ak });
        }
        if (BlockMachine.enable[Type.SAWMILL.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machineSawmill, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', copperPart, 'P', ItemMaterial.powerCoilGold, 'X', ItemMaterial.partSawBlade, 'Y', "plankWood" });
        }
        if (BlockMachine.enable[Type.SMELTER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machineSmelter, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', copperPart, 'P', ItemMaterial.powerCoilGold, 'X', "gearInvar", 'Y', "sand" });
        }
        if (BlockMachine.enable[Type.INSOLATOR.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machineInsolator, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', copperPart, 'P', ItemMaterial.powerCoilGold, 'X', "gearLumium", 'Y', "dirt" });
        }
        if (BlockMachine.enable[Type.COMPACTOR.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machineCompactor, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', copperPart, 'P', ItemMaterial.powerCoilGold, 'X', Blocks.field_150331_J, 'Y', "ingotBronze" });
        }
        if (BlockMachine.enable[Type.CRUCIBLE.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machineCrucible, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', copperPart, 'P', ItemMaterial.powerCoilGold, 'X', "blockGlassHardened", 'Y', Blocks.field_150385_bj });
        }
        if (BlockMachine.enable[Type.REFINERY.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machineRefinery, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', constantanPart, 'P', ItemMaterial.powerCoilGold, 'X', "gearNickel", 'Y', "blockGlass" });
        }
        if (BlockMachine.enable[Type.TRANSPOSER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machineTransposer, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', copperPart, 'P', ItemMaterial.powerCoilGold, 'X', Items.field_151133_ar, 'Y', "blockGlass" });
        }
        if (BlockMachine.enable[Type.CHARGER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machineCharger, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', copperPart, 'P', ItemMaterial.powerCoilGold, 'X', "gearLead", 'Y', ItemMaterial.powerCoilSilver });
        }
        if (BlockMachine.enable[Type.CENTRIFUGE.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machineCentrifuge, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', copperPart, 'P', ItemMaterial.powerCoilGold, 'X', Items.field_151111_aL, 'Y', "ingotConstantan" });
        }
        if (BlockMachine.enable[Type.CRAFTER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machineCrafter, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', copperPart, 'P', ItemMaterial.powerCoilGold, 'X', "workbench", 'Y', "ingotTin" });
        }
        if (BlockMachine.enable[Type.BREWER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machineBrewer, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', constantanPart, 'P', ItemMaterial.powerCoilGold, 'X', Items.field_151067_bt, 'Y', "blockGlassHardened" });
        }
        if (BlockMachine.enable[Type.ENCHANTER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machineEnchanter, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', constantanPart, 'P', ItemMaterial.powerCoilGold, 'X', Blocks.field_150381_bn, 'Y', "blockLapis" });
        }
        if (BlockMachine.enable[Type.PRECIPITATOR.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machinePrecipitator, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', copperPart, 'P', ItemMaterial.powerCoilGold, 'X', Blocks.field_150331_J, 'Y', "ingotInvar" });
        }
        if (BlockMachine.enable[Type.EXTRUDER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockMachine.machineExtruder, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameMachine, 'I', copperPart, 'P', ItemMaterial.powerCoilGold, 'X', "blockGlass", 'Y', "ingotInvar" });
        }
    }
    
    private void addUpgradeRecipes() {
        if (!BlockMachine.enableUpgradeKitCrafting) {
            return;
        }
        for (int i = 0; i < Type.values().length; ++i) {
            if (BlockMachine.enable[i]) {
                final ItemStack[] block = new ItemStack[5];
                for (int j = 0; j < 5; ++j) {
                    block[j] = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, i), j);
                }
                for (int j = 0; j < 4; ++j) {
                    RecipeHelper.addShapelessUpgradeKitRecipe(block[j + 1], new Object[] { block[j], ItemUpgrade.upgradeIncremental[j] });
                }
                for (int j = 1; j < 4; ++j) {
                    for (int k = 0; k <= j; ++k) {
                        RecipeHelper.addShapelessUpgradeKitRecipe(block[j + 1], new Object[] { block[k], ItemUpgrade.upgradeFull[j] });
                    }
                }
            }
        }
    }
    
    private void addClassicRecipes() {
        if (!BlockMachine.enableClassicRecipes) {
            return;
        }
        for (int i = 0; i < Type.values().length; ++i) {
            if (BlockMachine.enable[i]) {
                final ItemStack[] machine = new ItemStack[5];
                for (int j = 0; j < 5; ++j) {
                    machine[j] = BlockMachine.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, i), j);
                }
                RecipeHelper.addShapedUpgradeRecipe(machine[1], new Object[] { " I ", "ICI", " I ", 'C', machine[0], 'I', "ingotInvar" });
                RecipeHelper.addShapedUpgradeRecipe(machine[2], new Object[] { "YIY", "ICI", "YIY", 'C', machine[1], 'I', "ingotElectrum", 'Y', "blockGlassHardened" });
                RecipeHelper.addShapedUpgradeRecipe(machine[3], new Object[] { " I ", "ICI", " I ", 'C', machine[2], 'I', "ingotSignalum" });
                RecipeHelper.addShapedUpgradeRecipe(machine[4], new Object[] { " I ", "ICI", " I ", 'C', machine[3], 'I', "ingotEnderium" });
            }
        }
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("type", (Class)Type.class);
        BlockMachine.enable = new boolean[Type.values().length];
        BlockMachine.enableClassicRecipes = false;
        BlockMachine.enableUpgradeKitCrafting = false;
    }
    
    public enum Type implements IStringSerializable
    {
        FURNACE(0, "furnace"), 
        PULVERIZER(1, "pulverizer"), 
        SAWMILL(2, "sawmill"), 
        SMELTER(3, "smelter"), 
        INSOLATOR(4, "insolator"), 
        COMPACTOR(5, "compactor"), 
        CRUCIBLE(6, "crucible"), 
        REFINERY(7, "refinery"), 
        TRANSPOSER(8, "transposer"), 
        CHARGER(9, "charger"), 
        CENTRIFUGE(10, "centrifuge"), 
        CRAFTER(11, "crafter"), 
        BREWER(12, "brewer"), 
        ENCHANTER(13, "enchanter"), 
        PRECIPITATOR(14, "precipitator"), 
        EXTRUDER(15, "extruder");
        
        private final int metadata;
        private final String name;
        
        private Type(final int metadata, final String name) {
            this.metadata = metadata;
            this.name = name;
        }
        
        public int getMetadata() {
            return this.metadata;
        }
        
        public String func_176610_l() {
            return this.name;
        }
    }
}
