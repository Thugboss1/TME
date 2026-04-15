// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block;

import net.minecraft.block.state.BlockFaceShape;
import mekanism.common.util.MultipartUtils;
import mekanism.common.tile.TileEntityLaser;
import mekanism.client.render.particle.MekanismParticleHelper;
import net.minecraft.client.particle.ParticleManager;
import mekanism.common.content.entangloporter.InventoryFrequency;
import mekanism.common.tile.TileEntityQuantumEntangloporter;
import mekanism.api.energy.IEnergizedItem;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.base.ISustainedTank;
import mekanism.common.base.ISustainedInventory;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.base.ISustainedData;
import mekanism.common.base.ISideConfiguration;
import mekanism.common.util.ItemDataUtils;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.security.ISecurityItem;
import mekanism.common.security.ISecurityTile;
import mekanism.common.base.ITierItem;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import mekanism.common.util.PipeUtils;
import net.minecraftforge.fluids.FluidUtil;
import mekanism.common.util.StackUtils;
import mekanism.common.tile.TileEntityLaserAmplifier;
import mekanism.common.base.IComparatorSupport;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import mekanism.api.IMekWrench;
import net.minecraft.entity.player.EntityPlayerMP;
import mekanism.common.network.PacketLogisticalSorterGui;
import mekanism.common.util.FluidContainerUtils;
import mekanism.common.util.SecurityUtils;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import mekanism.common.integration.wrenches.Wrenches;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import mekanism.common.tier.FluidTankTier;
import net.minecraft.item.Item;
import mekanism.common.item.ItemBlockMachine;
import net.minecraft.block.Block;
import mekanism.common.base.IFactory;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumParticleTypes;
import mekanism.common.tile.TileEntityMetallurgicInfuser;
import mekanism.common.config.MekanismConfig;
import java.util.Random;
import mekanism.common.base.IBoundingBlock;
import mekanism.common.util.InventoryUtils;
import mekanism.api.Coord4D;
import mekanism.common.tile.TileEntityLogisticalSorter;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.tile.TileEntityFactory;
import mekanism.common.tile.TileEntityFluidTank;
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
import mekanism.common.block.states.BlockStateMachine;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;

public abstract class BlockMachine extends BlockMekanismContainer
{
    private static final AxisAlignedBB CHARGEPAD_BOUNDS;
    private static final AxisAlignedBB TANK_BOUNDS;
    private static final AxisAlignedBB LASER_BOUNDS;
    private static final AxisAlignedBB LOGISTICAL_SORTER_BOUNDS;
    
    public BlockMachine() {
        super(Material.field_151573_f);
        this.func_149711_c(3.5f);
        this.func_149752_b(16.0f);
        this.func_149647_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    public static BlockMachine getBlockMachine(final BlockStateMachine.MachineBlock block) {
        return new BlockMachine() {
            @Override
            public BlockStateMachine.MachineBlock getMachineBlock() {
                return block;
            }
        };
    }
    
    public abstract BlockStateMachine.MachineBlock getMachineBlock();
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new BlockStateMachine(this, this.getTypeProperty());
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get(this.getMachineBlock(), meta & 0xF);
        return this.func_176223_P().func_177226_a((IProperty)this.getTypeProperty(), (Comparable)type);
    }
    
