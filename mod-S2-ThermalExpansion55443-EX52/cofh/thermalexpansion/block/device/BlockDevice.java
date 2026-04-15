// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.device;

import net.minecraft.util.IStringSerializable;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalfoundation.item.tome.ItemTomeExperience;
import cofh.thermalfoundation.item.tome.ItemTomeLexicon;
import net.minecraft.init.Blocks;
import cofh.core.util.crafting.FluidIngredientFactory;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.init.Items;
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
import cofh.thermalexpansion.render.BakeryDevice;
import codechicken.lib.model.bakery.generation.IBakery;
import codechicken.lib.model.bakery.ModelBakery;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import cofh.core.util.helpers.FluidHelper;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import cofh.core.util.helpers.ServerHelper;
import cofh.core.util.helpers.ItemHelper;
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

public class BlockDevice extends BlockTEBase implements IModelRegister, IBakeryProvider, IWorldBlockTextureProvider
{
    public static final PropertyEnum<Type> VARIANT;
    public static boolean[] enable;
    public static ItemStack deviceWaterGen;
    public static ItemStack deviceNullifier;
    public static ItemStack deviceHeatSink;
    public static ItemStack deviceTapper;
    public static ItemStack deviceFisher;
    public static ItemStack deviceItemBuffer;
    public static ItemStack deviceFluidBuffer;
    public static ItemStack deviceLexicon;
    public static ItemStack deviceExpCollector;
    public static ItemStack deviceDiffuser;
    public static ItemStack deviceFactorizer;
    public static ItemStack deviceMobCatcher;
    public static ItemStack deviceItemCollector;
    public static ItemStack deviceChunkLoader;
    public static ItemBlockDevice itemBlock;
    
