// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.block;

import mekanism.common.base.IComparatorSupport;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.EntityLiving;
import mekanism.common.base.ISustainedTank;
import mekanism.common.base.ISustainedData;
import mekanism.common.base.ISustainedInventory;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.api.energy.IEnergizedItem;
import mekanism.common.tile.prefab.TileEntityElectricBlock;
import mekanism.common.security.ISecurityItem;
import mekanism.common.security.ISecurityTile;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.tile.TileEntityMultiblock;
import mekanism.generators.common.GeneratorsBlocks;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumBlockRenderType;
import mekanism.api.IMekWrench;
import mekanism.generators.common.MekanismGenerators;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import mekanism.common.integration.wrenches.Wrenches;
import net.minecraft.util.EnumHand;
import mekanism.generators.common.GeneratorsItems;
import mekanism.generators.common.tile.turbine.TileEntityTurbineRotor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumParticleTypes;
import java.util.Random;
import net.minecraft.util.NonNullList;
import mekanism.common.util.SecurityUtils;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.generators.common.tile.TileEntitySolarGenerator;
import mekanism.common.config.MekanismConfig;
import mekanism.common.base.IBoundingBlock;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import mekanism.common.multiblock.IMultiblock;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.base.IActiveState;
import mekanism.common.block.states.BlockStateFacing;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockStateContainer;
import mekanism.generators.common.block.states.BlockStateGenerator;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import mekanism.common.block.BlockMekanismContainer;

public abstract class BlockGenerator extends BlockMekanismContainer
{
    private static final AxisAlignedBB SOLAR_BOUNDS;
    private static final AxisAlignedBB ROTOR_BOUNDS;
    
    public BlockGenerator() {
        super(Material.field_151573_f);
        this.func_149711_c(3.5f);
        this.func_149752_b(8.0f);
        this.func_149647_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    public static BlockGenerator getGeneratorBlock(final BlockStateGenerator.GeneratorBlock block) {
        return new BlockGenerator() {
            @Override
            public BlockStateGenerator.GeneratorBlock getGeneratorBlock() {
                return block;
            }
        };
    }
    
    public abstract BlockStateGenerator.GeneratorBlock getGeneratorBlock();
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new BlockStateGenerator(this, this.getTypeProperty());
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        final BlockStateGenerator.GeneratorType type = BlockStateGenerator.GeneratorType.get(this.getGeneratorBlock(), meta & 0xF);
        return this.func_176223_P().func_177226_a((IProperty)this.getTypeProperty(), (Comparable)type);
    }
    
