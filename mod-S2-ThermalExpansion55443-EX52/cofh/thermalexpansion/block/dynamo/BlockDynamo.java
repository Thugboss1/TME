// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.dynamo;

import net.minecraft.util.IStringSerializable;
import codechicken.lib.vec.Rotation;
import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.Cuboid6;
import cofh.thermalfoundation.item.ItemUpgrade;
import cofh.core.util.helpers.RecipeHelper;
import cofh.thermalfoundation.item.ItemMaterial;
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
import cofh.thermalexpansion.render.BakeryDynamo;
import codechicken.lib.model.bakery.generation.IBakery;
import codechicken.lib.model.bakery.ModelBakery;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.state.BlockFaceShape;
import codechicken.lib.raytracer.RayTracer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import cofh.core.util.helpers.FluidHelper;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.BlockHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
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
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyEnum;
import codechicken.lib.model.bakery.IBakeryProvider;
import cofh.core.render.IModelRegister;
import cofh.thermalexpansion.block.BlockTEBase;

public class BlockDynamo extends BlockTEBase implements IModelRegister, IBakeryProvider
{
    public static final PropertyEnum<Type> VARIANT;
    static AxisAlignedBB[] boundingBox;
    public static boolean[] enable;
    public static ItemStack dynamoSteam;
    public static ItemStack dynamoMagmatic;
    public static ItemStack dynamoCompression;
    public static ItemStack dynamoReactant;
    public static ItemStack dynamoEnervation;
    public static ItemStack dynamoNumismatic;
    public static ItemBlockDynamo itemBlock;
    