    public BlockDevice() {
        super(Material.field_151573_f);
        this.func_149663_c("device");
        this.func_149711_c(15.0f);
        this.func_149752_b(25.0f);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockDevice.VARIANT, (Comparable)Type.WATER_GEN));
        this.configGui = true;
    }
    
    protected BlockStateContainer func_180661_e() {
        final BlockStateContainer.Builder builder = new BlockStateContainer.Builder((Block)this);
        builder.add(new IProperty[] { (IProperty)BlockDevice.VARIANT });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)TEProps.TILE_DEVICE });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)TEProps.BAKERY_WORLD });
        return builder.build();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (int i = 0; i < Type.values().length; ++i) {
            if (BlockDevice.enable[i]) {
                items.add((Object)BlockDevice.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, i)));
            }
        }
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockDevice.VARIANT, (Comparable)Type.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockDevice.VARIANT)).getMetadata();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockDevice.VARIANT)).getMetadata();
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        final int meta = state.func_177230_c().func_176201_c(state);
        if (meta >= Type.values().length) {
            return null;
        }
        switch (Type.values()[meta]) {
            case WATER_GEN: {
                return (TileEntity)new TileWaterGen();
            }
            case NULLIFIER: {
                return (TileEntity)new TileNullifier();
            }
            case HEAT_SINK: {
                return (TileEntity)new TileHeatSink();
            }
            case TAPPER: {
                return (TileEntity)new TileTapper();
            }
            case FISHER: {
                return (TileEntity)new TileFisher();
            }
            case ITEM_BUFFER: {
                return (TileEntity)new TileItemBuffer();
            }
            case FLUID_BUFFER: {
                return (TileEntity)new TileFluidBuffer();
            }
            case LEXICON: {
                return (TileEntity)new TileLexicon();
            }
            case XP_COLLECTOR: {
                return (TileEntity)new TileXpCollector();
            }
            case DIFFUSER: {
                return (TileEntity)new TileDiffuser();
            }
            case FACTORIZER: {
                return (TileEntity)new TileFactorizer();
            }
            case MOB_CATCHER: {
                return (TileEntity)new TileMobCatcher();
            }
            case ITEM_COLLECTOR: {
                return (TileEntity)new TileItemCollector();
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase living, final ItemStack stack) {
        if (stack.func_77978_p() != null) {
            final TileDeviceBase tile = (TileDeviceBase)world.func_175625_s(pos);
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
        final TileDeviceBase tile = (TileDeviceBase)world.func_175625_s(pos);
        if (tile == null || !tile.canPlayerAccess(player)) {
            return false;
        }
        if (ItemHelper.isPlayerHoldingNothing(player) && player.func_70093_af() && tile.hasConfigGui() && ServerHelper.isServerWorld(world)) {
            return tile.openConfigGui(player);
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
        return (IBakery)BakeryDevice.INSTANCE;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTexture(final EnumFacing side, final ItemStack stack) {
        if (side == EnumFacing.DOWN) {
            return TETextures.DEVICE_BOTTOM;
        }
        if (side == EnumFacing.UP) {
            return TETextures.DEVICE_TOP;
        }
        return (side != EnumFacing.NORTH) ? TETextures.DEVICE_SIDE : TETextures.DEVICE_FACE[stack.func_77960_j() % Type.values().length];
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTexture(final EnumFacing side, final IBlockState state, final BlockRenderLayer layer, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileDeviceBase) {
            final TileDeviceBase tile = (TileDeviceBase)tileEntity;
            return tile.getTexture(side.ordinal(), (layer != BlockRenderLayer.SOLID) ? 1 : 0);
        }
        return TextureUtils.getMissingSprite();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final StateMap.Builder stateMap = new StateMap.Builder();
        stateMap.func_178442_a(new IProperty[] { (IProperty)BlockDevice.VARIANT });
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)stateMap.func_178441_a());
        final ModelResourceLocation location = new ModelResourceLocation(this.getRegistryName(), "normal");
        for (final Type type : Type.values()) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), type.getMetadata(), location);
        }
        ModelRegistryHelper.register(location, (IBakedModel)new CCBakeryModel());
        ModelBakery.registerBlockKeyGenerator((Block)this, state -> {
            final TileDeviceBase tile = (TileDeviceBase)state.getValue((IUnlistedProperty)TEProps.TILE_DEVICE);
            final StringBuilder builder = new StringBuilder(state.func_177230_c().getRegistryName().toString() + "|" + state.func_177230_c().func_176201_c((IBlockState)state));
            builder.append("facing=").append(tile.getFacing());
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
    }
    
    public boolean preInit() {
        this.setRegistryName("device");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        (BlockDevice.itemBlock = new ItemBlockDevice((BlockCore)this)).setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)BlockDevice.itemBlock);
        TileDeviceBase.config();
        TileWaterGen.initialize();
        TileNullifier.initialize();
        TileHeatSink.initialize();
        TileTapper.initialize();
        TileFisher.initialize();
        TileItemBuffer.initialize();
        TileFluidBuffer.initialize();
        TileLexicon.initialize();
        TileXpCollector.initialize();
        TileDiffuser.initialize();
        TileFactorizer.initialize();
        TileMobCatcher.initialize();
        TileItemCollector.initialize();
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        BlockDevice.deviceWaterGen = BlockDevice.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.WATER_GEN.getMetadata()));
        BlockDevice.deviceNullifier = BlockDevice.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.NULLIFIER.getMetadata()));
        BlockDevice.deviceHeatSink = BlockDevice.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.HEAT_SINK.getMetadata()));
        BlockDevice.deviceTapper = BlockDevice.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.TAPPER.getMetadata()));
        BlockDevice.deviceFisher = BlockDevice.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.FISHER.getMetadata()));
        BlockDevice.deviceItemBuffer = BlockDevice.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.ITEM_BUFFER.getMetadata()));
        BlockDevice.deviceFluidBuffer = BlockDevice.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.FLUID_BUFFER.getMetadata()));
        BlockDevice.deviceLexicon = BlockDevice.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.LEXICON.getMetadata()));
        BlockDevice.deviceExpCollector = BlockDevice.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.XP_COLLECTOR.getMetadata()));
        BlockDevice.deviceDiffuser = BlockDevice.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.DIFFUSER.getMetadata()));
        BlockDevice.deviceFactorizer = BlockDevice.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.FACTORIZER.getMetadata()));
        BlockDevice.deviceMobCatcher = BlockDevice.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.MOB_CATCHER.getMetadata()));
        BlockDevice.deviceItemCollector = BlockDevice.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.ITEM_COLLECTOR.getMetadata()));
        this.addRecipes();
        return true;
    }
    
    private void addRecipes() {
        final String ironPart = "gearIron";
        if (BlockDevice.enable[Type.WATER_GEN.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDevice.deviceWaterGen, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameDevice, 'I', ironPart, 'P', ItemMaterial.redstoneServo, 'X', Items.field_151133_ar, 'Y', "blockGlass" });
        }
        if (BlockDevice.enable[Type.NULLIFIER.getMetadata()]) {
            RecipeHelper.addShapedFluidRecipe(BlockDevice.deviceNullifier, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameDevice, 'I', ironPart, 'P', ItemMaterial.redstoneServo, 'X', new FluidIngredientFactory.FluidIngredient("lava"), 'Y', Blocks.field_150336_V });
        }
        if (BlockDevice.enable[Type.HEAT_SINK.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDevice.deviceHeatSink, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameDevice, 'I', ironPart, 'P', ItemMaterial.redstoneServo, 'X', "ingotCopper", 'Y', "ingotInvar" });
        }
        if (BlockDevice.enable[Type.TAPPER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDevice.deviceTapper, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameDevice, 'I', ironPart, 'P', ItemMaterial.redstoneServo, 'X', "ingotCopper", 'Y', "plankWood" });
        }
        if (BlockDevice.enable[Type.FISHER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDevice.deviceFisher, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameDevice, 'I', ironPart, 'P', ItemMaterial.redstoneServo, 'X', Items.field_151112_aM, 'Y', Blocks.field_150411_aY });
        }
        if (BlockDevice.enable[Type.ITEM_BUFFER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDevice.deviceItemBuffer, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameDevice, 'I', ironPart, 'P', ItemMaterial.redstoneServo, 'X', "chestWood", 'Y', "ingotTin" });
        }
        if (BlockDevice.enable[Type.FLUID_BUFFER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDevice.deviceFluidBuffer, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameDevice, 'I', ironPart, 'P', ItemMaterial.redstoneServo, 'X', "blockGlass", 'Y', "ingotCopper" });
        }
        if (BlockDevice.enable[Type.LEXICON.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDevice.deviceLexicon, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameDevice, 'I', ironPart, 'P', ItemMaterial.redstoneServo, 'X', ItemTomeLexicon.tomeLexicon, 'Y', "ingotLead" });
        }
        if (BlockDevice.enable[Type.XP_COLLECTOR.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDevice.deviceExpCollector, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameDevice, 'I', ironPart, 'P', ItemMaterial.redstoneServo, 'X', ItemTomeExperience.tomeExperience, 'Y', "ingotGold" });
        }
        if (BlockDevice.enable[Type.DIFFUSER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDevice.deviceDiffuser, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameDevice, 'I', ironPart, 'P', ItemMaterial.redstoneServo, 'X', "blockGlassHardened", 'Y', "ingotSilver" });
        }
        if (BlockDevice.enable[Type.FACTORIZER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDevice.deviceFactorizer, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameDevice, 'I', ironPart, 'P', ItemMaterial.redstoneServo, 'X', "workbench", 'Y', "ingotLead" });
        }
        if (BlockDevice.enable[Type.MOB_CATCHER.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDevice.deviceMobCatcher, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameDevice, 'I', ironPart, 'P', ItemMaterial.redstoneServo, 'X', Blocks.field_150367_z, 'Y', "ingotConstantan" });
        }
        if (BlockDevice.enable[Type.ITEM_COLLECTOR.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDevice.deviceItemCollector, new Object[] { " X ", "YCY", "IPI", 'C', ItemFrame.frameDevice, 'I', ironPart, 'P', ItemMaterial.redstoneServo, 'X', Blocks.field_150438_bZ, 'Y', "ingotTin" });
        }
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("type", (Class)Type.class);
        BlockDevice.enable = new boolean[Type.values().length];
    }
    
    public enum Type implements IStringSerializable
    {
        WATER_GEN(0, "water_gen"), 
        NULLIFIER(1, "nullifier"), 
        HEAT_SINK(2, "heat_sink"), 
        TAPPER(3, "tapper"), 
        FISHER(4, "fisher"), 
        ITEM_BUFFER(5, "item_buffer"), 
        FLUID_BUFFER(6, "fluid_buffer"), 
        LEXICON(7, "lexicon"), 
        XP_COLLECTOR(8, "xp_collector"), 
        DIFFUSER(9, "diffuser"), 
        FACTORIZER(10, "factorizer"), 
        MOB_CATCHER(11, "mob_catcher"), 
        ITEM_COLLECTOR(12, "item_collector"), 
        CHUNK_LOADER(13, "chunk_loader");
        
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
