// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.block.state.BlockWorldState;
import com.google.common.cache.LoadingCache;
import net.minecraft.block.state.pattern.BlockPattern;
import net.minecraft.block.SoundType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockPortal;
import mekanism.common.base.IComparatorSupport;
import net.minecraft.block.properties.PropertyEnum;
import mekanism.api.energy.IEnergizedItem;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.base.ITierItem;
import mekanism.common.inventory.InventoryBin;
import net.minecraft.world.EnumSkyBlock;
import mekanism.common.base.IBoundingBlock;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import java.util.Objects;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import mekanism.api.IMekWrench;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.Vec3d;
import mekanism.common.integration.wrenches.Wrenches;
import mekanism.common.util.SecurityUtils;
import mekanism.common.tile.TileEntitySecurityDesk;
import mekanism.common.tile.TileEntityThermalEvaporationController;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.item.EntityItem;
import mekanism.common.tile.TileEntityMultiblock;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.EntityLiving;
import mekanism.common.item.ItemBlockBasic;
import mekanism.common.tier.BaseTier;
import net.minecraft.util.NonNullList;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.block.BlockFire;
import mekanism.common.multiblock.IStructuralMultiblock;
import mekanism.common.multiblock.IMultiblock;
import mekanism.api.Coord4D;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.content.boiler.SynchronizedBoilerData;
import mekanism.common.tile.TileEntitySuperheatingElement;
import mekanism.common.tile.TileEntityInductionPort;
import mekanism.common.tile.TileEntityBin;
import mekanism.common.tile.TileEntityInductionProvider;
import mekanism.common.tile.TileEntityInductionCell;
import mekanism.common.base.IActiveState;
import mekanism.common.block.states.BlockStateFacing;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import mekanism.common.content.tank.SynchronizedTankData;
import net.minecraftforge.fluids.FluidUtil;
import mekanism.common.util.FluidContainerUtils;
import mekanism.common.util.StackUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import mekanism.common.tile.TileEntityDynamicTank;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.block.states.BlockStateBasic;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.material.Material;