    public int func_176201_c(final IBlockState state) {
        final BlockStateGenerator.GeneratorType type = (BlockStateGenerator.GeneratorType)state.func_177229_b((IProperty)this.getTypeProperty());
        return type.meta;
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176221_a(@Nonnull IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileEntity tile = MekanismUtils.getTileEntitySafe(worldIn, pos);
        if (tile instanceof TileEntityBasicBlock && ((TileEntityBasicBlock)tile).facing != null) {
            state = state.func_177226_a((IProperty)BlockStateFacing.facingProperty, (Comparable)((TileEntityBasicBlock)tile).facing);
        }
        if (tile instanceof IActiveState) {
            state = state.func_177226_a((IProperty)BlockStateGenerator.activeProperty, (Comparable)((IActiveState)tile).getActive());
        }
        return state;
    }
    
    @Deprecated
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block neighborBlock, final BlockPos neighborPos) {
        if (!world.field_72995_K) {
            final TileEntity tileEntity = MekanismUtils.getTileEntity(world, pos);
            if (tileEntity instanceof IMultiblock) {
                ((IMultiblock)tileEntity).doUpdate();
            }
            if (tileEntity instanceof TileEntityBasicBlock) {
                ((TileEntityBasicBlock)tileEntity).onNeighborChange(neighborBlock);
            }
        }
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entityliving, final ItemStack itemstack) {
        final TileEntityBasicBlock tileEntity = (TileEntityBasicBlock)world.func_175625_s(pos);
        EnumFacing change = EnumFacing.SOUTH;
        if (tileEntity.canSetFacing(EnumFacing.DOWN) && tileEntity.canSetFacing(EnumFacing.UP)) {
            final int height = Math.round(entityliving.field_70125_A);
            if (height >= 65) {
                change = EnumFacing.UP;
            }
            else if (height <= -65) {
                change = EnumFacing.DOWN;
            }
        }
        if (change != EnumFacing.DOWN && change != EnumFacing.UP) {
            final int side = MathHelper.func_76128_c(entityliving.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
            switch (side) {
                case 0: {
                    change = EnumFacing.NORTH;
                    break;
                }
                case 1: {
                    change = EnumFacing.EAST;
                    break;
                }
                case 2: {
                    change = EnumFacing.SOUTH;
                    break;
                }
                case 3: {
                    change = EnumFacing.WEST;
                    break;
                }
            }
        }
        tileEntity.setFacing(change);
        tileEntity.redstone = (world.func_175687_A(pos) > 0);
        if (tileEntity instanceof IBoundingBlock) {
            ((IBoundingBlock)tileEntity).onPlace();
        }
        if (!world.field_72995_K && tileEntity instanceof IMultiblock) {
            ((IMultiblock)tileEntity).doUpdate();
        }
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (MekanismConfig.current().client.enableAmbientLighting.val()) {
            final TileEntity tileEntity = MekanismUtils.getTileEntitySafe(world, pos);
            if (tileEntity instanceof IActiveState && !(tileEntity instanceof TileEntitySolarGenerator) && ((IActiveState)tileEntity).getActive() && ((IActiveState)tileEntity).lightUpdate()) {
                return MekanismConfig.current().client.ambientLightingLevel.val();
            }
        }
        return 0;
    }
    
    public int func_180651_a(final IBlockState state) {
        return state.func_177230_c().func_176201_c(state);
    }
    
    @Deprecated
    public float func_180647_a(final IBlockState state, @Nonnull final EntityPlayer player, @Nonnull final World world, @Nonnull final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        return SecurityUtils.canAccess(player, tile) ? super.func_180647_a(state, player, world, pos) : 0.0f;
    }
    
    public void func_149666_a(final CreativeTabs creativetabs, final NonNullList<ItemStack> list) {
        for (final BlockStateGenerator.GeneratorType type : BlockStateGenerator.GeneratorType.values()) {
            if (type.isEnabled()) {
                list.add((Object)new ItemStack((Block)this, 1, type.meta));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random random) {
        final BlockStateGenerator.GeneratorType type = BlockStateGenerator.GeneratorType.get(state.func_177230_c(), state.func_177230_c().func_176201_c(state));
        final TileEntityBasicBlock tileEntity = (TileEntityBasicBlock)world.func_175625_s(pos);
        if (MekanismUtils.isActive((IBlockAccess)world, pos)) {
            final float xRandom = pos.func_177958_n() + 0.5f;
            final float yRandom = pos.func_177956_o() + random.nextFloat() * 6.0f / 16.0f;
            final float zRandom = pos.func_177952_p() + 0.5f;
            final float iRandom = 0.52f;
            final float jRandom = random.nextFloat() * 0.6f - 0.3f;
            if (tileEntity.facing == EnumFacing.WEST) {
                switch (type) {
                    case HEAT_GENERATOR: {
                        world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(xRandom + iRandom), (double)yRandom, (double)(zRandom - jRandom), 0.0, 0.0, 0.0, new int[0]);
                        world.func_175688_a(EnumParticleTypes.FLAME, (double)(xRandom + iRandom), (double)yRandom, (double)(zRandom - jRandom), 0.0, 0.0, 0.0, new int[0]);
                        break;
                    }
                    case BIO_GENERATOR: {
                        world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, pos.func_177958_n() + 0.25, pos.func_177956_o() + 0.2, pos.func_177952_p() + 0.5, 0.0, 0.0, 0.0, new int[0]);
                        break;
                    }
                }
            }
            else if (tileEntity.facing == EnumFacing.EAST) {
                switch (type) {
                    case HEAT_GENERATOR: {
                        world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(xRandom + iRandom), (double)(yRandom + 0.5f), (double)(zRandom - jRandom), 0.0, 0.0, 0.0, new int[0]);
                        world.func_175688_a(EnumParticleTypes.FLAME, (double)(xRandom + iRandom), (double)(yRandom + 0.5f), (double)(zRandom - jRandom), 0.0, 0.0, 0.0, new int[0]);
                        break;
                    }
                    case BIO_GENERATOR: {
                        world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, pos.func_177958_n() + 0.75, pos.func_177956_o() + 0.2, pos.func_177952_p() + 0.5, 0.0, 0.0, 0.0, new int[0]);
                        break;
                    }
                }
            }
            else if (tileEntity.facing == EnumFacing.NORTH) {
                switch (type) {
                    case HEAT_GENERATOR: {
                        world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(xRandom - jRandom), (double)(yRandom + 0.5f), (double)(zRandom - iRandom), 0.0, 0.0, 0.0, new int[0]);
                        world.func_175688_a(EnumParticleTypes.FLAME, (double)(xRandom - jRandom), (double)(yRandom + 0.5f), (double)(zRandom - iRandom), 0.0, 0.0, 0.0, new int[0]);
                        break;
                    }
                    case BIO_GENERATOR: {
                        world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.2, pos.func_177952_p() + 0.25, 0.0, 0.0, 0.0, new int[0]);
                        break;
                    }
                }
            }
            else if (tileEntity.facing == EnumFacing.SOUTH) {
                switch (type) {
                    case HEAT_GENERATOR: {
                        world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(xRandom - jRandom), (double)(yRandom + 0.5f), (double)(zRandom + iRandom), 0.0, 0.0, 0.0, new int[0]);
                        world.func_175688_a(EnumParticleTypes.FLAME, (double)(xRandom - jRandom), (double)(yRandom + 0.5f), (double)(zRandom + iRandom), 0.0, 0.0, 0.0, new int[0]);
                        break;
                    }
                    case BIO_GENERATOR: {
                        world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.2, pos.func_177952_p() + 0.75, 0.0, 0.0, 0.0, new int[0]);
                        break;
                    }
                }
            }
        }
    }
    
    public void func_180663_b(final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        final TileEntityBasicBlock tileEntity = (TileEntityBasicBlock)world.func_175625_s(pos);
        if (!world.field_72995_K && tileEntity instanceof TileEntityTurbineRotor) {
            final int amount = ((TileEntityTurbineRotor)tileEntity).getHousedBlades();
            if (amount > 0) {
                func_180635_a(world, pos, new ItemStack(GeneratorsItems.TurbineBlade, amount));
            }
        }
        if (tileEntity instanceof IBoundingBlock) {
            ((IBoundingBlock)tileEntity).onBreak();
        }
        super.func_180663_b(world, pos, state);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer entityplayer, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        final TileEntityBasicBlock tileEntity = (TileEntityBasicBlock)world.func_175625_s(pos);
        final int metadata = state.func_177230_c().func_176201_c(state);
        final ItemStack stack = entityplayer.func_184586_b(hand);
        if (!stack.func_190926_b()) {
            final IMekWrench wrenchHandler = Wrenches.getHandler(stack);
            if (wrenchHandler != null) {
                final RayTraceResult raytrace = new RayTraceResult(new Vec3d((double)hitX, (double)hitY, (double)hitZ), side, pos);
                if (wrenchHandler.canUseWrench(entityplayer, hand, stack, raytrace)) {
                    if (SecurityUtils.canAccess(entityplayer, (TileEntity)tileEntity)) {
                        wrenchHandler.wrenchUsed(entityplayer, hand, stack, raytrace);
                        if (entityplayer.func_70093_af()) {
                            MekanismUtils.dismantleBlock((Block)this, state, world, pos);
                            return true;
                        }
                        if (tileEntity != null) {
                            tileEntity.setFacing(tileEntity.facing.func_176746_e());
                            world.func_175685_c(pos, (Block)this, true);
                        }
                    }
                    else {
                        SecurityUtils.displayNoAccess(entityplayer);
                    }
                    return true;
                }
            }
        }
        if (metadata == BlockStateGenerator.GeneratorType.TURBINE_CASING.meta || metadata == BlockStateGenerator.GeneratorType.TURBINE_VALVE.meta || metadata == BlockStateGenerator.GeneratorType.TURBINE_VENT.meta) {
            return ((IMultiblock)tileEntity).onActivate(entityplayer, hand, stack);
        }
        if (metadata == BlockStateGenerator.GeneratorType.TURBINE_ROTOR.meta) {
            final TileEntityTurbineRotor rod = (TileEntityTurbineRotor)tileEntity;
            if (!entityplayer.func_70093_af()) {
                if (!stack.func_190926_b() && stack.func_77973_b() == GeneratorsItems.TurbineBlade) {
                    if (rod.addBlade() && !entityplayer.field_71075_bZ.field_75098_d) {
                        stack.func_190918_g(1);
                        if (stack.func_190916_E() == 0) {
                            entityplayer.func_184611_a(hand, ItemStack.field_190927_a);
                        }
                    }
                    return true;
                }
            }
            else if (stack.func_190926_b()) {
                if (rod.removeBlade() && !entityplayer.field_71075_bZ.field_75098_d) {
                    entityplayer.func_184611_a(hand, new ItemStack(GeneratorsItems.TurbineBlade));
                    entityplayer.field_71071_by.func_70296_d();
                }
            }
            else if (stack.func_77973_b() == GeneratorsItems.TurbineBlade && stack.func_190916_E() < stack.func_77976_d() && rod.removeBlade() && !entityplayer.field_71075_bZ.field_75098_d) {
                stack.func_190917_f(1);
                entityplayer.field_71071_by.func_70296_d();
            }
            return true;
        }
        final int guiId = BlockStateGenerator.GeneratorType.get(this.getGeneratorBlock(), metadata).guiId;
        if (guiId != -1 && tileEntity != null && !entityplayer.func_70093_af()) {
            if (SecurityUtils.canAccess(entityplayer, (TileEntity)tileEntity)) {
                entityplayer.openGui((Object)MekanismGenerators.instance, guiId, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            }
            else {
                SecurityUtils.displayNoAccess(entityplayer);
            }
            return true;
        }
        return false;
    }
    
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        final int metadata = state.func_177230_c().func_176201_c(state);
        if (BlockStateGenerator.GeneratorType.get(this.getGeneratorBlock(), metadata) == null) {
            return null;
        }
        return BlockStateGenerator.GeneratorType.get(this.getGeneratorBlock(), metadata).create();
    }
    
    @Nonnull
    @Deprecated
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @Deprecated
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    @Deprecated
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        final BlockStateGenerator.GeneratorType type = BlockStateGenerator.GeneratorType.get(state);
        if (type != null) {
            switch (type) {
                case SOLAR_GENERATOR: {
                    return BlockFaceShape.UNDEFINED;
                }
                case ADVANCED_SOLAR_GENERATOR:
                case WIND_GENERATOR: {
                    return (face == EnumFacing.DOWN) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
                }
                case TURBINE_ROTOR: {
                    return (face != EnumFacing.UP && face != EnumFacing.DOWN) ? BlockFaceShape.MIDDLE_POLE : BlockFaceShape.CENTER;
                }
            }
        }
        return super.func_193383_a(world, state, pos, face);
    }
    
    @SideOnly(Side.CLIENT)
    @Nonnull
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public TileEntity func_149915_a(@Nonnull final World world, final int meta) {
        return null;
    }
    
    @Nonnull
    @Deprecated
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final BlockStateGenerator.GeneratorType type = BlockStateGenerator.GeneratorType.get(state);
        switch (type) {
            case SOLAR_GENERATOR: {
                return BlockGenerator.SOLAR_BOUNDS;
            }
            case TURBINE_ROTOR: {
                return BlockGenerator.ROTOR_BOUNDS;
            }
            default: {
                return super.func_185496_a(state, world, pos);
            }
        }
    }
    
    @Nonnull
    protected ItemStack getDropItem(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        final TileEntityBasicBlock tileEntity = (TileEntityBasicBlock)world.func_175625_s(pos);
        final ItemStack itemStack = new ItemStack(GeneratorsBlocks.Generator, 1, state.func_177230_c().func_176201_c(state));
        if (itemStack.func_77978_p() == null && !(tileEntity instanceof TileEntityMultiblock)) {
            itemStack.func_77982_d(new NBTTagCompound());
        }
        if (tileEntity == null) {
            return ItemStack.field_190927_a;
        }
        if (tileEntity instanceof ISecurityTile) {
            final ISecurityItem securityItem = (ISecurityItem)itemStack.func_77973_b();
            if (securityItem.hasSecurity(itemStack)) {
                securityItem.setOwnerUUID(itemStack, ((ISecurityTile)tileEntity).getSecurity().getOwnerUUID());
                securityItem.setSecurity(itemStack, ((ISecurityTile)tileEntity).getSecurity().getMode());
            }
        }
        if (tileEntity instanceof TileEntityElectricBlock) {
            final IEnergizedItem electricItem = (IEnergizedItem)itemStack.func_77973_b();
            electricItem.setEnergy(itemStack, ((TileEntityElectricBlock)tileEntity).electricityStored);
        }
        if (tileEntity instanceof TileEntityContainerBlock && ((TileEntityContainerBlock)tileEntity).handleInventory()) {
            final ISustainedInventory inventory = (ISustainedInventory)itemStack.func_77973_b();
            inventory.setInventory(((TileEntityContainerBlock)tileEntity).getInventory(new Object[0]), new Object[] { itemStack });
        }
        if (tileEntity instanceof ISustainedData) {
            ((ISustainedData)tileEntity).writeSustainedData(itemStack);
        }
        if (((ISustainedTank)itemStack.func_77973_b()).hasTank(new Object[] { itemStack }) && tileEntity instanceof ISustainedTank) {
            final ISustainedTank tank = (ISustainedTank)tileEntity;
            if (tank.getFluidStack(new Object[0]) != null) {
                ((ISustainedTank)itemStack.func_77973_b()).setFluidStack(tank.getFluidStack(new Object[0]), new Object[] { itemStack });
            }
        }
        return itemStack;
    }
    
    @Deprecated
    public boolean isSideSolid(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EnumFacing side) {
        final BlockStateGenerator.GeneratorType type = BlockStateGenerator.GeneratorType.get(this.getGeneratorBlock(), state.func_177230_c().func_176201_c(state));
        return type != BlockStateGenerator.GeneratorType.SOLAR_GENERATOR && type != BlockStateGenerator.GeneratorType.ADVANCED_SOLAR_GENERATOR && type != BlockStateGenerator.GeneratorType.WIND_GENERATOR && type != BlockStateGenerator.GeneratorType.TURBINE_ROTOR;
    }
    
    public EnumFacing[] getValidRotations(final World world, @Nonnull final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        final EnumFacing[] valid = new EnumFacing[6];
        if (tile instanceof TileEntityBasicBlock) {
            final TileEntityBasicBlock basicTile = (TileEntityBasicBlock)tile;
            for (final EnumFacing dir : EnumFacing.field_82609_l) {
                if (basicTile.canSetFacing(dir)) {
                    valid[dir.ordinal()] = dir;
                }
            }
        }
        return valid;
    }
    
    public boolean rotateBlock(final World world, @Nonnull final BlockPos pos, @Nonnull final EnumFacing axis) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityBasicBlock) {
            final TileEntityBasicBlock basicTile = (TileEntityBasicBlock)tile;
            if (basicTile.canSetFacing(axis)) {
                basicTile.setFacing(axis);
                return true;
            }
        }
        return false;
    }
    
    public PropertyEnum<BlockStateGenerator.GeneratorType> getTypeProperty() {
        return this.getGeneratorBlock().getProperty();
    }
    
    public boolean canCreatureSpawn(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        final int meta = state.func_177230_c().func_176201_c(state);
        switch (meta) {
            case 10:
            case 11:
            case 12: {
                final TileEntityMultiblock<?> tileEntity = (TileEntityMultiblock<?>)MekanismUtils.getTileEntitySafe(world, pos);
                if (tileEntity == null) {
                    break;
                }
                if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
                    if (tileEntity.structure != null) {
                        return false;
                    }
                    break;
                }
                else {
                    if (tileEntity.clientHasStructure) {
                        return false;
                    }
                    break;
                }
                break;
            }
        }
        return super.canCreatureSpawn(state, world, pos, type);
    }
    
    public boolean func_149740_M(final IBlockState blockState) {
        final BlockStateGenerator.GeneratorType generatorType = BlockStateGenerator.GeneratorType.get(blockState);
        return generatorType != null && generatorType.hasRedstoneOutput;
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final BlockStateGenerator.GeneratorType generatorType = BlockStateGenerator.GeneratorType.get(blockState);
        if (generatorType != null && generatorType.hasRedstoneOutput) {
            final TileEntity tile = worldIn.func_175625_s(pos);
            if (tile instanceof IComparatorSupport) {
                return ((IComparatorSupport)tile).getRedstoneLevel();
            }
        }
        return 0;
    }
    
    static {
        SOLAR_BOUNDS = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.699999988079071, 1.0);
        ROTOR_BOUNDS = new AxisAlignedBB(0.375, 0.0, 0.375, 0.625, 1.0, 0.625);
    }
}
