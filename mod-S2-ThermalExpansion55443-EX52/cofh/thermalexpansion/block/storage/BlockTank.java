// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.storage;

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
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import cofh.core.util.StateMapper;
import cofh.thermalexpansion.render.BakeryTank;
import codechicken.lib.model.bakery.generation.IBakery;
import codechicken.lib.model.bakery.ModelBakery;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.math.AxisAlignedBB;
import cofh.core.util.helpers.FluidHelper;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fluids.FluidStack;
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

public class BlockTank extends BlockTEBase implements IModelRegister, IBakeryProvider
{
    public static boolean enable;
    public static boolean enableCreative;
    public static boolean enableSecurity;
    public static boolean enableClassicRecipes;
    public static boolean enableUpgradeKitCrafting;
    public static ItemStack[] tank;
    public static ItemStack tankCreative;
    public static ItemBlockTank itemBlock;
    
    public BlockTank() {
        super(Material.field_151592_s);
        this.func_149663_c("tank");
        this.func_149711_c(15.0f);
        this.func_149752_b(25.0f);
        this.func_180632_j(this.func_176194_O().func_177621_b());
        this.standardGui = false;
        this.configGui = true;
    }
    
    protected BlockStateContainer func_180661_e() {
        final BlockStateContainer.Builder builder = new BlockStateContainer.Builder((Block)this);
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE });
        builder.add(new IUnlistedProperty[] { (IUnlistedProperty)TEProps.TILE_TANK });
        return builder.build();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (BlockTank.enable) {
            if (TEProps.creativeTabShowAllBlockLevels) {
                for (int j = 0; j <= 4; ++j) {
                    items.add((Object)BlockTank.itemBlock.setDefaultTag(new ItemStack((Block)this), j));
                }
            }
            else {
                items.add((Object)BlockTank.itemBlock.setDefaultTag(new ItemStack((Block)this), TEProps.creativeTabLevel));
            }
            if (TEProps.creativeTabShowCreative) {
                items.add((Object)BlockTank.itemBlock.setCreativeTag(new ItemStack((Block)this)));
            }
        }
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)new TileTank();
    }
    
    @Override
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase living, final ItemStack stack) {
        if (stack.func_77978_p() != null) {
            final TileTank tile = (TileTank)world.func_175625_s(pos);
            tile.isCreative = stack.func_77978_p().func_74767_n("Creative");
            tile.enchantHolding = (short)MathHelper.clamp(EnchantmentHelper.func_77506_a(CoreEnchantments.holding, stack), 0, 32767);
            tile.setLevel(stack.func_77978_p().func_74771_c("Level"));
            if (stack.func_77978_p().func_74764_b("Fluid")) {
                final FluidStack fluid = FluidStack.loadFluidStackFromNBT(stack.func_77978_p().func_74775_l("Fluid"));
                tile.getTank().setFluid(fluid);
                tile.setLocked(stack.func_77978_p().func_74767_n("Lock"));
            }
        }
        super.func_180633_a(world, pos, state, living, stack);
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return side == EnumFacing.UP || side == EnumFacing.DOWN;
    }
    
    @Override
    public boolean onBlockActivatedDelegate(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileTank tile = (TileTank)world.func_175625_s(pos);
        if (tile == null || !tile.canPlayerAccess(player)) {
            return false;
        }
        if (ItemHelper.isPlayerHoldingNothing(player) && player.func_70093_af()) {
            tile.setLocked(!tile.isLocked());
            if (tile.isLocked()) {
                world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187909_gi, SoundCategory.BLOCKS, 0.2f, 0.8f);
            }
            else {
                world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187909_gi, SoundCategory.BLOCKS, 0.3f, 0.5f);
            }
            return true;
        }
        final ItemStack heldItem = player.func_184586_b(hand);
        final IFluidHandler handler = tile.getCapability((net.minecraftforge.common.capabilities.Capability<IFluidHandler>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, null);
        if (FluidHelper.isFluidHandler(heldItem)) {
            FluidHelper.interactWithHandler(heldItem, handler, player, hand);
            return true;
        }
        return false;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 1.0, 0.875);
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public NBTTagCompound getItemStackTag(final IBlockAccess world, final BlockPos pos) {
        final NBTTagCompound retTag = super.getItemStackTag(world, pos);
        final TileTank tile = (TileTank)world.func_175625_s(pos);
        if (tile != null) {
            if (tile.enchantHolding > 0) {
                CoreEnchantments.addEnchantment(retTag, CoreEnchantments.holding, (int)tile.enchantHolding);
            }
            final FluidStack fluid = tile.getTankFluid();
            if (fluid != null) {
                retTag.func_74782_a("Fluid", (NBTBase)fluid.writeToNBT(new NBTTagCompound()));
                retTag.func_74757_a("Lock", tile.isLocked());
            }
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
        return (IBakery)BakeryTank.INSTANCE;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final StateMapper mapper = new StateMapper("thermalexpansion", "tank", "tank");
        ModelLoader.setCustomModelResourceLocation((Item)BlockTank.itemBlock, 0, mapper.location);
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)mapper);
        ModelLoader.setCustomMeshDefinition((Item)BlockTank.itemBlock, (ItemMeshDefinition)mapper);
        ModelRegistryHelper.register(mapper.location, (IBakedModel)new CCBakeryModel());
        ModelBakery.registerBlockKeyGenerator((Block)this, state -> {
            final TileTank tank = (TileTank)state.getValue((IUnlistedProperty)TEProps.TILE_TANK);
            final StringBuilder builder = new StringBuilder(ModelBakery.defaultBlockKeyGenerator.generateKey(state));
            builder.append(",creative=").append(tank.isCreative);
            builder.append(",level=").append(tank.getLevel());
            builder.append(",holding=").append(tank.enchantHolding);
            builder.append(",output=").append(tank.getTransferOut());
            builder.append(",lock=").append(tank.isLocked());
            final FluidStack stack = tank.getTankFluid();
            if (stack != null) {
                builder.append(",fluid=").append(stack.hashCode());
                builder.append(",amount=").append(stack.amount);
            }
            return builder.toString();
        });
        ModelBakery.registerItemKeyGenerator((Item)BlockTank.itemBlock, stack -> {
            String fluidAppend = "";
            if (stack.func_77978_p() != null) {
                final FluidStack fluid = FluidStack.loadFluidStackFromNBT(stack.func_77978_p().func_74775_l("Fluid"));
                if (fluid != null && fluid.amount > 0) {
                    fluidAppend = ",fluid=" + fluid.getFluid().getName() + ",amount=" + fluid.amount;
                }
            }
            return ModelBakery.defaultItemKeyGenerator.generateKey(stack) + ",creative=" + BlockTank.itemBlock.isCreative(stack) + ",level=" + BlockTank.itemBlock.getLevel(stack) + fluidAppend;
        });
    }
    
    public boolean preInit() {
        this.setRegistryName("tank");
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)this);
        (BlockTank.itemBlock = new ItemBlockTank((BlockCore)this)).setRegistryName(this.getRegistryName());
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)BlockTank.itemBlock);
        TileTank.initialize();
        ThermalExpansion.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        BlockTank.tank = new ItemStack[5];
        for (int i = 0; i < 5; ++i) {
            BlockTank.tank[i] = BlockTank.itemBlock.setDefaultTag(new ItemStack((Block)this), i);
        }
        BlockTank.tankCreative = BlockTank.itemBlock.setCreativeTag(new ItemStack((Block)this));
        this.addRecipes();
        this.addUpgradeRecipes();
        this.addClassicRecipes();
        return true;
    }
    
    private void addRecipes() {
        if (BlockTank.enable) {
            RecipeHelper.addShapedRecipe(BlockTank.tank[0], new Object[] { " I ", "ICI", " P ", 'C', "ingotCopper", 'I', "blockGlass", 'P', ItemMaterial.redstoneServo });
        }
    }
    
    private void addUpgradeRecipes() {
        if (!BlockTank.enableUpgradeKitCrafting || !BlockTank.enable) {
            return;
        }
        if (!BlockTank.enableClassicRecipes) {
            for (int j = 0; j < 4; ++j) {
                RecipeHelper.addShapelessUpgradeKitRecipe(BlockTank.tank[j + 1], new Object[] { BlockTank.tank[j], ItemUpgrade.upgradeIncremental[j] });
            }
            for (int j = 1; j < 4; ++j) {
                for (int k = 0; k <= j; ++k) {
                    RecipeHelper.addShapelessUpgradeKitRecipe(BlockTank.tank[j + 1], new Object[] { BlockTank.tank[k], ItemUpgrade.upgradeFull[j] });
                }
            }
        }
        for (int j = 0; j < 5; ++j) {
            RecipeHelper.addShapelessUpgradeKitRecipe(BlockTank.tankCreative, new Object[] { BlockTank.tank[j], ItemUpgrade.upgradeCreative });
        }
    }
    
    private void addClassicRecipes() {
        if (!BlockTank.enableClassicRecipes || !BlockTank.enable) {
            return;
        }
        RecipeHelper.addShapedRecipe(BlockTank.tank[1], new Object[] { "YIY", "ICI", "YPY", 'C', "ingotCopper", 'I', "blockGlass", 'P', ItemMaterial.redstoneServo, 'Y', "ingotInvar" });
        RecipeHelper.addShapedUpgradeRecipe(BlockTank.tank[1], new Object[] { " I ", "ICI", " I ", 'C', BlockTank.tank[0], 'I', "ingotInvar" });
        RecipeHelper.addShapedUpgradeRecipe(BlockTank.tank[2], new Object[] { "YIY", "ICI", "YIY", 'C', BlockTank.tank[1], 'I', "ingotElectrum", 'Y', "blockGlassHardened" });
        RecipeHelper.addShapedUpgradeRecipe(BlockTank.tank[3], new Object[] { " I ", "ICI", " I ", 'C', BlockTank.tank[2], 'I', "ingotSignalum" });
        RecipeHelper.addShapedUpgradeRecipe(BlockTank.tank[4], new Object[] { " I ", "ICI", " I ", 'C', BlockTank.tank[3], 'I', "ingotEnderium" });
    }
    
    static {
        BlockTank.enable = true;
        BlockTank.enableCreative = true;
        BlockTank.enableSecurity = true;
        BlockTank.enableClassicRecipes = false;
        BlockTank.enableUpgradeKitCrafting = false;
    }
}