    public int func_176201_c(final IBlockState state) {
        final BlockStateMachine.MachineType type = (BlockStateMachine.MachineType)state.func_177229_b((IProperty)this.getTypeProperty());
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
            state = state.func_177226_a((IProperty)BlockStateMachine.activeProperty, (Comparable)((IActiveState)tile).getActive());
        }
        if (tile instanceof TileEntityFluidTank) {
            state = state.func_177226_a((IProperty)BlockStateMachine.tierProperty, (Comparable)((TileEntityFluidTank)tile).tier.getBaseTier());
        }
        if (tile instanceof TileEntityFactory) {
            state = state.func_177226_a((IProperty)BlockStateMachine.recipeProperty, (Comparable)((TileEntityFactory)tile).getRecipeType());
        }
        return state;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntityBasicBlock tileEntity = (TileEntityBasicBlock)world.func_175625_s(pos);
        if (tileEntity == null) {
            return;
        }
        EnumFacing change = EnumFacing.SOUTH;
        if (tileEntity.canSetFacing(EnumFacing.DOWN) && tileEntity.canSetFacing(EnumFacing.UP)) {
            final int height = Math.round(placer.field_70125_A);
            if (height >= 65) {
                change = EnumFacing.UP;
            }
            else if (height <= -65) {
                change = EnumFacing.DOWN;
            }
        }
        if (change != EnumFacing.DOWN && change != EnumFacing.UP) {
            final int side = MathHelper.func_76128_c(placer.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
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
        if (tileEntity instanceof TileEntityLogisticalSorter) {
            final TileEntityLogisticalSorter transporter = (TileEntityLogisticalSorter)tileEntity;
            if (!transporter.hasInventory()) {
                for (final EnumFacing dir : EnumFacing.field_82609_l) {
                    final TileEntity tile = Coord4D.get(transporter).offset(dir).getTileEntity((IBlockAccess)world);
                    if (InventoryUtils.isItemHandler(tile, dir)) {
                        tileEntity.setFacing(dir.func_176734_d());
                        break;
                    }
                }
            }
        }
        if (tileEntity instanceof IBoundingBlock) {
            ((IBoundingBlock)tileEntity).onPlace();
        }
    }
    
    public void func_180663_b(final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        final TileEntityBasicBlock tileEntity = (TileEntityBasicBlock)world.func_175625_s(pos);
        if (tileEntity instanceof IBoundingBlock) {
            ((IBoundingBlock)tileEntity).onBreak();
        }
        super.func_180663_b(world, pos, state);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random random) {
        final TileEntityBasicBlock tileEntity = (TileEntityBasicBlock)world.func_175625_s(pos);
        if (tileEntity instanceof TileEntityFluidTank) {
            return;
        }
        if (MekanismUtils.isActive((IBlockAccess)world, pos) && ((IActiveState)tileEntity).renderUpdate() && MekanismConfig.current().client.machineEffects.val()) {
            final float xRandom = pos.func_177958_n() + 0.5f;
            final float yRandom = pos.func_177956_o() + 0.0f + random.nextFloat() * 6.0f / 16.0f;
            final float zRandom = pos.func_177952_p() + 0.5f;
            final float iRandom = 0.52f;
            final float jRandom = random.nextFloat() * 0.6f - 0.3f;
            EnumFacing side = tileEntity.facing;
            if (tileEntity instanceof TileEntityMetallurgicInfuser) {
                side = side.func_176734_d();
            }
            switch (side) {
                case WEST: {
                    world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(xRandom - iRandom), (double)yRandom, (double)(zRandom + jRandom), 0.0, 0.0, 0.0, new int[0]);
                    world.func_175688_a(EnumParticleTypes.REDSTONE, (double)(xRandom - iRandom), (double)yRandom, (double)(zRandom + jRandom), 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
                case EAST: {
                    world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(xRandom + iRandom), (double)yRandom, (double)(zRandom + jRandom), 0.0, 0.0, 0.0, new int[0]);
                    world.func_175688_a(EnumParticleTypes.REDSTONE, (double)(xRandom + iRandom), (double)yRandom, (double)(zRandom + jRandom), 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
                case NORTH: {
                    world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(xRandom + jRandom), (double)yRandom, (double)(zRandom - iRandom), 0.0, 0.0, 0.0, new int[0]);
                    world.func_175688_a(EnumParticleTypes.REDSTONE, (double)(xRandom + jRandom), (double)yRandom, (double)(zRandom - iRandom), 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
                case SOUTH: {
                    world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(xRandom + jRandom), (double)yRandom, (double)(zRandom + iRandom), 0.0, 0.0, 0.0, new int[0]);
                    world.func_175688_a(EnumParticleTypes.REDSTONE, (double)(xRandom + jRandom), (double)yRandom, (double)(zRandom + iRandom), 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
            }
        }
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (MekanismConfig.current().client.enableAmbientLighting.val()) {
            final TileEntity tileEntity = MekanismUtils.getTileEntitySafe(world, pos);
            if (tileEntity instanceof IActiveState && ((IActiveState)tileEntity).lightUpdate() && ((IActiveState)tileEntity).wasActiveRecently()) {
                return MekanismConfig.current().client.ambientLightingLevel.val();
            }
        }
        return 0;
    }
    
    public int func_180651_a(final IBlockState state) {
        return state.func_177230_c().func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs creativetabs, final NonNullList<ItemStack> list) {
        for (final BlockStateMachine.MachineType type : BlockStateMachine.MachineType.getValidMachines()) {
            if (type.typeBlock == this.getMachineBlock() && type.isEnabled()) {
                switch (type) {
                    case BASIC_FACTORY:
                    case ADVANCED_FACTORY:
                    case ELITE_FACTORY: {
                        for (final IFactory.RecipeType recipe : IFactory.RecipeType.values()) {
                            if (recipe.getType().isEnabled()) {
                                final ItemStack stack = new ItemStack((Block)this, 1, type.meta);
                                ((IFactory)stack.func_77973_b()).setRecipeType(recipe.ordinal(), stack);
                                list.add((Object)stack);
                            }
                        }
                        continue;
                    }
                    case FLUID_TANK: {
                        final ItemBlockMachine itemMachine = (ItemBlockMachine)Item.func_150898_a((Block)this);
                        for (final FluidTankTier tier : FluidTankTier.values()) {
                            final ItemStack stack2 = new ItemStack((Block)this, 1, type.meta);
                            itemMachine.setBaseTier(stack2, tier.getBaseTier());
                            list.add((Object)stack2);
                        }
                        continue;
                    }
                    default: {
                        list.add((Object)new ItemStack((Block)this, 1, type.meta));
                        continue;
                    }
                }
            }
        }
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
                    if (SecurityUtils.canAccess(entityplayer, tileEntity)) {
                        wrenchHandler.wrenchUsed(entityplayer, hand, stack, raytrace);
                        if (entityplayer.func_70093_af()) {
                            MekanismUtils.dismantleBlock((Block)this, state, world, pos);
                            return true;
                        }
                        if (tileEntity != null) {
                            EnumFacing change = tileEntity.facing.func_176746_e();
                            if (tileEntity instanceof TileEntityLogisticalSorter && !((TileEntityLogisticalSorter)tileEntity).hasInventory()) {
                                for (final EnumFacing dir : EnumFacing.field_82609_l) {
                                    final TileEntity tile = Coord4D.get(tileEntity).offset(dir).getTileEntity((IBlockAccess)world);
                                    if (InventoryUtils.isItemHandler(tile, dir)) {
                                        change = dir.func_176734_d();
                                        break;
                                    }
                                }
                            }
                            tileEntity.setFacing(change);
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
        if (tileEntity != null) {
            final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get(this.getMachineBlock(), metadata);
            switch (type) {
                case PERSONAL_CHEST: {
                    if (!entityplayer.func_70093_af() && !world.isSideSolid(pos.func_177984_a(), EnumFacing.DOWN)) {
                        if (SecurityUtils.canAccess(entityplayer, tileEntity)) {
                            entityplayer.openGui((Object)Mekanism.instance, type.guiId, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
                        }
                        else {
                            SecurityUtils.displayNoAccess(entityplayer);
                        }
                        return true;
                    }
                    break;
                }
                case FLUID_TANK: {
                    if (!entityplayer.func_70093_af()) {
                        if (SecurityUtils.canAccess(entityplayer, tileEntity)) {
                            if (!stack.func_190926_b() && FluidContainerUtils.isFluidContainer(stack)) {
                                if (this.manageInventory(entityplayer, (TileEntityFluidTank)tileEntity, hand, stack)) {
                                    entityplayer.field_71071_by.func_70296_d();
                                    return true;
                                }
                            }
                            else {
                                entityplayer.openGui((Object)Mekanism.instance, type.guiId, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
                            }
                        }
                        else {
                            SecurityUtils.displayNoAccess(entityplayer);
                        }
                        return true;
                    }
                    break;
                }
                case LOGISTICAL_SORTER: {
                    if (!entityplayer.func_70093_af()) {
                        if (SecurityUtils.canAccess(entityplayer, tileEntity)) {
                            PacketLogisticalSorterGui.LogisticalSorterGuiMessage.openServerGui(PacketLogisticalSorterGui.SorterGuiPacket.SERVER, 0, world, (EntityPlayerMP)entityplayer, Coord4D.get(tileEntity), -1);
                        }
                        else {
                            SecurityUtils.displayNoAccess(entityplayer);
                        }
                        return true;
                    }
                    break;
                }
                default: {
                    if (!entityplayer.func_70093_af() && type.guiId != -1) {
                        if (SecurityUtils.canAccess(entityplayer, tileEntity)) {
                            entityplayer.openGui((Object)Mekanism.instance, type.guiId, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
                        }
                        else {
                            SecurityUtils.displayNoAccess(entityplayer);
                        }
                        return true;
                    }
                    break;
                }
            }
        }
        return false;
    }
    
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        final int metadata = state.func_177230_c().func_176201_c(state);
        if (BlockStateMachine.MachineType.get(this.getMachineBlock(), metadata) == null) {
            return null;
        }
        return BlockStateMachine.MachineType.get(this.getMachineBlock(), metadata).create();
    }
    
    public TileEntity func_149915_a(@Nonnull final World world, final int metadata) {
        return null;
    }
    
    @Deprecated
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    @Deprecated
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @SideOnly(Side.CLIENT)
    @Nonnull
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @Deprecated
    public float func_180647_a(final IBlockState state, @Nonnull final EntityPlayer player, @Nonnull final World world, @Nonnull final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        return SecurityUtils.canAccess(player, tile) ? super.func_180647_a(state, player, world, pos) : 0.0f;
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final IBlockState state = world.func_180495_p(pos);
        if (BlockStateMachine.MachineType.get(this.getMachineBlock(), state.func_177230_c().func_176201_c(state)) != BlockStateMachine.MachineType.PERSONAL_CHEST) {
            return this.field_149781_w;
        }
        return -1.0f;
    }
    
    @Deprecated
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    @Deprecated
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof IComparatorSupport) {
            return ((IComparatorSupport)tileEntity).getRedstoneLevel();
        }
        if (!(tileEntity instanceof TileEntityLaserAmplifier)) {
            return 0;
        }
        final TileEntityLaserAmplifier amplifier = (TileEntityLaserAmplifier)tileEntity;
        if (amplifier.outputMode == TileEntityLaserAmplifier.RedstoneOutput.ENERGY_CONTENTS) {
            return amplifier.getRedstoneLevel();
        }
        return this.func_180656_a(state, (IBlockAccess)world, pos, null);
    }
    
    private boolean manageInventory(final EntityPlayer player, final TileEntityFluidTank tileEntity, final EnumHand hand, final ItemStack itemStack) {
        ItemStack copyStack = StackUtils.size(itemStack.func_77946_l(), 1);
        if (FluidContainerUtils.isFluidContainer(itemStack)) {
            final IFluidHandlerItem handler = FluidUtil.getFluidHandler(copyStack);
            if (FluidUtil.getFluidContained(copyStack) == null) {
                if (tileEntity.fluidTank.getFluid() != null) {
                    final int filled = handler.fill(tileEntity.fluidTank.getFluid(), !player.field_71075_bZ.field_75098_d);
                    copyStack = handler.getContainer();
                    if (filled > 0) {
                        if (itemStack.func_190916_E() == 1) {
                            player.func_184611_a(hand, copyStack);
                        }
                        else if (itemStack.func_190916_E() > 1 && player.field_71071_by.func_70441_a(copyStack)) {
                            itemStack.func_190918_g(1);
                        }
                        else {
                            player.func_146097_a(copyStack, false, true);
                            itemStack.func_190918_g(1);
                        }
                        if (tileEntity.tier != FluidTankTier.CREATIVE) {
                            tileEntity.fluidTank.drain(filled, true);
                        }
                        return true;
                    }
                }
            }
            else {
                final FluidStack itemFluid = FluidUtil.getFluidContained(copyStack);
                final int needed = tileEntity.getCurrentNeeded();
                if (tileEntity.fluidTank.getFluid() != null && !tileEntity.fluidTank.getFluid().isFluidEqual(itemFluid)) {
                    return false;
                }
                boolean filled2 = false;
                final FluidStack drained = handler.drain(needed, !player.field_71075_bZ.field_75098_d);
                copyStack = handler.getContainer();
                if (copyStack.func_190916_E() == 0) {
                    copyStack = ItemStack.field_190927_a;
                }
                if (drained != null) {
                    if (player.field_71075_bZ.field_75098_d) {
                        filled2 = true;
                    }
                    else if (!copyStack.func_190926_b()) {
                        if (itemStack.func_190916_E() == 1) {
                            player.func_184611_a(hand, copyStack);
                            filled2 = true;
                        }
                        else if (player.field_71071_by.func_70441_a(copyStack)) {
                            itemStack.func_190918_g(1);
                            filled2 = true;
                        }
                    }
                    else {
                        itemStack.func_190918_g(1);
                        if (itemStack.func_190916_E() == 0) {
                            player.func_184611_a(hand, ItemStack.field_190927_a);
                        }
                        filled2 = true;
                    }
                    if (filled2) {
                        int toFill = tileEntity.fluidTank.getCapacity() - tileEntity.fluidTank.getFluidAmount();
                        if (tileEntity.tier != FluidTankTier.CREATIVE) {
                            toFill = Math.min(toFill, drained.amount);
                        }
                        tileEntity.fluidTank.fill(PipeUtils.copy(drained, toFill), true);
                        if (drained.amount - toFill > 0) {
                            tileEntity.pushUp(PipeUtils.copy(itemFluid, drained.amount - toFill), true);
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    @Deprecated
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block neighborBlock, final BlockPos neighborPos) {
        if (!world.field_72995_K) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileEntityBasicBlock) {
                ((TileEntityBasicBlock)tileEntity).onNeighborChange(neighborBlock);
            }
            if (tileEntity instanceof TileEntityLogisticalSorter) {
                final TileEntityLogisticalSorter sorter = (TileEntityLogisticalSorter)tileEntity;
                if (!sorter.hasInventory()) {
                    for (final EnumFacing dir : EnumFacing.field_82609_l) {
                        final TileEntity tile = Coord4D.get(tileEntity).offset(dir).getTileEntity((IBlockAccess)world);
                        if (InventoryUtils.isItemHandler(tile, dir)) {
                            sorter.setFacing(dir.func_176734_d());
                            return;
                        }
                    }
                }
            }
        }
    }
    
    @Nonnull
    @Override
    protected ItemStack getDropItem(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        final TileEntityBasicBlock tileEntity = (TileEntityBasicBlock)world.func_175625_s(pos);
        final ItemStack itemStack = new ItemStack((Block)this, 1, state.func_177230_c().func_176201_c(state));
        if (itemStack.func_77978_p() == null) {
            itemStack.func_77982_d(new NBTTagCompound());
        }
        if (tileEntity instanceof TileEntityFluidTank) {
            final ITierItem tierItem = (ITierItem)itemStack.func_77973_b();
            tierItem.setBaseTier(itemStack, ((TileEntityFluidTank)tileEntity).tier.getBaseTier());
        }
        if (tileEntity instanceof ISecurityTile) {
            final ISecurityItem securityItem = (ISecurityItem)itemStack.func_77973_b();
            if (securityItem.hasSecurity(itemStack)) {
                securityItem.setOwnerUUID(itemStack, ((ISecurityTile)tileEntity).getSecurity().getOwnerUUID());
                securityItem.setSecurity(itemStack, ((ISecurityTile)tileEntity).getSecurity().getMode());
            }
        }
        if (tileEntity instanceof IUpgradeTile) {
            ((IUpgradeTile)tileEntity).getComponent().write(ItemDataUtils.getDataMap(itemStack));
        }
        if (tileEntity instanceof ISideConfiguration) {
            final ISideConfiguration config = (ISideConfiguration)tileEntity;
            config.getConfig().write(ItemDataUtils.getDataMap(itemStack));
            config.getEjector().write(ItemDataUtils.getDataMap(itemStack));
        }
        if (tileEntity instanceof ISustainedData) {
            ((ISustainedData)tileEntity).writeSustainedData(itemStack);
        }
        if (tileEntity instanceof IRedstoneControl) {
            final IRedstoneControl control = (IRedstoneControl)tileEntity;
            ItemDataUtils.setInt(itemStack, "controlType", control.getControlType().ordinal());
        }
        if (tileEntity instanceof TileEntityContainerBlock && ((TileEntityContainerBlock)tileEntity).inventory.size() > 0) {
            final ISustainedInventory inventory = (ISustainedInventory)itemStack.func_77973_b();
            inventory.setInventory(((ISustainedInventory)tileEntity).getInventory(new Object[0]), itemStack);
        }
        if (((ISustainedTank)itemStack.func_77973_b()).hasTank(itemStack) && tileEntity instanceof ISustainedTank && ((ISustainedTank)tileEntity).getFluidStack(new Object[0]) != null) {
            ((ISustainedTank)itemStack.func_77973_b()).setFluidStack(((ISustainedTank)tileEntity).getFluidStack(new Object[0]), itemStack);
        }
        if (tileEntity instanceof TileEntityFactory) {
            final IFactory factoryItem = (IFactory)itemStack.func_77973_b();
            factoryItem.setRecipeType(((TileEntityFactory)tileEntity).getRecipeType().ordinal(), itemStack);
        }
        if (tileEntity instanceof IStrictEnergyStorage) {
            final IEnergizedItem energizedItem = (IEnergizedItem)itemStack.func_77973_b();
            energizedItem.setEnergy(itemStack, ((IStrictEnergyStorage)tileEntity).getEnergy());
        }
        if (tileEntity instanceof TileEntityQuantumEntangloporter) {
            final InventoryFrequency frequency = ((TileEntityQuantumEntangloporter)tileEntity).frequency;
            if (frequency != null) {
                ItemDataUtils.setCompound(itemStack, "entangleporter_frequency", frequency.getIdentity().serialize());
            }
        }
        return itemStack;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addHitEffects(final IBlockState state, final World world, final RayTraceResult target, final ParticleManager manager) {
        if (!target.field_72313_a.equals((Object)RayTraceResult.Type.BLOCK)) {
            return super.addHitEffects(state, world, target, manager);
        }
        final BlockStateMachine.MachineType type = (BlockStateMachine.MachineType)state.func_177229_b((IProperty)this.getTypeProperty());
        return (type == BlockStateMachine.MachineType.FLUID_TANK && MekanismParticleHelper.addBlockHitEffects(world, target.func_178782_a(), target.field_178784_b, manager)) || super.addHitEffects(state, world, target, manager);
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get(this.getMachineBlock(), state.func_177230_c().func_176201_c(state));
        return type == BlockStateMachine.MachineType.LASER_AMPLIFIER;
    }
    
    @Nonnull
    @Deprecated
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get(this.getMachineBlock(), state.func_177230_c().func_176201_c(state));
        final TileEntity tile = MekanismUtils.getTileEntitySafe(world, pos);
        if (type == null) {
            return super.func_185496_a(state, world, pos);
        }
        switch (type) {
            case CHARGEPAD: {
                return BlockMachine.CHARGEPAD_BOUNDS;
            }
            case FLUID_TANK: {
                return BlockMachine.TANK_BOUNDS;
            }
            case LASER: {
                if (tile instanceof TileEntityLaser) {
                    return MultipartUtils.rotate(BlockMachine.LASER_BOUNDS.func_72317_d(-0.5, -0.5, -0.5), ((TileEntityLaser)tile).facing).func_72317_d(0.5, 0.5, 0.5);
                }
            }
            case LOGISTICAL_SORTER: {
                if (tile instanceof TileEntityLogisticalSorter) {
                    return MultipartUtils.rotate(BlockMachine.LOGISTICAL_SORTER_BOUNDS.func_72317_d(-0.5, -0.5, -0.5), ((TileEntityLogisticalSorter)tile).facing).func_72317_d(0.5, 0.5, 0.5);
                }
                break;
            }
        }
        return super.func_185496_a(state, world, pos);
    }
    
    @Deprecated
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public boolean isSideSolid(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EnumFacing side) {
        final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get(this.getMachineBlock(), state.func_177230_c().func_176201_c(state));
        if (type != null) {
            switch (type) {
                case PERSONAL_CHEST:
                case CHARGEPAD: {
                    return false;
                }
                case FLUID_TANK: {
                    return side == EnumFacing.UP || side == EnumFacing.DOWN;
                }
            }
        }
        return true;
    }
    
    @Nonnull
    @Deprecated
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        final BlockStateMachine.MachineType type = BlockStateMachine.MachineType.get(this.getMachineBlock(), state.func_177230_c().func_176201_c(state));
        if (type != null) {
            switch (type) {
                case PERSONAL_CHEST:
                case LOGISTICAL_SORTER:
                case LASER: {
                    return BlockFaceShape.UNDEFINED;
                }
                case ELECTRIC_PUMP:
                case FLUIDIC_PLENISHER: {
                    return (face == EnumFacing.UP || face == EnumFacing.DOWN) ? BlockFaceShape.CENTER_BIG : BlockFaceShape.UNDEFINED;
                }
                case CHARGEPAD: {
                    return (face == EnumFacing.DOWN) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
                }
                case FLUID_TANK: {
                    return (face != EnumFacing.UP && face != EnumFacing.DOWN) ? BlockFaceShape.UNDEFINED : BlockFaceShape.SOLID;
                }
            }
        }
        return super.func_193383_a(world, state, pos, face);
    }
    
    public PropertyEnum<BlockStateMachine.MachineType> getTypeProperty() {
        return this.getMachineBlock().getProperty();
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
    
    @Deprecated
    public int func_180656_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity tile = MekanismUtils.getTileEntitySafe(world, pos);
        if (tile instanceof TileEntityLaserAmplifier) {
            return ((TileEntityLaserAmplifier)tile).emittingRedstone ? 15 : 0;
        }
        return 0;
    }
    
    static {
        CHARGEPAD_BOUNDS = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.05999999865889549, 1.0);
        TANK_BOUNDS = new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 1.0, 0.875);
        LASER_BOUNDS = new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 1.0, 0.75);
        LOGISTICAL_SORTER_BOUNDS = new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 1.0, 0.875);
    }
}