    public BlockDynamo() {
        super(Material.field_151573_f);
        this.func_149663_c("thermalexpansion.dynamo");
        this.func_149711_c(15.0f);
        this.func_149752_b(25.0f);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockDynamo.VARIANT, (Comparable)Type.STEAM));
    }
    
    protected BlockStateContainer func_180661_e() {
        final BlockStateContainer.Builder builder = new BlockStateContainer.Builder((Block)this);
        builder.add(new IProperty[] { (IProperty)BlockDynamo.VARIANT });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)TEProps.TILE_DYNAMO });
        return builder.build();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (int i = 0; i < Type.values().length; ++i) {
            if (BlockDynamo.enable[i]) {
                if (TEProps.creativeTabShowAllBlockLevels) {
                    for (int j = 0; j <= 4; ++j) {
                        items.add((Object)BlockDynamo.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, i), j));
                    }
                }
                else {
                    items.add((Object)BlockDynamo.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, i), TEProps.creativeTabLevel));
                }
                if (TEProps.creativeTabShowCreative) {
                    items.add((Object)BlockDynamo.itemBlock.setCreativeTag(new ItemStack((Block)this, 1, i)));
                }
            }
        }
    }
    
    public String getUnlocalizedName(final ItemStack stack) {
        return "tile.thermalexpansion.dynamo." + Type.values()[ItemHelper.getItemDamage(stack)].func_176610_l() + ".name";
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockDynamo.VARIANT, (Comparable)Type.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockDynamo.VARIANT)).getMetadata();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((Type)state.func_177229_b((IProperty)BlockDynamo.VARIANT)).getMetadata();
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        final int meta = state.func_177230_c().func_176201_c(state);
        if (meta >= Type.values().length) {
            return null;
        }
        switch (Type.values()[meta]) {
            case STEAM: {
                return (TileEntity)new TileDynamoSteam();
            }
            case MAGMATIC: {
                return (TileEntity)new TileDynamoMagmatic();
            }
            case COMPRESSION: {
                return (TileEntity)new TileDynamoCompression();
            }
            case REACTANT: {
                return (TileEntity)new TileDynamoReactant();
            }
            case ENERVATION: {
                return (TileEntity)new TileDynamoEnervation();
            }
            case NUMISMATIC: {
                return (TileEntity)new TileDynamoNumismatic();
            }
            default: {
                return null;
            }
        }
    }
    
    public void func_185477_a(final IBlockState state, final World world, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean b) {
        final int facing = ((TileDynamoBase)world.func_175625_s(pos)).facing;
        final AxisAlignedBB base = BlockDynamo.boundingBox[facing].func_186670_a(pos);
        final AxisAlignedBB coil = BlockDynamo.boundingBox[facing + 6].func_186670_a(pos);
        if (coil.func_72326_a(entityBox)) {
            collidingBoxes.add(coil);
        }
        if (base.func_72326_a(entityBox)) {
            collidingBoxes.add(base);
        }
    }
    
    @Override
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase living, final ItemStack stack) {
        if (stack.func_77978_p() != null) {
            final TileDynamoBase tile = (TileDynamoBase)world.func_175625_s(pos);
            tile.setLevel(stack.func_77978_p().func_74771_c("Level"));
            tile.readAugmentsFromNBT(stack.func_77978_p());
            tile.updateAugmentStatus();
            tile.setEnergyStored(stack.func_77978_p().func_74762_e("Energy"));
        }
        super.func_180633_a(world, pos, state, living, stack);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer != BlockRenderLayer.CUTOUT_MIPPED;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileDynamoBase)) {
            return false;
        }
        final TileDynamoBase theTile = (TileDynamoBase)tile;
        return theTile.facing == BlockHelper.SIDE_OPPOSITE[side.ordinal()];
    }
    
    @Override
    public boolean onBlockActivatedDelegate(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileDynamoBase tile = (TileDynamoBase)world.func_175625_s(pos);
        if (tile == null || !tile.canPlayerAccess(player)) {
            return false;
        }
        if (tile.hasCapability((Capability<?>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, null)) {
            final ItemStack heldItem = player.func_184586_b(hand);
            final IFluidHandler handler = tile.getCapability((net.minecraftforge.common.capabilities.Capability<IFluidHandler>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, null);
            if (FluidHelper.isFluidHandler(heldItem)) {
                FluidHelper.interactWithHandler(heldItem, handler, player, hand);
                return true;
            }
        }
        return false;
    }
    
    @Nullable
    public RayTraceResult func_180636_a(final IBlockState blockState, final World worldIn, final BlockPos pos, final Vec3d start, final Vec3d end) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile != null) {
            final int facing = ((TileDynamoBase)tile).facing;
            return (RayTraceResult)RayTracer.rayTraceCuboidsClosest(start, end, pos, new AxisAlignedBB[] { BlockDynamo.boundingBox[facing], BlockDynamo.boundingBox[facing + 6] });
        }
        return super.func_180636_a(blockState, worldIn, pos, start, end);
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ModelBakery.handleExtendedState((IExtendedBlockState)super.getExtendedState(state, world, pos), world, pos);
    }
    
    public IBakery getBakery() {
        return (IBakery)BakeryDynamo.INSTANCE;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final StateMap.Builder stateMap = new StateMap.Builder();
        stateMap.func_178442_a(new IProperty[] { (IProperty)BlockDynamo.VARIANT });
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)stateMap.func_178441_a());
        final ModelResourceLocation location = new ModelResourceLocation(this.getRegistryName(), "normal");
        for (final Type type : Type.values()) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), type.getMetadata(), location);
        }
        ModelRegistryHelper.register(location, (IBakedModel)new CCBakeryModel());
        ModelBakery.registerBlockKeyGenerator((Block)this, state -> {
            final TileDynamoBase dynamo = (TileDynamoBase)state.getValue((IUnlistedProperty)TEProps.TILE_DYNAMO);
            final StringBuilder builder = new StringBuilder(state.func_177230_c().getRegistryName() + "|" + state.func_177230_c().func_176201_c((IBlockState)state));
            builder.append(",creative=").append(dynamo.isCreative);
            builder.append(",level=").append(dynamo.getLevel());
            builder.append(",facing=").append(dynamo.getFacing());
            builder.append(",active=").append(dynamo.isActive);
            builder.append(",coil=").append(dynamo.getCoil());
            builder.append(",coil_anim=").append(dynamo.getCoilUnderlayTexture().func_94215_i());
            builder.append(",base_anim=").append(dynamo.getBaseUnderlayTexture().func_94215_i());
            return builder.toString();
        });
        ModelBakery.registerItemKeyGenerator((Item)BlockDynamo.itemBlock, stack -> ModelBakery.defaultItemKeyGenerator.generateKey(stack) + ",creative=" + BlockDynamo.itemBlock.isCreative(stack) + ",level=" + BlockDynamo.itemBlock.getLevel(stack));
    }
    
    public boolean preInit() {
        this.setRegistryName("dynamo");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        (BlockDynamo.itemBlock = new ItemBlockDynamo((BlockCore)this)).setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)BlockDynamo.itemBlock);
        TileDynamoBase.config();
        TileDynamoSteam.initialize();
        TileDynamoMagmatic.initialize();
        TileDynamoCompression.initialize();
        TileDynamoReactant.initialize();
        TileDynamoEnervation.initialize();
        TileDynamoNumismatic.initialize();
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        BlockDynamo.enable[0] = TileDynamoSteam.enable;
        BlockDynamo.enable[1] = TileDynamoMagmatic.enable;
        BlockDynamo.enable[2] = TileDynamoCompression.enable;
        BlockDynamo.enable[3] = TileDynamoReactant.enable;
        BlockDynamo.enable[4] = TileDynamoEnervation.enable;
        BlockDynamo.enable[5] = TileDynamoNumismatic.enable;
        return true;
    }
    
    public boolean initialize() {
        BlockDynamo.dynamoSteam = BlockDynamo.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.STEAM.getMetadata()));
        BlockDynamo.dynamoMagmatic = BlockDynamo.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.MAGMATIC.getMetadata()));
        BlockDynamo.dynamoCompression = BlockDynamo.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.COMPRESSION.getMetadata()));
        BlockDynamo.dynamoReactant = BlockDynamo.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.REACTANT.getMetadata()));
        BlockDynamo.dynamoEnervation = BlockDynamo.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.ENERVATION.getMetadata()));
        BlockDynamo.dynamoNumismatic = BlockDynamo.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, Type.NUMISMATIC.getMetadata()));
        this.addRecipes();
        this.addUpgradeRecipes();
        this.addClassicRecipes();
        return true;
    }
    
    private void addRecipes() {
        if (BlockDynamo.enable[Type.STEAM.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDynamo.dynamoSteam, new Object[] { " C ", "IGI", "YXY", 'C', ItemMaterial.powerCoilSilver, 'G', "gearCopper", 'I', "ingotIron", 'X', "dustRedstone", 'Y', "ingotCopper" });
        }
        if (BlockDynamo.enable[Type.MAGMATIC.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDynamo.dynamoMagmatic, new Object[] { " C ", "IGI", "YXY", 'C', ItemMaterial.powerCoilSilver, 'G', "gearInvar", 'I', "ingotIron", 'X', "dustRedstone", 'Y', "ingotInvar" });
        }
        if (BlockDynamo.enable[Type.COMPRESSION.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDynamo.dynamoCompression, new Object[] { " C ", "IGI", "YXY", 'C', ItemMaterial.powerCoilSilver, 'G', "gearTin", 'I', "ingotIron", 'X', "dustRedstone", 'Y', "ingotTin" });
        }
        if (BlockDynamo.enable[Type.REACTANT.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDynamo.dynamoReactant, new Object[] { " C ", "IGI", "YXY", 'C', ItemMaterial.powerCoilSilver, 'G', "gearLead", 'I', "ingotIron", 'X', "dustRedstone", 'Y', "ingotLead" });
        }
        if (BlockDynamo.enable[Type.ENERVATION.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDynamo.dynamoEnervation, new Object[] { " C ", "IGI", "YXY", 'C', ItemMaterial.powerCoilSilver, 'G', "gearElectrum", 'I', "ingotIron", 'X', "dustRedstone", 'Y', "ingotElectrum" });
        }
        if (BlockDynamo.enable[Type.NUMISMATIC.getMetadata()]) {
            RecipeHelper.addShapedRecipe(BlockDynamo.dynamoNumismatic, new Object[] { " C ", "IGI", "YXY", 'C', ItemMaterial.powerCoilSilver, 'G', "gearConstantan", 'I', "ingotIron", 'X', "dustRedstone", 'Y', "ingotConstantan" });
        }
    }
    
    private void addUpgradeRecipes() {
        if (!TileDynamoBase.enableUpgradeKitCrafting) {
            return;
        }
        for (int i = 0; i < Type.values().length; ++i) {
            if (BlockDynamo.enable[i]) {
                final ItemStack[] block = new ItemStack[5];
                for (int j = 0; j < 5; ++j) {
                    block[j] = BlockDynamo.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, i), j);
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
        if (!TileDynamoBase.enableClassicRecipes) {
            return;
        }
        for (int i = 0; i < Type.values().length; ++i) {
            if (BlockDynamo.enable[i]) {
                final ItemStack[] dynamo = new ItemStack[5];
                for (int j = 0; j < 5; ++j) {
                    dynamo[j] = BlockDynamo.itemBlock.setDefaultTag(new ItemStack((Block)this, 1, i), j);
                }
                RecipeHelper.addShapedUpgradeRecipe(dynamo[1], new Object[] { " I ", "ICI", " I ", 'C', dynamo[0], 'I', "ingotInvar" });
                RecipeHelper.addShapedUpgradeRecipe(dynamo[2], new Object[] { "YIY", "ICI", "YIY", 'C', dynamo[1], 'I', "ingotElectrum", 'Y', "blockGlassHardened" });
                RecipeHelper.addShapedUpgradeRecipe(dynamo[3], new Object[] { " I ", "ICI", " I ", 'C', dynamo[2], 'I', "ingotSignalum" });
                RecipeHelper.addShapedUpgradeRecipe(dynamo[4], new Object[] { " I ", "ICI", " I ", 'C', dynamo[3], 'I', "ingotEnderium" });
            }
        }
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("type", (Class)Type.class);
        BlockDynamo.boundingBox = new AxisAlignedBB[12];
        Cuboid6 bb = new Cuboid6(0.0, 0.0, 0.0, 1.0, 0.625, 1.0);
        final Vector3 p = new Vector3(0.5, 0.5, 0.5);
        BlockDynamo.boundingBox[1] = bb.aabb();
        BlockDynamo.boundingBox[0] = bb.apply(Rotation.sideRotations[1].at(p)).aabb();
        for (int i = 2; i < 6; ++i) {
            BlockDynamo.boundingBox[i] = bb.copy().apply(Rotation.sideRotations[i].at(p)).aabb();
        }
        bb = new Cuboid6(0.25, 0.5, 0.25, 0.75, 1.0, 0.75);
        BlockDynamo.boundingBox[7] = bb.aabb();
        BlockDynamo.boundingBox[6] = bb.apply(Rotation.sideRotations[1].at(p)).aabb();
        for (int i = 2; i < 6; ++i) {
            BlockDynamo.boundingBox[i + 6] = bb.copy().apply(Rotation.sideRotations[i].at(p)).aabb();
        }
        BlockDynamo.enable = new boolean[Type.values().length];
    }
    
    public enum Type implements IStringSerializable
    {
        STEAM(0, "steam"), 
        MAGMATIC(1, "magmatic"), 
        COMPRESSION(2, "compression"), 
        REACTANT(3, "reactant"), 
        ENERVATION(4, "enervation"), 
        NUMISMATIC(5, "numismatic");
        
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