public abstract class BlockBasic extends BlockTileDrops
{
    public BlockBasic() {
        super(Material.field_151573_f);
        this.func_149711_c(5.0f);
        this.func_149752_b(10.0f);
        this.func_149647_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    public static BlockBasic getBlockBasic(final BlockStateBasic.BasicBlock block) {
        return new BlockBasic() {
            @Override
            public BlockStateBasic.BasicBlock getBasicBlock() {
                return block;
            }
        };
    }
    
    public static boolean manageInventory(final EntityPlayer player, final TileEntityDynamicTank tileEntity, final EnumHand hand, final ItemStack itemStack) {
        if (tileEntity.structure == null) {
            return false;
        }
        ItemStack copyStack = StackUtils.size(itemStack, 1);
        if (FluidContainerUtils.isFluidContainer(itemStack)) {
            final IFluidHandlerItem handler = FluidUtil.getFluidHandler(copyStack);
            if (FluidUtil.getFluidContained(copyStack) == null) {
                if (((SynchronizedTankData)tileEntity.structure).fluidStored != null) {
                    final int filled = handler.fill(((SynchronizedTankData)tileEntity.structure).fluidStored, !player.field_71075_bZ.field_75098_d);
                    copyStack = handler.getContainer();
                    if (filled > 0) {
                        if (player.field_71075_bZ.field_75098_d) {
                            final FluidStack fluidStored = ((SynchronizedTankData)tileEntity.structure).fluidStored;
                            fluidStored.amount -= filled;
                        }
                        else if (itemStack.func_190916_E() == 1) {
                            final FluidStack fluidStored2 = ((SynchronizedTankData)tileEntity.structure).fluidStored;
                            fluidStored2.amount -= filled;
                            player.func_184611_a(hand, copyStack);
                        }
                        else if (itemStack.func_190916_E() > 1 && player.field_71071_by.func_70441_a(copyStack)) {
                            final FluidStack fluidStored3 = ((SynchronizedTankData)tileEntity.structure).fluidStored;
                            fluidStored3.amount -= filled;
                            itemStack.func_190918_g(1);
                        }
                        if (((SynchronizedTankData)tileEntity.structure).fluidStored.amount == 0) {
                            ((SynchronizedTankData)tileEntity.structure).fluidStored = null;
                        }
                        return true;
                    }
                }
            }
            else {
                final FluidStack itemFluid = FluidUtil.getFluidContained(copyStack);
                final int stored = (((SynchronizedTankData)tileEntity.structure).fluidStored != null) ? ((SynchronizedTankData)tileEntity.structure).fluidStored.amount : 0;
                final int needed = ((SynchronizedTankData)tileEntity.structure).volume * 64000 - stored;
                if (((SynchronizedTankData)tileEntity.structure).fluidStored != null && !((SynchronizedTankData)tileEntity.structure).fluidStored.isFluidEqual(itemFluid)) {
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
                        if (((SynchronizedTankData)tileEntity.structure).fluidStored == null) {
                            ((SynchronizedTankData)tileEntity.structure).fluidStored = drained;
                        }
                        else {
                            final FluidStack fluidStored4 = ((SynchronizedTankData)tileEntity.structure).fluidStored;
                            fluidStored4.amount += drained.amount;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public abstract BlockStateBasic.BasicBlock getBasicBlock();
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new BlockStateBasic(this, this.getTypeProperty());
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        final BlockStateBasic.BasicBlockType type = BlockStateBasic.BasicBlockType.get(this.getBasicBlock(), meta & 0xF);
        return this.func_176223_P().func_177226_a((IProperty)this.getTypeProperty(), (Comparable)type);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((BlockStateBasic.BasicBlockType)state.func_177229_b((IProperty)this.getTypeProperty())).meta;
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176221_a(@Nonnull IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileEntity tile = MekanismUtils.getTileEntitySafe(worldIn, pos);
        if (tile instanceof TileEntityBasicBlock && ((TileEntityBasicBlock)tile).facing != null) {
            state = state.func_177226_a((IProperty)BlockStateFacing.facingProperty, (Comparable)((TileEntityBasicBlock)tile).facing);
        }
        if (tile instanceof IActiveState) {
            state = state.func_177226_a((IProperty)BlockStateBasic.activeProperty, (Comparable)((IActiveState)tile).getActive());
        }
        if (tile instanceof TileEntityInductionCell) {
            state = state.func_177226_a((IProperty)BlockStateBasic.tierProperty, (Comparable)((TileEntityInductionCell)tile).tier.getBaseTier());
        }
        if (tile instanceof TileEntityInductionProvider) {
            state = state.func_177226_a((IProperty)BlockStateBasic.tierProperty, (Comparable)((TileEntityInductionProvider)tile).tier.getBaseTier());
        }
        if (tile instanceof TileEntityBin) {
            state = state.func_177226_a((IProperty)BlockStateBasic.tierProperty, (Comparable)((TileEntityBin)tile).tier.getBaseTier());
        }
        if (tile instanceof TileEntityInductionPort) {
            state = state.func_177226_a((IProperty)BlockStateBasic.activeProperty, (Comparable)((TileEntityInductionPort)tile).mode);
        }
        if (tile instanceof TileEntitySuperheatingElement) {
            final TileEntitySuperheatingElement element = (TileEntitySuperheatingElement)tile;
            boolean active = false;
            if (element.multiblockUUID != null && SynchronizedBoilerData.clientHotMap.get(element.multiblockUUID) != null) {
                active = SynchronizedBoilerData.clientHotMap.get(element.multiblockUUID);
            }
            state = state.func_177226_a((IProperty)BlockStateBasic.activeProperty, (Comparable)active);
        }
        return state;
    }
    
    @Deprecated
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block neighborBlock, final BlockPos fromPos) {
        if (!world.field_72995_K) {
            final TileEntity tileEntity = new Coord4D(pos, world).getTileEntity((IBlockAccess)world);
            if (tileEntity instanceof IMultiblock) {
                ((IMultiblock)tileEntity).doUpdate();
            }
            if (tileEntity instanceof TileEntityBasicBlock) {
                ((TileEntityBasicBlock)tileEntity).onNeighborChange(neighborBlock);
            }
            if (tileEntity instanceof IStructuralMultiblock) {
                ((IStructuralMultiblock)tileEntity).doUpdate();
            }
            final Block newBlock = world.func_180495_p(fromPos).func_177230_c();
            if (BlockStateBasic.BasicBlockType.get(state) == BlockStateBasic.BasicBlockType.REFINED_OBSIDIAN && newBlock instanceof BlockFire) {
                BlockPortalOverride.instance.func_176548_d(world, fromPos);
            }
        }
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final IBlockState state = world.func_180495_p(pos);
        final BlockStateBasic.BasicBlockType type = BlockStateBasic.BasicBlockType.get(this.getBasicBlock(), state.func_177230_c().func_176201_c(state));
        final float defaultResistance = this.field_149781_w / 5.0f;
        if (type == null) {
            return defaultResistance;
        }
        switch (type) {
            case REFINED_OBSIDIAN: {
                return 2400.0f;
            }
            case OSMIUM_BLOCK: {
                return 12.0f;
            }
            case STEEL_BLOCK:
            case BRONZE_BLOCK:
            case STEEL_CASING:
            case SECURITY_DESK:
            case THERMAL_EVAPORATION_BLOCK:
            case THERMAL_EVAPORATION_VALVE:
            case THERMAL_EVAPORATION_CONTROLLER: {
                return 9.0f;
            }
            default: {
                return defaultResistance;
            }
        }
    }
    
    @Deprecated
    public float func_176195_g(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final BlockStateBasic.BasicBlockType type = BlockStateBasic.BasicBlockType.get(this.getBasicBlock(), blockState.func_177230_c().func_176201_c(blockState));
        if (type == BlockStateBasic.BasicBlockType.REFINED_OBSIDIAN) {
            return 50.0f;
        }
        if (type == BlockStateBasic.BasicBlockType.OSMIUM_BLOCK) {
            return 7.5f;
        }
        return this.field_149782_v;
    }
    
    public int func_180651_a(final IBlockState state) {
        return state.func_177230_c().func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs creativetabs, final NonNullList<ItemStack> list) {
        for (final BlockStateBasic.BasicBlockType type : BlockStateBasic.BasicBlockType.values()) {
            if (type.blockType == this.getBasicBlock()) {
                switch (type) {
                    case INDUCTION_CELL:
                    case INDUCTION_PROVIDER:
                    case BIN: {
                        for (final BaseTier tier : BaseTier.values()) {
                            if (type == BlockStateBasic.BasicBlockType.BIN || tier.isObtainable()) {
                                final ItemStack stack = new ItemStack((Block)this, 1, type.meta);
                                ((ItemBlockBasic)stack.func_77973_b()).setBaseTier(stack, tier);
                                list.add((Object)stack);
                            }
                        }
                        break;
                    }
                    default: {
                        list.add((Object)new ItemStack((Block)this, 1, type.meta));
                        break;
                    }
                }
            }
        }
    }
    
    public boolean canCreatureSpawn(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        final int meta = state.func_177230_c().func_176201_c(state);
        switch (this.getBasicBlock()) {
            case BASIC_BLOCK_1: {
                switch (meta) {
                    case 10: {
                        return false;
                    }
                    case 9:
                    case 11: {
                        final TileEntityDynamicTank tileEntity = (TileEntityDynamicTank)MekanismUtils.getTileEntitySafe(world, pos);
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
            case BASIC_BLOCK_2: {
                switch (meta) {
                    case 1:
                    case 2:
                    case 7:
                    case 8: {
                        final TileEntityMultiblock<?> tileEntity2 = (TileEntityMultiblock<?>)MekanismUtils.getTileEntitySafe(world, pos);
                        if (tileEntity2 == null) {
                            return false;
                        }
                        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
                            if (tileEntity2.structure != null) {
                                return false;
                            }
                            return false;
                        }
                        else {
                            if (tileEntity2.clientHasStructure) {
                                return false;
                            }
                            return false;
                        }
                        break;
                    }
                    case 3:
                    case 4: {
                        return false;
                    }
                    default: {
                        return super.canCreatureSpawn(state, world, pos, type);
                    }
                }
                break;
            }
            default: {
                return super.canCreatureSpawn(state, world, pos, type);
            }
        }
    }
    
    public void func_180649_a(final World world, final BlockPos pos, final EntityPlayer player) {
        final BlockStateBasic.BasicBlockType type = BlockStateBasic.BasicBlockType.get(world.func_180495_p(pos));
        if (!world.field_72995_K && type == BlockStateBasic.BasicBlockType.BIN) {
            final TileEntityBin bin = (TileEntityBin)world.func_175625_s(pos);
            final RayTraceResult mop = MekanismUtils.rayTrace(world, player);
            if (mop != null && mop.field_178784_b == bin.facing && !bin.bottomStack.func_190926_b()) {
                ItemStack stack;
                if (player.func_70093_af()) {
                    stack = bin.remove(1).func_77946_l();
                }
                else {
                    stack = bin.removeStack().func_77946_l();
                }
                if (!player.field_71071_by.func_70441_a(stack)) {
                    final BlockPos dropPos = pos.func_177972_a(bin.facing);
                    final Entity item = (Entity)new EntityItem(world, (double)(dropPos.func_177958_n() + 0.5f), (double)(dropPos.func_177956_o() + 0.3f), (double)(dropPos.func_177952_p() + 0.5f), stack);
                    item.func_70024_g(-item.field_70159_w, -item.field_70181_x, -item.field_70179_y);
                    world.func_72838_d(item);
                }
                else {
                    world.func_184148_a((EntityPlayer)null, (double)(pos.func_177958_n() + 0.5f), (double)(pos.func_177956_o() + 0.5f), (double)(pos.func_177952_p() + 0.5f), SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.2f, ((world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.7f + 1.0f) * 2.0f);
                }
            }
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer entityplayer, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tile = world.func_175625_s(pos);
        final ItemStack stack = entityplayer.func_184586_b(hand);
        if (tile instanceof TileEntityThermalEvaporationController) {
            if (!entityplayer.func_70093_af()) {
                if (!world.field_72995_K) {
                    entityplayer.openGui((Object)Mekanism.instance, 33, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
                }
                return true;
            }
        }
        else if (tile instanceof TileEntitySecurityDesk) {
            final UUID ownerUUID = ((TileEntitySecurityDesk)tile).ownerUUID;
            if (!entityplayer.func_70093_af()) {
                if (!world.field_72995_K) {
                    if (ownerUUID == null || entityplayer.func_110124_au().equals(ownerUUID)) {
                        entityplayer.openGui((Object)Mekanism.instance, 57, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
                    }
                    else {
                        SecurityUtils.displayNoAccess(entityplayer);
                    }
                }
                return true;
            }
        }
        else {
            if (tile instanceof TileEntityBin) {
                final TileEntityBin bin = (TileEntityBin)tile;
                final IMekWrench wrenchHandler;
                if (!stack.func_190926_b() && (wrenchHandler = Wrenches.getHandler(stack)) != null) {
                    final RayTraceResult raytrace = new RayTraceResult(new Vec3d((double)hitX, (double)hitY, (double)hitZ), side, pos);
                    if (wrenchHandler.canUseWrench(entityplayer, hand, stack, raytrace)) {
                        if (!world.field_72995_K) {
                            wrenchHandler.wrenchUsed(entityplayer, hand, stack, raytrace);
                            if (entityplayer.func_70093_af()) {
                                MekanismUtils.dismantleBlock(this, state, world, pos);
                                return true;
                            }
                            bin.setFacing(bin.facing.func_176746_e());
                            world.func_175685_c(pos, (Block)this, true);
                        }
                        return true;
                    }
                }
                if (!world.field_72995_K && bin.getItemCount() < bin.tier.getStorage()) {
                    if (bin.addTicks == 0) {
                        if (!stack.func_190926_b()) {
                            final ItemStack remain = bin.add(stack);
                            entityplayer.func_184611_a(hand, remain);
                            bin.addTicks = 5;
                        }
                    }
                    else if (bin.addTicks > 0 && bin.getItemCount() > 0) {
                        final NonNullList<ItemStack> inv = (NonNullList<ItemStack>)entityplayer.field_71071_by.field_70462_a;
                        for (int i = 0; i < inv.size(); ++i) {
                            if (bin.getItemCount() == bin.tier.getStorage()) {
                                break;
                            }
                            if (!((ItemStack)inv.get(i)).func_190926_b()) {
                                final ItemStack remain2 = bin.add((ItemStack)inv.get(i));
                                inv.set(i, (Object)remain2);
                                bin.addTicks = 5;
                            }
                            ((EntityPlayerMP)entityplayer).func_71120_a(entityplayer.field_71070_bA);
                        }
                    }
                }
                return true;
            }
            if (tile instanceof IMultiblock) {
                return world.field_72995_K || ((IMultiblock)world.func_175625_s(pos)).onActivate(entityplayer, hand, stack);
            }
            if (tile instanceof IStructuralMultiblock) {
                return world.field_72995_K || ((IStructuralMultiblock)world.func_175625_s(pos)).onActivate(entityplayer, hand, stack);
            }
        }
        return false;
    }
    
    @Deprecated
    public boolean isSideSolid(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EnumFacing side) {
        return BlockStateBasic.BasicBlockType.get(state) != BlockStateBasic.BasicBlockType.STRUCTURAL_GLASS;
    }
    
    @SideOnly(Side.CLIENT)
    @Nonnull
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @Deprecated
    public boolean func_149662_c(final IBlockState state) {
        final BlockStateBasic.BasicBlockType type = BlockStateBasic.BasicBlockType.get(state);
        return type != null && type.isOpaqueCube;
    }
    
    @Deprecated
    public boolean func_149686_d(final IBlockState state) {
        final BlockStateBasic.BasicBlockType type = BlockStateBasic.BasicBlockType.get(state);
        return type != null && type.isFullBlock;
    }
    
    @Deprecated
    public boolean func_149730_j(final IBlockState state) {
        final BlockStateBasic.BasicBlockType type = BlockStateBasic.BasicBlockType.get(state);
        return type != null && type.isFullBlock;
    }
    
    public int getLightOpacity(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final BlockStateBasic.BasicBlockType type = BlockStateBasic.BasicBlockType.get(state);
        return (type != null && type.isOpaqueCube) ? 255 : 0;
    }
    
    @Nonnull
    @Deprecated
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tileEntity = MekanismUtils.getTileEntitySafe(world, pos);
        final int metadata = state.func_177230_c().func_176201_c(state);
        if (tileEntity instanceof IActiveState && ((IActiveState)tileEntity).getActive() && ((IActiveState)tileEntity).lightUpdate()) {
            return 15;
        }
        if (this.getBasicBlock() == BlockStateBasic.BasicBlock.BASIC_BLOCK_1) {
            switch (metadata) {
                case 2: {
                    return 8;
                }
                case 4: {
                    return 15;
                }
                case 7: {
                    return 12;
                }
            }
        }
        else if (this.getBasicBlock() == BlockStateBasic.BasicBlock.BASIC_BLOCK_2 && metadata == 5 && tileEntity instanceof TileEntitySuperheatingElement) {
            final TileEntitySuperheatingElement element = (TileEntitySuperheatingElement)tileEntity;
            if (element.multiblockUUID != null && SynchronizedBoilerData.clientHotMap.get(element.multiblockUUID) != null) {
                return SynchronizedBoilerData.clientHotMap.get(element.multiblockUUID) ? 15 : 0;
            }
            return 0;
        }
        return 0;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        final BlockStateBasic.BasicBlockType type = BlockStateBasic.BasicBlockType.get(state);
        return type != null && type.tileEntitySupplier != null;
    }
    
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        if (BlockStateBasic.BasicBlockType.get(state) == null) {
            return null;
        }
        return Objects.requireNonNull(BlockStateBasic.BasicBlockType.get(state)).create();
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityBasicBlock) {
            final TileEntityBasicBlock tileEntity = (TileEntityBasicBlock)te;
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
            if (tileEntity instanceof TileEntitySecurityDesk) {
                ((TileEntitySecurityDesk)tileEntity).ownerUUID = placer.func_110124_au();
            }
            if (tileEntity instanceof IBoundingBlock) {
                ((IBoundingBlock)tileEntity).onPlace();
            }
        }
        world.func_175704_b(pos, pos.func_177982_a(1, 1, 1));
        world.func_180500_c(EnumSkyBlock.BLOCK, pos);
        world.func_180500_c(EnumSkyBlock.SKY, pos);
        if (!world.field_72995_K && te != null) {
            if (te instanceof IMultiblock) {
                ((IMultiblock)te).doUpdate();
            }
            if (te instanceof IStructuralMultiblock) {
                ((IStructuralMultiblock)te).doUpdate();
            }
        }
    }
    
    public void func_180663_b(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof IBoundingBlock) {
            ((IBoundingBlock)tileEntity).onBreak();
        }
        super.func_180663_b(world, pos, state);
    }
    
    @Nonnull
    @Override
    protected ItemStack getDropItem(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        final BlockStateBasic.BasicBlockType type = BlockStateBasic.BasicBlockType.get(state);
        final ItemStack ret = new ItemStack((Block)this, 1, state.func_177230_c().func_176201_c(state));
        if (type == BlockStateBasic.BasicBlockType.BIN) {
            final TileEntityBin tileEntity = (TileEntityBin)world.func_175625_s(pos);
            final InventoryBin inv = new InventoryBin(ret);
            ((ITierItem)ret.func_77973_b()).setBaseTier(ret, tileEntity.tier.getBaseTier());
            inv.setItemCount(tileEntity.getItemCount());
            if (tileEntity.getItemCount() > 0) {
                inv.setItemType(tileEntity.itemType);
            }
        }
        else if (type == BlockStateBasic.BasicBlockType.INDUCTION_CELL) {
            final TileEntityInductionCell tileEntity2 = (TileEntityInductionCell)world.func_175625_s(pos);
            ((ItemBlockBasic)ret.func_77973_b()).setBaseTier(ret, tileEntity2.tier.getBaseTier());
        }
        else if (type == BlockStateBasic.BasicBlockType.INDUCTION_PROVIDER) {
            final TileEntityInductionProvider tileEntity3 = (TileEntityInductionProvider)world.func_175625_s(pos);
            ((ItemBlockBasic)ret.func_77973_b()).setBaseTier(ret, tileEntity3.tier.getBaseTier());
        }
        final TileEntity tileEntity4 = world.func_175625_s(pos);
        if (tileEntity4 instanceof IStrictEnergyStorage) {
            final IEnergizedItem energizedItem = (IEnergizedItem)ret.func_77973_b();
            energizedItem.setEnergy(ret, ((IStrictEnergyStorage)tileEntity4).getEnergy());
        }
        return ret;
    }
    
    @Deprecated
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EnumFacing side) {
        return (BlockStateBasic.BasicBlockType.get(state) != BlockStateBasic.BasicBlockType.STRUCTURAL_GLASS || BlockStateBasic.BasicBlockType.get(world.func_180495_p(pos.func_177972_a(side))) != BlockStateBasic.BasicBlockType.STRUCTURAL_GLASS) && super.func_176225_a(state, world, pos, side);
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
    
    public PropertyEnum<BlockStateBasic.BasicBlockType> getTypeProperty() {
        return this.getBasicBlock().getProperty();
    }
    
    public boolean isBeaconBase(final IBlockAccess world, final BlockPos pos, final BlockPos beacon) {
        final BlockStateBasic.BasicBlockType basicBlockType = BlockStateBasic.BasicBlockType.get(world.func_180495_p(pos));
        return basicBlockType != null && basicBlockType.isBeaconBase;
    }
    
    public boolean func_149740_M(final IBlockState blockState) {
        final BlockStateBasic.BasicBlockType basicBlockType = BlockStateBasic.BasicBlockType.get(blockState);
        return basicBlockType != null && basicBlockType.hasRedstoneOutput;
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final BlockStateBasic.BasicBlockType basicBlockType = BlockStateBasic.BasicBlockType.get(blockState);
        if (basicBlockType != null && basicBlockType.hasRedstoneOutput) {
            final TileEntity tile = worldIn.func_175625_s(pos);
            if (tile instanceof IComparatorSupport) {
                return ((IComparatorSupport)tile).getRedstoneLevel();
            }
        }
        return 0;
    }
    
    public static class Size extends BlockPortal.Size
    {
        private int portalBlockCount;
        
        public Size(final World world, final BlockPos pos, final EnumFacing.Axis axis) {
            super(world, pos, axis);
        }
        
        private boolean isFrame(final IBlockState state) {
            final Block block = state.func_177230_c();
            BlockStateBasic.BasicBlockType type = null;
            if (block instanceof BlockBasic) {
                type = BlockStateBasic.BasicBlockType.get(state);
            }
            return block == Blocks.field_150343_Z || type == BlockStateBasic.BasicBlockType.REFINED_OBSIDIAN;
        }
        
        protected int func_180120_a(final BlockPos pos, @Nonnull final EnumFacing facing) {
            int i;
            for (i = 0; i < 22; ++i) {
                final BlockPos blockpos = pos.func_177967_a(facing, i);
                if (!this.func_150857_a(this.field_150867_a.func_180495_p(blockpos).func_177230_c())) {
                    break;
                }
                if (!this.isFrame(this.field_150867_a.func_180495_p(blockpos.func_177977_b()))) {
                    break;
                }
            }
            return this.isFrame(this.field_150867_a.func_180495_p(pos.func_177967_a(facing, i))) ? i : 0;
        }
        
        protected int func_150858_a() {
            this.field_150862_g = 0;
        Label_0169:
            while (this.field_150862_g < 21) {
                for (int i = 0; i < this.field_150868_h; ++i) {
                    final BlockPos blockpos = this.field_150861_f.func_177967_a(this.field_150866_c, i).func_177981_b(this.field_150862_g);
                    final Block block = this.field_150867_a.func_180495_p(blockpos).func_177230_c();
                    if (!this.func_150857_a(block)) {
                        break Label_0169;
                    }
                    if (block == Blocks.field_150427_aO) {
                        ++this.portalBlockCount;
                    }
                    if (i == 0) {
                        if (!this.isFrame(this.field_150867_a.func_180495_p(blockpos.func_177972_a(this.field_150863_d)))) {
                            break Label_0169;
                        }
                    }
                    else if (i == this.field_150868_h - 1 && !this.isFrame(this.field_150867_a.func_180495_p(blockpos.func_177972_a(this.field_150866_c)))) {
                        break Label_0169;
                    }
                }
                ++this.field_150862_g;
            }
            for (int j = 0; j < this.field_150868_h; ++j) {
                if (!this.isFrame(this.field_150867_a.func_180495_p(this.field_150861_f.func_177967_a(this.field_150866_c, j).func_177981_b(this.field_150862_g)))) {
                    this.field_150862_g = 0;
                    break;
                }
            }
            if (this.field_150862_g <= 21 && this.field_150862_g >= 3) {
                return this.field_150862_g;
            }
            this.field_150861_f = null;
            this.field_150868_h = 0;
            return this.field_150862_g = 0;
        }
    }
    
    public static class BlockPortalOverride extends BlockPortal
    {
        public static final BlockPortalOverride instance;
        
        public BlockPortalOverride() {
            this.setRegistryName(new ResourceLocation("minecraft", "portal"));
            this.func_149711_c(-1.0f);
            this.func_149672_a(SoundType.field_185853_f);
            this.func_149715_a(0.75f);
        }
        
        @Nonnull
        public BlockPattern.PatternHelper func_181089_f(@Nonnull final World world, final BlockPos pos) {
            EnumFacing.Axis axis = EnumFacing.Axis.Z;
            Size size = new Size(world, pos, EnumFacing.Axis.X);
            if (!size.func_150860_b()) {
                axis = EnumFacing.Axis.X;
                size = new Size(world, pos, EnumFacing.Axis.Z);
            }
            final LoadingCache<BlockPos, BlockWorldState> loadingCache = (LoadingCache<BlockPos, BlockWorldState>)BlockPattern.func_181627_a(world, true);
            if (!size.func_150860_b()) {
                return new BlockPattern.PatternHelper(pos, EnumFacing.NORTH, EnumFacing.UP, (LoadingCache)loadingCache, 1, 1, 1);
            }
            final int[] aint = new int[EnumFacing.AxisDirection.values().length];
            final EnumFacing enumfacing = MekanismUtils.getRight(size.field_150866_c);
            final BlockPos blockpos = size.field_150861_f.func_177981_b(size.func_181100_a() - 1);
            for (final EnumFacing.AxisDirection direction : EnumFacing.AxisDirection.values()) {
                final BlockPattern.PatternHelper patternHelper = new BlockPattern.PatternHelper((enumfacing.func_176743_c() == direction) ? blockpos : blockpos.func_177967_a(size.field_150866_c, size.func_181101_b() - 1), EnumFacing.func_181076_a(direction, axis), EnumFacing.UP, (LoadingCache)loadingCache, size.func_181101_b(), size.func_181100_a(), 1);
                for (int i = 0; i < size.func_181101_b(); ++i) {
                    for (int j = 0; j < size.func_181100_a(); ++j) {
                        if (patternHelper.func_177670_a(i, j, 1).func_177509_a().func_185904_a() != Material.field_151579_a) {
                            final int[] array = aint;
                            final int ordinal = direction.ordinal();
                            ++array[ordinal];
                        }
                    }
                }
            }
            EnumFacing.AxisDirection axisDirection = EnumFacing.AxisDirection.POSITIVE;
            for (final EnumFacing.AxisDirection direction2 : EnumFacing.AxisDirection.values()) {
                if (aint[direction2.ordinal()] < aint[axisDirection.ordinal()]) {
                    axisDirection = direction2;
                }
            }
            return new BlockPattern.PatternHelper((enumfacing.func_176743_c() == axisDirection) ? blockpos : blockpos.func_177967_a(size.field_150866_c, size.func_181101_b() - 1), EnumFacing.func_181076_a(axisDirection, axis), EnumFacing.UP, (LoadingCache)loadingCache, size.func_181101_b(), size.func_181100_a(), 1);
        }
        
        public void func_189540_a(final IBlockState state, @Nonnull final World world, @Nonnull final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
            final EnumFacing.Axis axis = (EnumFacing.Axis)state.func_177229_b((IProperty)BlockPortalOverride.field_176550_a);
            if (axis == EnumFacing.Axis.X || axis == EnumFacing.Axis.Z) {
                final Size size = new Size(world, pos, axis);
                if (!size.func_150860_b() || size.portalBlockCount < size.field_150868_h * size.field_150862_g) {
                    world.func_175656_a(pos, Blocks.field_150350_a.func_176223_P());
                }
            }
        }
        
        public boolean func_176548_d(@Nonnull final World world, final BlockPos pos) {
            return this.trySpawnPortal(world, pos, EnumFacing.Axis.X) || this.trySpawnPortal(world, pos, EnumFacing.Axis.Z);
        }
        
        private boolean trySpawnPortal(@Nonnull final World world, final BlockPos pos, final EnumFacing.Axis axis) {
            final Size size = new Size(world, pos, axis);
            if (size.func_150860_b() && size.portalBlockCount == 0 && !ForgeEventFactory.onTrySpawnPortal(world, pos, (BlockPortal.Size)size)) {
                size.func_150859_c();
                return true;
            }
            return false;
        }
        
        static {
            instance = new BlockPortalOverride();
        }
    }
    
    public static class NeighborListener
    {
        public static final NeighborListener instance;
        
        public NeighborListener() {
            MinecraftForge.EVENT_BUS.register((Object)this);
        }
        
        @SubscribeEvent
        public void onNeighborNotify(final BlockEvent.NeighborNotifyEvent e) {
            if (e.getState().func_177230_c() == Blocks.field_150343_Z) {
                final World world = e.getWorld();
                final Block newBlock = world.func_180495_p(e.getPos()).func_177230_c();
                if (newBlock instanceof BlockFire) {
                    BlockPortalOverride.instance.func_176548_d(world, e.getPos());
                }
            }
        }
        
        static {
            instance = new NeighborListener();
        }
    }
}
