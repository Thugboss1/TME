// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.imprinter;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.material.MapColor;
import net.minecraft.util.Rotation;
import net.minecraft.util.Mirror;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.item.Item;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.creativetab.CreativeTabs;
import java.util.Random;
import net.minecraft.util.NonNullList;
import com.google.common.base.Predicate;
import net.minecraft.world.Explosion;
import net.minecraft.world.WorldServer;
import net.minecraft.client.particle.ParticleManager;
import net.minecraftforge.common.IPlantable;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.Block;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.material.Material;
import net.minecraft.block.SoundType;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.entity.EntityLiving;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.ArrayList;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.property.IUnlistedProperty;
import scala.collection.immutable.List;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import scala.Option;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001}<Q!\u0001\u0002\t\u00025\taB\u00117pG.LU\u000e\u001d:j]R,'O\u0003\u0002\u0004\t\u0005I\u0011.\u001c9sS:$XM\u001d\u0006\u0003\u000b\u0019\t\u0001\"\\1dQ&tWm\u001d\u0006\u0003\u000f!\t\u0011bZ3oIV\u001cHO]=\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001\u0001\t\u0003\u001d=i\u0011A\u0001\u0004\u0006!\tA\t!\u0005\u0002\u000f\u00052|7m[%naJLg\u000e^3s'\u001dy!CF\u0011([A\u0002\"a\u0005\u000b\u000e\u0003\u0011I!!\u0006\u0003\u0003!\t\u000b7/Z'bG\"Lg.\u001a\"m_\u000e\\\u0007cA\f\u001d=5\t\u0001D\u0003\u0002\u001a5\u0005)!\r\\8dW*\u00111\u0004C\u0001\u0004Y&\u0014\u0017BA\u000f\u0019\u0005\u0015A\u0015m\u001d+F!\tqq$\u0003\u0002!\u0005\tiA+\u001b7f\u00136\u0004(/\u001b8uKJ\u0004\"AI\u0013\u000e\u0003\rR!\u0001\n\u000e\u0002\r\r|g/\u001a:t\u0013\t13E\u0001\bCY>\u001c7nQ8wKJ\f'\r\\3\u0011\u0005!ZS\"A\u0015\u000b\u0005)2\u0011aA4vS&\u0011A&\u000b\u0002\u0013\u00052|7m[$vS^\u0013XM\\2iC\ndW\r\u0005\u0002\u0018]%\u0011q\u0006\u0007\u0002\r\u00052|7m\u001b+p_2$\u0018\u000e\u001d\t\u0003/EJ!A\r\r\u0003\u001b\tcwnY6LK\u0016\u0004H)\u0019;b\u0011\u0015!t\u0002\"\u00016\u0003\u0019a\u0014N\\5u}Q\tQ\u0002C\u00048\u001f\t\u0007I\u0011\u0001\u001d\u0002\u000fQ+5\t\\1tgV\t\u0011\bE\u0002;\u007fyi\u0011a\u000f\u0006\u0003yu\nA\u0001\\1oO*\ta(\u0001\u0003kCZ\f\u0017B\u0001!<\u0005\u0015\u0019E.Y:t\u0011\u0019\u0011u\u0002)A\u0005s\u0005AA+R\"mCN\u001c\b\u0005\u0003\u0005E\u001f!\u0015\r\u0011\"\u0001F\u0003\u00159W/[%e+\u00051\u0005CA$K\u001b\u0005A%\"A%\u0002\u000bM\u001c\u0017\r\\1\n\u0005-C%aA%oi\"AQj\u0004E\u0001B\u0003&a)\u0001\u0004hk&LE\r\t\u0005\u0006\u001f>!\t\u0005U\u0001\u000bO\u0016$Hk\\8mi&\u0004H\u0003B)e]V\u00042A\u0015.^\u001d\t\u0019\u0006L\u0004\u0002U/6\tQK\u0003\u0002W\u0019\u00051AH]8pizJ\u0011!S\u0005\u00033\"\u000bq\u0001]1dW\u0006<W-\u0003\u0002\\9\n!A*[:u\u0015\tI\u0006\n\u0005\u0002_C:\u0011qiX\u0005\u0003A\"\u000ba\u0001\u0015:fI\u00164\u0017B\u00012d\u0005\u0019\u0019FO]5oO*\u0011\u0001\r\u0013\u0005\u0006K:\u0003\rAZ\u0001\u0006gR\f7m\u001b\t\u0003O2l\u0011\u0001\u001b\u0006\u0003S*\fA!\u001b;f[*\u00111NC\u0001\n[&tWm\u0019:bMRL!!\u001c5\u0003\u0013%#X-\\*uC\u000e\\\u0007\"B8O\u0001\u0004\u0001\u0018!B<pe2$\u0007CA9t\u001b\u0005\u0011(BA8k\u0013\t!(OA\u0003X_JdG\rC\u0003w\u001d\u0002\u0007q/A\u0003gY\u0006<7\u000f\u0005\u0002y{6\t\u0011P\u0003\u0002{w\u0006!Q\u000f^5m\u0015\ta(.\u0001\u0004dY&,g\u000e^\u0005\u0003}f\u0014A\"\u0013+p_2$\u0018\u000e\u001d$mC\u001e\u0004")
public final class BlockImprinter
{
    public static IExtendedBlockState getExtendedStateFromTE(final IExtendedBlockState state, final IBlockAccess world, final BlockPos pos, final Object te) {
        return BlockImprinter$.MODULE$.getExtendedStateFromTE(state, world, pos, te);
    }
    
    public static Option<TileImprinter> getTE(final IBlockAccess w, final BlockPos pos) {
        return BlockImprinter$.MODULE$.getTE(w, pos);
    }
    
    public static Object getTE(final World w, final BlockPos pos) {
        return BlockImprinter$.MODULE$.getTE(w, pos);
    }
    
    public static TileEntity createNewTileEntity(final World world, final int meta) {
        return BlockImprinter$.MODULE$.func_149915_a(world, meta);
    }
    
    public static void breakBlock(final World world, final BlockPos pos, final IBlockState state) {
        BlockImprinter$.MODULE$.func_180663_b(world, pos, state);
    }
    
    public static void coverChanged(final World w, final BlockPos pos, final EnumFacing side) {
        BlockImprinter$.MODULE$.coverChanged(w, pos, side);
    }
    
    public static int getWeakPower(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return BlockImprinter$.MODULE$.func_180656_a(blockState, blockAccess, pos, side);
    }
    
    public static boolean canProvidePower(final IBlockState state) {
        return BlockImprinter$.MODULE$.func_149744_f(state);
    }
    
    public static boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return BlockImprinter$.MODULE$.canRenderInLayer(state, layer);
    }
    
    public static IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockImprinter$.MODULE$.getExtendedState(state, world, pos);
    }
    
    public static List<IUnlistedProperty<?>> getUnlistedProperties() {
        return BlockImprinter$.MODULE$.getUnlistedProperties();
    }
    
    public static boolean onBlockActivated(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return BlockImprinter$.MODULE$.func_180639_a(world, pos, state, player, hand, facing, hitX, hitY, hitZ);
    }
    
    public static boolean tryFluidInteract(final World world, final BlockPos pos, final EntityPlayer player, final EnumFacing side) {
        return BlockImprinter$.MODULE$.tryFluidInteract(world, pos, player, side);
    }
    
    public static void net$bdew$lib$block$BlockTooltip$_setter_$itemBlockInstance_$eq(final ItemBlock x$1) {
        BlockImprinter$.MODULE$.net$bdew$lib$block$BlockTooltip$_setter_$itemBlockInstance_$eq(x$1);
    }
    
    public static void restoreTileEntity(final World world, final BlockPos pos, final ItemStack is, final EntityPlayer player) {
        BlockImprinter$.MODULE$.restoreTileEntity(world, pos, is, player);
    }
    
    public static ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return BlockImprinter$.MODULE$.getPickBlock(state, target, world, pos, player);
    }
    
    public static void harvestBlock(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, final ItemStack stack) {
        BlockImprinter$.MODULE$.func_180657_a(world, player, pos, state, te, stack);
    }
    
    public static boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return BlockImprinter$.MODULE$.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public static ArrayList<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        return BlockImprinter$.MODULE$.getDrops(world, pos, state, fortune);
    }
    
    public static ItemStack getSavedBlock(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        return BlockImprinter$.MODULE$.getSavedBlock(world, pos, state);
    }
    
    public static void net$bdew$lib$block$BlockKeepData$_setter_$itemBlockInstance_$eq(final ItemBlock x$1) {
        BlockImprinter$.MODULE$.net$bdew$lib$block$BlockKeepData$_setter_$itemBlockInstance_$eq(x$1);
    }
    
    public static ItemBlock itemBlockInstance() {
        return BlockImprinter$.MODULE$.itemBlockInstance();
    }
    
    public static List<String> getTooltip(final ItemStack stack, final World world, final ITooltipFlag flags) {
        return BlockImprinter$.MODULE$.getTooltip(stack, world, flags);
    }
    
    public static int guiId() {
        return BlockImprinter$.MODULE$.guiId();
    }
    
    public static Class<TileImprinter> TEClass() {
        return BlockImprinter$.MODULE$.TEClass();
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerItemModels() {
        BlockImprinter$.MODULE$.registerItemModels();
    }
    
    public static void setDefaultBlockState(final IBlockState defaultBlockState) {
        BlockImprinter$.MODULE$.setDefaultBlockState(defaultBlockState);
    }
    
    public static BlockStateContainer createBlockState() {
        return BlockImprinter$.MODULE$.func_180661_e();
    }
    
    public static List<IProperty<? extends Comparable<Comparable>>> getProperties() {
        return (List<IProperty<? extends Comparable<Comparable>>>)BlockImprinter$.MODULE$.getProperties();
    }
    
    public static void net$bdew$lib$block$BaseBlockMixin$_setter_$modId_$eq(final String s) {
        BlockImprinter$.MODULE$.net$bdew$lib$block$BaseBlockMixin$_setter_$modId_$eq(s);
    }
    
    public static String modId() {
        return BlockImprinter$.MODULE$.modId();
    }
    
    public static String name() {
        return BlockImprinter$.MODULE$.name();
    }
    
    public static boolean isStickyBlock(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.isStickyBlock(blockState);
    }
    
    public static boolean doesSideBlockChestOpening(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.doesSideBlockChestOpening(blockState, blockAccess, blockPos, enumFacing);
    }
    
    @Nullable
    public static PathNodeType getAiPathNodeType(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityLiving entityLiving) {
        return BlockImprinter$.MODULE$.getAiPathNodeType(blockState, blockAccess, blockPos, entityLiving);
    }
    
    @Deprecated
    @Nullable
    public static PathNodeType getAiPathNodeType(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.getAiPathNodeType(blockState, blockAccess, blockPos);
    }
    
    public static boolean canBeConnectedTo(final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.canBeConnectedTo(blockAccess, blockPos, enumFacing);
    }
    
    public static IBlockState getStateForPlacement(final World world, final BlockPos blockPos, final EnumFacing enumFacing, final float n, final float n2, final float n3, final int n4, final EntityLivingBase entityLivingBase, final EnumHand enumHand) {
        return BlockImprinter$.MODULE$.getStateForPlacement(world, blockPos, enumFacing, n, n2, n3, n4, entityLivingBase, enumHand);
    }
    
    public static IBlockState getStateAtViewpoint(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Vec3d vec3d) {
        return BlockImprinter$.MODULE$.getStateAtViewpoint(blockState, blockAccess, blockPos, vec3d);
    }
    
    @SideOnly(Side.CLIENT)
    public static Vec3d getFogColor(final World world, final BlockPos blockPos, final IBlockState blockState, final Entity entity, final Vec3d vec3d, final float n) {
        return BlockImprinter$.MODULE$.getFogColor(world, blockPos, blockState, entity, vec3d, n);
    }
    
    @Nullable
    public static float[] getBeaconColorMultiplier(final IBlockState blockState, final World world, final BlockPos blockPos, final BlockPos blockPos2) {
        return BlockImprinter$.MODULE$.getBeaconColorMultiplier(blockState, world, blockPos, blockPos2);
    }
    
    public static SoundType getSoundType(final IBlockState blockState, final World world, final BlockPos blockPos, final Entity entity) {
        return BlockImprinter$.MODULE$.getSoundType(blockState, world, blockPos, entity);
    }
    
    public static float getBlockLiquidHeight(final World world, final BlockPos blockPos, final IBlockState blockState, final Material material) {
        return BlockImprinter$.MODULE$.getBlockLiquidHeight(world, blockPos, blockState, material);
    }
    
    @Nullable
    public static Boolean isAABBInsideLiquid(final World world, final BlockPos blockPos, final AxisAlignedBB axisAlignedBB) {
        return BlockImprinter$.MODULE$.isAABBInsideLiquid(world, blockPos, axisAlignedBB);
    }
    
    @Nullable
    public static Boolean isAABBInsideMaterial(final World world, final BlockPos blockPos, final AxisAlignedBB axisAlignedBB, final Material material) {
        return BlockImprinter$.MODULE$.isAABBInsideMaterial(world, blockPos, axisAlignedBB, material);
    }
    
    @Nullable
    public static Boolean isEntityInsideMaterial(final IBlockAccess blockAccess, final BlockPos blockPos, final IBlockState blockState, final Entity entity, final double n, final Material material, final boolean b) {
        return BlockImprinter$.MODULE$.isEntityInsideMaterial(blockAccess, blockPos, blockState, entity, n, material, b);
    }
    
    public static boolean isToolEffective(final String s, final IBlockState blockState) {
        return BlockImprinter$.MODULE$.isToolEffective(s, blockState);
    }
    
    public static int getHarvestLevel(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.getHarvestLevel(blockState);
    }
    
    @Nullable
    public static String getHarvestTool(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.getHarvestTool(blockState);
    }
    
    public static void setHarvestLevel(final String s, final int n, final IBlockState blockState) {
        BlockImprinter$.MODULE$.setHarvestLevel(s, n, blockState);
    }
    
    public static void setHarvestLevel(final String s, final int n) {
        BlockImprinter$.MODULE$.setHarvestLevel(s, n);
    }
    
    public static boolean getWeakChanges(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.getWeakChanges(blockAccess, blockPos);
    }
    
    public static boolean shouldCheckWeakPower(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.shouldCheckWeakPower(blockState, blockAccess, blockPos, enumFacing);
    }
    
    public static void observedNeighborChange(final IBlockState blockState, final World world, final BlockPos blockPos, final Block block, final BlockPos blockPos2) {
        BlockImprinter$.MODULE$.observedNeighborChange(blockState, world, blockPos, block, blockPos2);
    }
    
    public static void onNeighborChange(final IBlockAccess blockAccess, final BlockPos blockPos, final BlockPos blockPos2) {
        BlockImprinter$.MODULE$.onNeighborChange(blockAccess, blockPos, blockPos2);
    }
    
    public static int getExpDrop(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final int n) {
        return BlockImprinter$.MODULE$.getExpDrop(blockState, blockAccess, blockPos, n);
    }
    
    public static boolean recolorBlock(final World world, final BlockPos blockPos, final EnumFacing enumFacing, final EnumDyeColor enumDyeColor) {
        return BlockImprinter$.MODULE$.recolorBlock(world, blockPos, enumFacing, enumDyeColor);
    }
    
    public static float getEnchantPowerBonus(final World world, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.getEnchantPowerBonus(world, blockPos);
    }
    
    @Nullable
    public static EnumFacing[] getValidRotations(final World world, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.getValidRotations(world, blockPos);
    }
    
    public static boolean rotateBlock(final World world, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.rotateBlock(world, blockPos, enumFacing);
    }
    
    public static boolean isBeaconBase(final IBlockAccess blockAccess, final BlockPos blockPos, final BlockPos blockPos2) {
        return BlockImprinter$.MODULE$.isBeaconBase(blockAccess, blockPos, blockPos2);
    }
    
    public static boolean canEntityDestroy(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Entity entity) {
        return BlockImprinter$.MODULE$.canEntityDestroy(blockState, blockAccess, blockPos, entity);
    }
    
    public static int getLightOpacity(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.getLightOpacity(blockState, blockAccess, blockPos);
    }
    
    public static boolean isFertile(final World world, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.isFertile(world, blockPos);
    }
    
    public static void onPlantGrow(final IBlockState blockState, final World world, final BlockPos blockPos, final BlockPos blockPos2) {
        BlockImprinter$.MODULE$.onPlantGrow(blockState, world, blockPos, blockPos2);
    }
    
    public static boolean canSustainPlant(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing, final IPlantable plantable) {
        return BlockImprinter$.MODULE$.canSustainPlant(blockState, blockAccess, blockPos, enumFacing, plantable);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean addDestroyEffects(final World world, final BlockPos blockPos, final ParticleManager particleManager) {
        return BlockImprinter$.MODULE$.addDestroyEffects(world, blockPos, particleManager);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean addHitEffects(final IBlockState blockState, final World world, final RayTraceResult rayTraceResult, final ParticleManager particleManager) {
        return BlockImprinter$.MODULE$.addHitEffects(blockState, world, rayTraceResult, particleManager);
    }
    
    public static boolean addRunningEffects(final IBlockState blockState, final World world, final BlockPos blockPos, final Entity entity) {
        return BlockImprinter$.MODULE$.addRunningEffects(blockState, world, blockPos, entity);
    }
    
    public static boolean addLandingEffects(final IBlockState blockState, final WorldServer worldServer, final BlockPos blockPos, final IBlockState blockState2, final EntityLivingBase entityLivingBase, final int n) {
        return BlockImprinter$.MODULE$.addLandingEffects(blockState, worldServer, blockPos, blockState2, entityLivingBase, n);
    }
    
    public static boolean isFoliage(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.isFoliage(blockAccess, blockPos);
    }
    
    public static boolean canPlaceTorchOnTop(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.canPlaceTorchOnTop(blockState, blockAccess, blockPos);
    }
    
    public static boolean canConnectRedstone(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.canConnectRedstone(blockState, blockAccess, blockPos, enumFacing);
    }
    
    public static void onBlockExploded(final World world, final BlockPos blockPos, final Explosion explosion) {
        BlockImprinter$.MODULE$.onBlockExploded(world, blockPos, explosion);
    }
    
    public static float getExplosionResistance(final World world, final BlockPos blockPos, final Entity entity, final Explosion explosion) {
        return BlockImprinter$.MODULE$.getExplosionResistance(world, blockPos, entity, explosion);
    }
    
    public static boolean isReplaceableOreGen(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Predicate<IBlockState> predicate) {
        return BlockImprinter$.MODULE$.isReplaceableOreGen(blockState, blockAccess, blockPos, (Predicate)predicate);
    }
    
    public static boolean isWood(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.isWood(blockAccess, blockPos);
    }
    
    public static boolean canBeReplacedByLeaves(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.canBeReplacedByLeaves(blockState, blockAccess, blockPos);
    }
    
    public static boolean isLeaves(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.isLeaves(blockState, blockAccess, blockPos);
    }
    
    public static boolean canSustainLeaves(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.canSustainLeaves(blockState, blockAccess, blockPos);
    }
    
    public static void beginLeavesDecay(final IBlockState blockState, final World world, final BlockPos blockPos) {
        BlockImprinter$.MODULE$.beginLeavesDecay(blockState, world, blockPos);
    }
    
    public static boolean isBedFoot(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.isBedFoot(blockAccess, blockPos);
    }
    
    public static EnumFacing getBedDirection(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.getBedDirection(blockState, blockAccess, blockPos);
    }
    
    public static void setBedOccupied(final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer, final boolean b) {
        BlockImprinter$.MODULE$.setBedOccupied(blockAccess, blockPos, entityPlayer, b);
    }
    
    @Nullable
    public static BlockPos getBedSpawnPosition(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return BlockImprinter$.MODULE$.getBedSpawnPosition(blockState, blockAccess, blockPos, entityPlayer);
    }
    
    public static boolean isBed(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Entity entity) {
        return BlockImprinter$.MODULE$.isBed(blockState, blockAccess, blockPos, entity);
    }
    
    public static boolean canCreatureSpawn(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityLiving.SpawnPlacementType spawnPlacementType) {
        return BlockImprinter$.MODULE$.canCreatureSpawn(blockState, blockAccess, blockPos, spawnPlacementType);
    }
    
    public static boolean canSilkHarvest(final World world, final BlockPos blockPos, final IBlockState blockState, final EntityPlayer entityPlayer) {
        return BlockImprinter$.MODULE$.canSilkHarvest(world, blockPos, blockState, entityPlayer);
    }
    
    public static void getDrops(final NonNullList<ItemStack> list, final IBlockAccess blockAccess, final BlockPos blockPos, final IBlockState blockState, final int n) {
        BlockImprinter$.MODULE$.getDrops((NonNullList)list, blockAccess, blockPos, blockState, n);
    }
    
    @Deprecated
    public static java.util.List<ItemStack> getDrops(final IBlockAccess x$1, final BlockPos x$2, final IBlockState x$3, final int x$4) {
        return BlockImprinter$.MODULE$.getDrops(x$1, x$2, x$3, x$4);
    }
    
    public static int quantityDropped(final IBlockState blockState, final int n, final Random random) {
        return BlockImprinter$.MODULE$.quantityDropped(blockState, n, random);
    }
    
    @Nullable
    public static TileEntity createTileEntity(final World world, final IBlockState blockState) {
        return BlockImprinter$.MODULE$.createTileEntity(world, blockState);
    }
    
    public static boolean hasTileEntity(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.hasTileEntity(blockState);
    }
    
    public static boolean isFireSource(final World world, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.isFireSource(world, blockPos, enumFacing);
    }
    
    public static int getFireSpreadSpeed(final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.getFireSpreadSpeed(blockAccess, blockPos, enumFacing);
    }
    
    public static boolean isFlammable(final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.isFlammable(blockAccess, blockPos, enumFacing);
    }
    
    public static int getFlammability(final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.getFlammability(blockAccess, blockPos, enumFacing);
    }
    
    public static boolean canHarvestBlock(final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return BlockImprinter$.MODULE$.canHarvestBlock(blockAccess, blockPos, entityPlayer);
    }
    
    public static boolean isAir(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.isAir(blockState, blockAccess, blockPos);
    }
    
    public static boolean isBurning(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.isBurning(blockAccess, blockPos);
    }
    
    @Deprecated
    public static boolean isSideSolid(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.isSideSolid(blockState, blockAccess, blockPos, enumFacing);
    }
    
    public static boolean doesSideBlockRendering(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.doesSideBlockRendering(blockState, blockAccess, blockPos, enumFacing);
    }
    
    public static boolean isNormalCube(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.isNormalCube(blockState, blockAccess, blockPos);
    }
    
    public static boolean isLadder(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityLivingBase entityLivingBase) {
        return BlockImprinter$.MODULE$.isLadder(blockState, blockAccess, blockPos, entityLivingBase);
    }
    
    public static int getLightValue(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.getLightValue(blockState, blockAccess, blockPos);
    }
    
    public static void setDefaultSlipperiness(final float defaultSlipperiness) {
        BlockImprinter$.MODULE$.setDefaultSlipperiness(defaultSlipperiness);
    }
    
    public static float getSlipperiness(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Entity entity) {
        return BlockImprinter$.MODULE$.getSlipperiness(blockState, blockAccess, blockPos, entity);
    }
    
    @SideOnly(Side.CLIENT)
    public static void addInformation(final ItemStack itemStack, final World world, final java.util.List<String> list, final ITooltipFlag tooltipFlag) {
        BlockImprinter$.MODULE$.func_190948_a(itemStack, world, (java.util.List)list, tooltipFlag);
    }
    
    public static String toString() {
        return BlockImprinter$.MODULE$.toString();
    }
    
    @Deprecated
    public static SoundType getSoundType() {
        return BlockImprinter$.MODULE$.func_185467_w();
    }
    
    @Deprecated
    public static Vec3d getOffset(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.func_190949_e(blockState, blockAccess, blockPos);
    }
    
    public static Block.EnumOffsetType getOffsetType() {
        return BlockImprinter$.MODULE$.func_176218_Q();
    }
    
    public static IBlockState getDefaultState() {
        return BlockImprinter$.MODULE$.func_176223_P();
    }
    
    public static BlockStateContainer getBlockState() {
        return BlockImprinter$.MODULE$.func_176194_O();
    }
    
    @Deprecated
    public static int getComparatorInputOverride(final IBlockState blockState, final World world, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.func_180641_l(blockState, world, blockPos);
    }
    
    @Deprecated
    public static boolean hasComparatorInputOverride(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_149740_M(blockState);
    }
    
    public static boolean isAssociatedBlock(final Block block) {
        return BlockImprinter$.MODULE$.func_149667_c(block);
    }
    
    public static boolean canDropFromExplosion(final Explosion explosion) {
        return BlockImprinter$.MODULE$.func_149659_a(explosion);
    }
    
    public static boolean requiresUpdates() {
        return BlockImprinter$.MODULE$.func_149698_L();
    }
    
    public static void fillWithRain(final World world, final BlockPos blockPos) {
        BlockImprinter$.MODULE$.func_176224_k(world, blockPos);
    }
    
    public static void onBlockHarvested(final World world, final BlockPos blockPos, final IBlockState blockState, final EntityPlayer entityPlayer) {
        BlockImprinter$.MODULE$.func_176208_a(world, blockPos, blockState, entityPlayer);
    }
    
    public static Block setCreativeTab(final CreativeTabs creativeTabs) {
        return BlockImprinter$.MODULE$.func_149647_a(creativeTabs);
    }
    
    public static CreativeTabs getCreativeTabToDisplayOn() {
        return BlockImprinter$.MODULE$.func_149708_J();
    }
    
    public static void getSubBlocks(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        BlockImprinter$.MODULE$.func_149666_a(creativeTabs, (NonNullList)list);
    }
    
    @Deprecated
    public static ItemStack getItem(final World world, final BlockPos blockPos, final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_185473_a(world, blockPos, blockState);
    }
    
    public static void onLanded(final World world, final Entity entity) {
        BlockImprinter$.MODULE$.func_176216_a(world, entity);
    }
    
    public static void onFallenUpon(final World world, final BlockPos blockPos, final Entity entity, final float n) {
        BlockImprinter$.MODULE$.func_180658_a(world, blockPos, entity, n);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static float getAmbientOcclusionLightValue(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_185485_f(blockState);
    }
    
    @Deprecated
    public static EnumPushReaction getMobilityFlag(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_149656_h(blockState);
    }
    
    public static boolean getEnableStats() {
        return BlockImprinter$.MODULE$.func_149652_G();
    }
    
    @Deprecated
    public static boolean eventReceived(final IBlockState blockState, final World world, final BlockPos blockPos, final int n, final int n2) {
        return BlockImprinter$.MODULE$.func_189539_a(blockState, world, blockPos, n, n2);
    }
    
    public static String getUnlocalizedName() {
        return BlockImprinter$.MODULE$.func_149739_a();
    }
    
    public static String getLocalizedName() {
        return BlockImprinter$.MODULE$.func_149732_F();
    }
    
    public static Block setUnlocalizedName(final String s) {
        return BlockImprinter$.MODULE$.func_149663_c(s);
    }
    
    public static boolean canSpawnInBlock() {
        return BlockImprinter$.MODULE$.func_181623_g();
    }
    
    public static void onBlockPlacedBy(final World world, final BlockPos blockPos, final IBlockState blockState, final EntityLivingBase entityLivingBase, final ItemStack itemStack) {
        BlockImprinter$.MODULE$.func_180633_a(world, blockPos, blockState, entityLivingBase, itemStack);
    }
    
    public static int quantityDroppedWithBonus(final int n, final Random random) {
        return BlockImprinter$.MODULE$.func_149679_a(n, random);
    }
    
    @Deprecated
    public static int getStrongPower(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.func_176211_b(blockState, blockAccess, blockPos, enumFacing);
    }
    
    public static void onEntityCollidedWithBlock(final World world, final BlockPos blockPos, final IBlockState blockState, final Entity entity) {
        BlockImprinter$.MODULE$.func_180634_a(world, blockPos, blockState, entity);
    }
    
    public static Vec3d modifyAcceleration(final World world, final BlockPos blockPos, final Entity entity, final Vec3d vec3d) {
        return BlockImprinter$.MODULE$.func_176197_a(world, blockPos, entity, vec3d);
    }
    
    public static void onBlockClicked(final World world, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        BlockImprinter$.MODULE$.func_180649_a(world, blockPos, entityPlayer);
    }
    
    @Deprecated
    public static IBlockState getStateForPlacement(final World world, final BlockPos blockPos, final EnumFacing enumFacing, final float n, final float n2, final float n3, final int n4, final EntityLivingBase entityLivingBase) {
        return BlockImprinter$.MODULE$.func_180642_a(world, blockPos, enumFacing, n, n2, n3, n4, entityLivingBase);
    }
    
    public static void onEntityWalk(final World world, final BlockPos blockPos, final Entity entity) {
        BlockImprinter$.MODULE$.func_176199_a(world, blockPos, entity);
    }
    
    public static boolean canPlaceBlockAt(final World world, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.func_176196_c(world, blockPos);
    }
    
    public static boolean canPlaceBlockOnSide(final World world, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.func_176198_a(world, blockPos, enumFacing);
    }
    
    @SideOnly(Side.CLIENT)
    public static BlockRenderLayer getBlockLayer() {
        return BlockImprinter$.MODULE$.func_180664_k();
    }
    
    public static void onBlockDestroyedByExplosion(final World world, final BlockPos blockPos, final Explosion explosion) {
        BlockImprinter$.MODULE$.func_180652_a(world, blockPos, explosion);
    }
    
    @Nullable
    @Deprecated
    public static RayTraceResult collisionRayTrace(final IBlockState blockState, final World world, final BlockPos blockPos, final Vec3d vec3d, final Vec3d vec3d2) {
        return BlockImprinter$.MODULE$.func_180636_a(blockState, world, blockPos, vec3d, vec3d2);
    }
    
    @Deprecated
    public static float getExplosionResistance(final Entity entity) {
        return BlockImprinter$.MODULE$.func_149638_a(entity);
    }
    
    public static int damageDropped(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_180651_a(blockState);
    }
    
    public static void dropXpOnBlockBreak(final World world, final BlockPos blockPos, final int n) {
        BlockImprinter$.MODULE$.func_180637_b(world, blockPos, n);
    }
    
    public static void dropBlockAsItemWithChance(final World world, final BlockPos blockPos, final IBlockState blockState, final float n, final int n2) {
        BlockImprinter$.MODULE$.func_180653_a(world, blockPos, blockState, n, n2);
    }
    
    public static void dropBlockAsItem(final World world, final BlockPos blockPos, final IBlockState blockState, final int n) {
        BlockImprinter$.MODULE$.func_176226_b(world, blockPos, blockState, n);
    }
    
    @Deprecated
    public static float getPlayerRelativeBlockHardness(final IBlockState blockState, final EntityPlayer entityPlayer, final World world, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.func_180647_a(blockState, entityPlayer, world, blockPos);
    }
    
    public static Item getItemDropped(final IBlockState blockState, final Random random, final int n) {
        return BlockImprinter$.MODULE$.func_180660_a(blockState, random, n);
    }
    
    public static int quantityDropped(final Random random) {
        return BlockImprinter$.MODULE$.func_149745_a(random);
    }
    
    public static void onBlockAdded(final World world, final BlockPos blockPos, final IBlockState blockState) {
        BlockImprinter$.MODULE$.func_176213_c(world, blockPos, blockState);
    }
    
    public static int tickRate(final World world) {
        return BlockImprinter$.MODULE$.func_149738_a(world);
    }
    
    @Deprecated
    public static void neighborChanged(final IBlockState blockState, final World world, final BlockPos blockPos, final Block block, final BlockPos blockPos2) {
        BlockImprinter$.MODULE$.func_189540_a(blockState, world, blockPos, block, blockPos2);
    }
    
    public static void onBlockDestroyedByPlayer(final World world, final BlockPos blockPos, final IBlockState blockState) {
        BlockImprinter$.MODULE$.func_176206_d(world, blockPos, blockState);
    }
    
    @SideOnly(Side.CLIENT)
    public static void randomDisplayTick(final IBlockState blockState, final World world, final BlockPos blockPos, final Random random) {
        BlockImprinter$.MODULE$.func_180655_c(blockState, world, blockPos, random);
    }
    
    public static void updateTick(final World world, final BlockPos blockPos, final IBlockState blockState, final Random random) {
        BlockImprinter$.MODULE$.func_180650_b(world, blockPos, blockState, random);
    }
    
    public static void randomTick(final World world, final BlockPos blockPos, final IBlockState blockState, final Random random) {
        BlockImprinter$.MODULE$.func_180645_a(world, blockPos, blockState, random);
    }
    
    public static boolean isCollidable() {
        return BlockImprinter$.MODULE$.func_149703_v();
    }
    
    public static boolean canCollideCheck(final IBlockState blockState, final boolean b) {
        return BlockImprinter$.MODULE$.func_176209_a(blockState, b);
    }
    
    @Deprecated
    public static boolean isOpaqueCube(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_149662_c(blockState);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static AxisAlignedBB getSelectedBoundingBox(final IBlockState blockState, final World world, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.func_180640_a(blockState, world, blockPos);
    }
    
    @Nullable
    @Deprecated
    public static AxisAlignedBB getCollisionBoundingBox(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.func_180646_a(blockState, blockAccess, blockPos);
    }
    
    @Deprecated
    public static void addCollisionBoxToList(final IBlockState blockState, final World world, final BlockPos blockPos, final AxisAlignedBB axisAlignedBB, final java.util.List<AxisAlignedBB> list, final Entity entity, final boolean b) {
        BlockImprinter$.MODULE$.func_185477_a(blockState, world, blockPos, axisAlignedBB, (java.util.List)list, entity, b);
    }
    
    @Deprecated
    public static BlockFaceShape getBlockFaceShape(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.func_193383_a(blockAccess, blockState, blockPos, enumFacing);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static boolean shouldSideBeRendered(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockImprinter$.MODULE$.func_176225_a(blockState, blockAccess, blockPos, enumFacing);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static int getPackedLightmapCoords(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.func_185484_c(blockState, blockAccess, blockPos);
    }
    
    @Deprecated
    public static AxisAlignedBB getBoundingBox(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.func_185496_a(blockState, blockAccess, blockPos);
    }
    
    @Deprecated
    public static boolean hasTileEntity() {
        return BlockImprinter$.MODULE$.func_149716_u();
    }
    
    public static boolean getTickRandomly() {
        return BlockImprinter$.MODULE$.func_149653_t();
    }
    
    public static Block setTickRandomly(final boolean b) {
        return BlockImprinter$.MODULE$.func_149675_a(b);
    }
    
    @Deprecated
    public static float getBlockHardness(final IBlockState blockState, final World world, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.func_176195_g(blockState, world, blockPos);
    }
    
    public static Block setBlockUnbreakable() {
        return BlockImprinter$.MODULE$.func_149722_s();
    }
    
    public static Block setHardness(final float n) {
        return BlockImprinter$.MODULE$.func_149711_c(n);
    }
    
    public static boolean isReplaceable(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.func_176200_f(blockAccess, blockPos);
    }
    
    @Deprecated
    public static EnumBlockRenderType getRenderType(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_149645_b(blockState);
    }
    
    public static boolean isPassable(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.func_176205_b(blockAccess, blockPos);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static boolean hasCustomBreakingProgress(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_190946_v(blockState);
    }
    
    @Deprecated
    public static boolean isFullCube(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_149686_d(blockState);
    }
    
    @Deprecated
    public static boolean causesSuffocation(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_176214_u(blockState);
    }
    
    @Deprecated
    public static boolean isNormalCube(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_149721_r(blockState);
    }
    
    @Deprecated
    public static boolean isBlockNormalCube(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_149637_q(blockState);
    }
    
    public static Block setResistance(final float n) {
        return BlockImprinter$.MODULE$.func_149752_b(n);
    }
    
    public static Block setLightLevel(final float n) {
        return BlockImprinter$.MODULE$.func_149715_a(n);
    }
    
    public static Block setLightOpacity(final int n) {
        return BlockImprinter$.MODULE$.func_149713_g(n);
    }
    
    @Deprecated
    public static IBlockState withMirror(final IBlockState blockState, final Mirror mirror) {
        return BlockImprinter$.MODULE$.func_185471_a(blockState, mirror);
    }
    
    @Deprecated
    public static IBlockState withRotation(final IBlockState blockState, final Rotation rotation) {
        return BlockImprinter$.MODULE$.func_185499_a(blockState, rotation);
    }
    
    @Deprecated
    public static IBlockState getActualState(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.func_176221_a(blockState, blockAccess, blockPos);
    }
    
    public static int getMetaFromState(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_176201_c(blockState);
    }
    
    @Deprecated
    public static IBlockState getStateFromMeta(final int n) {
        return BlockImprinter$.MODULE$.func_176203_a(n);
    }
    
    @Deprecated
    public static MapColor getMapColor(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockImprinter$.MODULE$.func_180659_g(blockState, blockAccess, blockPos);
    }
    
    @Deprecated
    public static Material getMaterial(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_149688_o(blockState);
    }
    
    @Deprecated
    public static boolean getUseNeighborBrightness(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_149710_n(blockState);
    }
    
    @Deprecated
    public static int getLightValue(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_149750_m(blockState);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static boolean isTranslucent(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_149751_l(blockState);
    }
    
    @Deprecated
    public static int getLightOpacity(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_149717_k(blockState);
    }
    
    @Deprecated
    public static boolean canEntitySpawn(final IBlockState blockState, final Entity entity) {
        return BlockImprinter$.MODULE$.func_189872_a(blockState, entity);
    }
    
    @Deprecated
    public static boolean isFullBlock(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_149730_j(blockState);
    }
    
    @Deprecated
    public static boolean isTopSolid(final IBlockState blockState) {
        return BlockImprinter$.MODULE$.func_185481_k(blockState);
    }
    
    public static Class<Block> getRegistryType() {
        return BlockImprinter$.MODULE$.getRegistryType();
    }
    
    @Nullable
    public static ResourceLocation getRegistryName() {
        return BlockImprinter$.MODULE$.getRegistryName();
    }
    
    public static IForgeRegistryEntry setRegistryName(final String s, final String s2) {
        return BlockImprinter$.MODULE$.setRegistryName(s, s2);
    }
    
    public static IForgeRegistryEntry setRegistryName(final ResourceLocation registryName) {
        return BlockImprinter$.MODULE$.setRegistryName(registryName);
    }
    
    public static IForgeRegistryEntry setRegistryName(final String registryName) {
        return BlockImprinter$.MODULE$.setRegistryName(registryName);
    }
}
