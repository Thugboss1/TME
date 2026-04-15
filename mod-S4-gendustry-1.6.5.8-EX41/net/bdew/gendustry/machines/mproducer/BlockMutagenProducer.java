// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.mproducer;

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

@ScalaSignature(bytes = "\u0006\u0001}<Q!\u0001\u0002\t\u00025\tAC\u00117pG.lU\u000f^1hK:\u0004&o\u001c3vG\u0016\u0014(BA\u0002\u0005\u0003%i\u0007O]8ek\u000e,'O\u0003\u0002\u0006\r\u0005AQ.Y2iS:,7O\u0003\u0002\b\u0011\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001\u0001\u0005\u0002\u000f\u001f5\t!AB\u0003\u0011\u0005!\u0005\u0011C\u0001\u000bCY>\u001c7.T;uC\u001e,g\u000e\u0015:pIV\u001cWM]\n\b\u001fI1\u0012eJ\u00171!\t\u0019B#D\u0001\u0005\u0013\t)BA\u0001\tCCN,W*Y2iS:,'\t\\8dWB\u0019q\u0003\b\u0010\u000e\u0003aQ!!\u0007\u000e\u0002\u000b\tdwnY6\u000b\u0005mA\u0011a\u00017jE&\u0011Q\u0004\u0007\u0002\u0006\u0011\u0006\u001cH+\u0012\t\u0003\u001d}I!\u0001\t\u0002\u0003'QKG.Z'vi\u0006<WM\u001c)s_\u0012,8-\u001a:\u0011\u0005\t*S\"A\u0012\u000b\u0005\u0011R\u0012AB2pm\u0016\u00148/\u0003\u0002'G\tq!\t\\8dW\u000e{g/\u001a:bE2,\u0007C\u0001\u0015,\u001b\u0005I#B\u0001\u0016\u0007\u0003\r9W/[\u0005\u0003Y%\u0012!C\u00117pG.<U/[,sK:\u001c\u0007.\u00192mKB\u0011qCL\u0005\u0003_a\u0011AB\u00117pG.$vn\u001c7uSB\u0004\"aF\u0019\n\u0005IB\"!\u0004\"m_\u000e\\7*Z3q\t\u0006$\u0018\rC\u00035\u001f\u0011\u0005Q'\u0001\u0004=S:LGO\u0010\u000b\u0002\u001b!9qg\u0004b\u0001\n\u0003A\u0014a\u0002+F\u00072\f7o]\u000b\u0002sA\u0019!h\u0010\u0010\u000e\u0003mR!\u0001P\u001f\u0002\t1\fgn\u001a\u0006\u0002}\u0005!!.\u0019<b\u0013\t\u00015HA\u0003DY\u0006\u001c8\u000f\u0003\u0004C\u001f\u0001\u0006I!O\u0001\t)\u0016\u001bE.Y:tA!AAi\u0004EC\u0002\u0013\u0005Q)A\u0003hk&LE-F\u0001G!\t9%*D\u0001I\u0015\u0005I\u0015!B:dC2\f\u0017BA&I\u0005\rIe\u000e\u001e\u0005\t\u001b>A\t\u0011)Q\u0005\r\u00061q-^5JI\u0002BQaT\b\u0005BA\u000b!bZ3u)>|G\u000e^5q)\u0011\tFM\\;\u0011\u0007ISVL\u0004\u0002T1:\u0011AkV\u0007\u0002+*\u0011a\u000bD\u0001\u0007yI|w\u000e\u001e \n\u0003%K!!\u0017%\u0002\u000fA\f7m[1hK&\u00111\f\u0018\u0002\u0005\u0019&\u001cHO\u0003\u0002Z\u0011B\u0011a,\u0019\b\u0003\u000f~K!\u0001\u0019%\u0002\rA\u0013X\rZ3g\u0013\t\u00117M\u0001\u0004TiJLgn\u001a\u0006\u0003A\"CQ!\u001a(A\u0002\u0019\fQa\u001d;bG.\u0004\"a\u001a7\u000e\u0003!T!!\u001b6\u0002\t%$X-\u001c\u0006\u0003W*\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u00055D'!C%uK6\u001cF/Y2l\u0011\u0015yg\n1\u0001q\u0003\u00159xN\u001d7e!\t\t8/D\u0001s\u0015\ty'.\u0003\u0002ue\n)qk\u001c:mI\")aO\u0014a\u0001o\u0006)a\r\\1hgB\u0011\u00010`\u0007\u0002s*\u0011!p_\u0001\u0005kRLGN\u0003\u0002}U\u000611\r\\5f]RL!A`=\u0003\u0019%#vn\u001c7uSB4E.Y4")
public final class BlockMutagenProducer
{
    public static IExtendedBlockState getExtendedStateFromTE(final IExtendedBlockState state, final IBlockAccess world, final BlockPos pos, final Object te) {
        return BlockMutagenProducer$.MODULE$.getExtendedStateFromTE(state, world, pos, te);
    }
    
    public static Option<TileMutagenProducer> getTE(final IBlockAccess w, final BlockPos pos) {
        return BlockMutagenProducer$.MODULE$.getTE(w, pos);
    }
    
    public static Object getTE(final World w, final BlockPos pos) {
        return BlockMutagenProducer$.MODULE$.getTE(w, pos);
    }
    
    public static TileEntity createNewTileEntity(final World world, final int meta) {
        return BlockMutagenProducer$.MODULE$.func_149915_a(world, meta);
    }
    
    public static void breakBlock(final World world, final BlockPos pos, final IBlockState state) {
        BlockMutagenProducer$.MODULE$.func_180663_b(world, pos, state);
    }
    
    public static void coverChanged(final World w, final BlockPos pos, final EnumFacing side) {
        BlockMutagenProducer$.MODULE$.coverChanged(w, pos, side);
    }
    
    public static int getWeakPower(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return BlockMutagenProducer$.MODULE$.func_180656_a(blockState, blockAccess, pos, side);
    }
    
    public static boolean canProvidePower(final IBlockState state) {
        return BlockMutagenProducer$.MODULE$.func_149744_f(state);
    }
    
    public static boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return BlockMutagenProducer$.MODULE$.canRenderInLayer(state, layer);
    }
    
    public static IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockMutagenProducer$.MODULE$.getExtendedState(state, world, pos);
    }
    
    public static List<IUnlistedProperty<?>> getUnlistedProperties() {
        return BlockMutagenProducer$.MODULE$.getUnlistedProperties();
    }
    
    public static boolean onBlockActivated(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return BlockMutagenProducer$.MODULE$.func_180639_a(world, pos, state, player, hand, facing, hitX, hitY, hitZ);
    }
    
    public static boolean tryFluidInteract(final World world, final BlockPos pos, final EntityPlayer player, final EnumFacing side) {
        return BlockMutagenProducer$.MODULE$.tryFluidInteract(world, pos, player, side);
    }
    
    public static void net$bdew$lib$block$BlockTooltip$_setter_$itemBlockInstance_$eq(final ItemBlock x$1) {
        BlockMutagenProducer$.MODULE$.net$bdew$lib$block$BlockTooltip$_setter_$itemBlockInstance_$eq(x$1);
    }
    
    public static void restoreTileEntity(final World world, final BlockPos pos, final ItemStack is, final EntityPlayer player) {
        BlockMutagenProducer$.MODULE$.restoreTileEntity(world, pos, is, player);
    }
    
    public static ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return BlockMutagenProducer$.MODULE$.getPickBlock(state, target, world, pos, player);
    }
    
    public static void harvestBlock(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, final ItemStack stack) {
        BlockMutagenProducer$.MODULE$.func_180657_a(world, player, pos, state, te, stack);
    }
    
    public static boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return BlockMutagenProducer$.MODULE$.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public static ArrayList<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        return BlockMutagenProducer$.MODULE$.getDrops(world, pos, state, fortune);
    }
    
    public static ItemStack getSavedBlock(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        return BlockMutagenProducer$.MODULE$.getSavedBlock(world, pos, state);
    }
    
    public static void net$bdew$lib$block$BlockKeepData$_setter_$itemBlockInstance_$eq(final ItemBlock x$1) {
        BlockMutagenProducer$.MODULE$.net$bdew$lib$block$BlockKeepData$_setter_$itemBlockInstance_$eq(x$1);
    }
    
    public static ItemBlock itemBlockInstance() {
        return BlockMutagenProducer$.MODULE$.itemBlockInstance();
    }
    
    public static List<String> getTooltip(final ItemStack stack, final World world, final ITooltipFlag flags) {
        return BlockMutagenProducer$.MODULE$.getTooltip(stack, world, flags);
    }
    
    public static int guiId() {
        return BlockMutagenProducer$.MODULE$.guiId();
    }
    
    public static Class<TileMutagenProducer> TEClass() {
        return BlockMutagenProducer$.MODULE$.TEClass();
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerItemModels() {
        BlockMutagenProducer$.MODULE$.registerItemModels();
    }
    
    public static void setDefaultBlockState(final IBlockState defaultBlockState) {
        BlockMutagenProducer$.MODULE$.setDefaultBlockState(defaultBlockState);
    }
    
    public static BlockStateContainer createBlockState() {
        return BlockMutagenProducer$.MODULE$.func_180661_e();
    }
    
    public static List<IProperty<? extends Comparable<Comparable>>> getProperties() {
        return (List<IProperty<? extends Comparable<Comparable>>>)BlockMutagenProducer$.MODULE$.getProperties();
    }
    
    public static void net$bdew$lib$block$BaseBlockMixin$_setter_$modId_$eq(final String s) {
        BlockMutagenProducer$.MODULE$.net$bdew$lib$block$BaseBlockMixin$_setter_$modId_$eq(s);
    }
    
    public static String modId() {
        return BlockMutagenProducer$.MODULE$.modId();
    }
    
    public static String name() {
        return BlockMutagenProducer$.MODULE$.name();
    }
    
    public static boolean isStickyBlock(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.isStickyBlock(blockState);
    }
    
    public static boolean doesSideBlockChestOpening(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.doesSideBlockChestOpening(blockState, blockAccess, blockPos, enumFacing);
    }
    
    @Nullable
    public static PathNodeType getAiPathNodeType(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityLiving entityLiving) {
        return BlockMutagenProducer$.MODULE$.getAiPathNodeType(blockState, blockAccess, blockPos, entityLiving);
    }
    
    @Deprecated
    @Nullable
    public static PathNodeType getAiPathNodeType(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.getAiPathNodeType(blockState, blockAccess, blockPos);
    }
    
    public static boolean canBeConnectedTo(final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.canBeConnectedTo(blockAccess, blockPos, enumFacing);
    }
    
    public static IBlockState getStateForPlacement(final World world, final BlockPos blockPos, final EnumFacing enumFacing, final float n, final float n2, final float n3, final int n4, final EntityLivingBase entityLivingBase, final EnumHand enumHand) {
        return BlockMutagenProducer$.MODULE$.getStateForPlacement(world, blockPos, enumFacing, n, n2, n3, n4, entityLivingBase, enumHand);
    }
    
    public static IBlockState getStateAtViewpoint(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Vec3d vec3d) {
        return BlockMutagenProducer$.MODULE$.getStateAtViewpoint(blockState, blockAccess, blockPos, vec3d);
    }
    
    @SideOnly(Side.CLIENT)
    public static Vec3d getFogColor(final World world, final BlockPos blockPos, final IBlockState blockState, final Entity entity, final Vec3d vec3d, final float n) {
        return BlockMutagenProducer$.MODULE$.getFogColor(world, blockPos, blockState, entity, vec3d, n);
    }
    
    @Nullable
    public static float[] getBeaconColorMultiplier(final IBlockState blockState, final World world, final BlockPos blockPos, final BlockPos blockPos2) {
        return BlockMutagenProducer$.MODULE$.getBeaconColorMultiplier(blockState, world, blockPos, blockPos2);
    }
    
    public static SoundType getSoundType(final IBlockState blockState, final World world, final BlockPos blockPos, final Entity entity) {
        return BlockMutagenProducer$.MODULE$.getSoundType(blockState, world, blockPos, entity);
    }
    
    public static float getBlockLiquidHeight(final World world, final BlockPos blockPos, final IBlockState blockState, final Material material) {
        return BlockMutagenProducer$.MODULE$.getBlockLiquidHeight(world, blockPos, blockState, material);
    }
    
    @Nullable
    public static Boolean isAABBInsideLiquid(final World world, final BlockPos blockPos, final AxisAlignedBB axisAlignedBB) {
        return BlockMutagenProducer$.MODULE$.isAABBInsideLiquid(world, blockPos, axisAlignedBB);
    }
    
    @Nullable
    public static Boolean isAABBInsideMaterial(final World world, final BlockPos blockPos, final AxisAlignedBB axisAlignedBB, final Material material) {
        return BlockMutagenProducer$.MODULE$.isAABBInsideMaterial(world, blockPos, axisAlignedBB, material);
    }
    
    @Nullable
    public static Boolean isEntityInsideMaterial(final IBlockAccess blockAccess, final BlockPos blockPos, final IBlockState blockState, final Entity entity, final double n, final Material material, final boolean b) {
        return BlockMutagenProducer$.MODULE$.isEntityInsideMaterial(blockAccess, blockPos, blockState, entity, n, material, b);
    }
    
    public static boolean isToolEffective(final String s, final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.isToolEffective(s, blockState);
    }
    
    public static int getHarvestLevel(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.getHarvestLevel(blockState);
    }
    
    @Nullable
    public static String getHarvestTool(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.getHarvestTool(blockState);
    }
    
    public static void setHarvestLevel(final String s, final int n, final IBlockState blockState) {
        BlockMutagenProducer$.MODULE$.setHarvestLevel(s, n, blockState);
    }
    
    public static void setHarvestLevel(final String s, final int n) {
        BlockMutagenProducer$.MODULE$.setHarvestLevel(s, n);
    }
    
    public static boolean getWeakChanges(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.getWeakChanges(blockAccess, blockPos);
    }
    
    public static boolean shouldCheckWeakPower(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.shouldCheckWeakPower(blockState, blockAccess, blockPos, enumFacing);
    }
    
    public static void observedNeighborChange(final IBlockState blockState, final World world, final BlockPos blockPos, final Block block, final BlockPos blockPos2) {
        BlockMutagenProducer$.MODULE$.observedNeighborChange(blockState, world, blockPos, block, blockPos2);
    }
    
    public static void onNeighborChange(final IBlockAccess blockAccess, final BlockPos blockPos, final BlockPos blockPos2) {
        BlockMutagenProducer$.MODULE$.onNeighborChange(blockAccess, blockPos, blockPos2);
    }
    
    public static int getExpDrop(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final int n) {
        return BlockMutagenProducer$.MODULE$.getExpDrop(blockState, blockAccess, blockPos, n);
    }
    
    public static boolean recolorBlock(final World world, final BlockPos blockPos, final EnumFacing enumFacing, final EnumDyeColor enumDyeColor) {
        return BlockMutagenProducer$.MODULE$.recolorBlock(world, blockPos, enumFacing, enumDyeColor);
    }
    
    public static float getEnchantPowerBonus(final World world, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.getEnchantPowerBonus(world, blockPos);
    }
    
    @Nullable
    public static EnumFacing[] getValidRotations(final World world, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.getValidRotations(world, blockPos);
    }
    
    public static boolean rotateBlock(final World world, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.rotateBlock(world, blockPos, enumFacing);
    }
    
    public static boolean isBeaconBase(final IBlockAccess blockAccess, final BlockPos blockPos, final BlockPos blockPos2) {
        return BlockMutagenProducer$.MODULE$.isBeaconBase(blockAccess, blockPos, blockPos2);
    }
    
    public static boolean canEntityDestroy(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Entity entity) {
        return BlockMutagenProducer$.MODULE$.canEntityDestroy(blockState, blockAccess, blockPos, entity);
    }
    
    public static int getLightOpacity(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.getLightOpacity(blockState, blockAccess, blockPos);
    }
    
    public static boolean isFertile(final World world, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.isFertile(world, blockPos);
    }
    
    public static void onPlantGrow(final IBlockState blockState, final World world, final BlockPos blockPos, final BlockPos blockPos2) {
        BlockMutagenProducer$.MODULE$.onPlantGrow(blockState, world, blockPos, blockPos2);
    }
    
    public static boolean canSustainPlant(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing, final IPlantable plantable) {
        return BlockMutagenProducer$.MODULE$.canSustainPlant(blockState, blockAccess, blockPos, enumFacing, plantable);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean addDestroyEffects(final World world, final BlockPos blockPos, final ParticleManager particleManager) {
        return BlockMutagenProducer$.MODULE$.addDestroyEffects(world, blockPos, particleManager);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean addHitEffects(final IBlockState blockState, final World world, final RayTraceResult rayTraceResult, final ParticleManager particleManager) {
        return BlockMutagenProducer$.MODULE$.addHitEffects(blockState, world, rayTraceResult, particleManager);
    }
    
    public static boolean addRunningEffects(final IBlockState blockState, final World world, final BlockPos blockPos, final Entity entity) {
        return BlockMutagenProducer$.MODULE$.addRunningEffects(blockState, world, blockPos, entity);
    }
    
    public static boolean addLandingEffects(final IBlockState blockState, final WorldServer worldServer, final BlockPos blockPos, final IBlockState blockState2, final EntityLivingBase entityLivingBase, final int n) {
        return BlockMutagenProducer$.MODULE$.addLandingEffects(blockState, worldServer, blockPos, blockState2, entityLivingBase, n);
    }
    
    public static boolean isFoliage(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.isFoliage(blockAccess, blockPos);
    }
    
    public static boolean canPlaceTorchOnTop(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.canPlaceTorchOnTop(blockState, blockAccess, blockPos);
    }
    
    public static boolean canConnectRedstone(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.canConnectRedstone(blockState, blockAccess, blockPos, enumFacing);
    }
    
    public static void onBlockExploded(final World world, final BlockPos blockPos, final Explosion explosion) {
        BlockMutagenProducer$.MODULE$.onBlockExploded(world, blockPos, explosion);
    }
    
    public static float getExplosionResistance(final World world, final BlockPos blockPos, final Entity entity, final Explosion explosion) {
        return BlockMutagenProducer$.MODULE$.getExplosionResistance(world, blockPos, entity, explosion);
    }
    
    public static boolean isReplaceableOreGen(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Predicate<IBlockState> predicate) {
        return BlockMutagenProducer$.MODULE$.isReplaceableOreGen(blockState, blockAccess, blockPos, (Predicate)predicate);
    }
    
    public static boolean isWood(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.isWood(blockAccess, blockPos);
    }
    
    public static boolean canBeReplacedByLeaves(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.canBeReplacedByLeaves(blockState, blockAccess, blockPos);
    }
    
    public static boolean isLeaves(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.isLeaves(blockState, blockAccess, blockPos);
    }
    
    public static boolean canSustainLeaves(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.canSustainLeaves(blockState, blockAccess, blockPos);
    }
    
    public static void beginLeavesDecay(final IBlockState blockState, final World world, final BlockPos blockPos) {
        BlockMutagenProducer$.MODULE$.beginLeavesDecay(blockState, world, blockPos);
    }
    
    public static boolean isBedFoot(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.isBedFoot(blockAccess, blockPos);
    }
    
    public static EnumFacing getBedDirection(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.getBedDirection(blockState, blockAccess, blockPos);
    }
    
    public static void setBedOccupied(final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer, final boolean b) {
        BlockMutagenProducer$.MODULE$.setBedOccupied(blockAccess, blockPos, entityPlayer, b);
    }
    
    @Nullable
    public static BlockPos getBedSpawnPosition(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return BlockMutagenProducer$.MODULE$.getBedSpawnPosition(blockState, blockAccess, blockPos, entityPlayer);
    }
    
    public static boolean isBed(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Entity entity) {
        return BlockMutagenProducer$.MODULE$.isBed(blockState, blockAccess, blockPos, entity);
    }
    
    public static boolean canCreatureSpawn(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityLiving.SpawnPlacementType spawnPlacementType) {
        return BlockMutagenProducer$.MODULE$.canCreatureSpawn(blockState, blockAccess, blockPos, spawnPlacementType);
    }
    
    public static boolean canSilkHarvest(final World world, final BlockPos blockPos, final IBlockState blockState, final EntityPlayer entityPlayer) {
        return BlockMutagenProducer$.MODULE$.canSilkHarvest(world, blockPos, blockState, entityPlayer);
    }
    
    public static void getDrops(final NonNullList<ItemStack> list, final IBlockAccess blockAccess, final BlockPos blockPos, final IBlockState blockState, final int n) {
        BlockMutagenProducer$.MODULE$.getDrops((NonNullList)list, blockAccess, blockPos, blockState, n);
    }
    
    @Deprecated
    public static java.util.List<ItemStack> getDrops(final IBlockAccess x$1, final BlockPos x$2, final IBlockState x$3, final int x$4) {
        return BlockMutagenProducer$.MODULE$.getDrops(x$1, x$2, x$3, x$4);
    }
    
    public static int quantityDropped(final IBlockState blockState, final int n, final Random random) {
        return BlockMutagenProducer$.MODULE$.quantityDropped(blockState, n, random);
    }
    
    @Nullable
    public static TileEntity createTileEntity(final World world, final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.createTileEntity(world, blockState);
    }
    
    public static boolean hasTileEntity(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.hasTileEntity(blockState);
    }
    
    public static boolean isFireSource(final World world, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.isFireSource(world, blockPos, enumFacing);
    }
    
    public static int getFireSpreadSpeed(final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.getFireSpreadSpeed(blockAccess, blockPos, enumFacing);
    }
    
    public static boolean isFlammable(final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.isFlammable(blockAccess, blockPos, enumFacing);
    }
    
    public static int getFlammability(final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.getFlammability(blockAccess, blockPos, enumFacing);
    }
    
    public static boolean canHarvestBlock(final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return BlockMutagenProducer$.MODULE$.canHarvestBlock(blockAccess, blockPos, entityPlayer);
    }
    
    public static boolean isAir(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.isAir(blockState, blockAccess, blockPos);
    }
    
    public static boolean isBurning(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.isBurning(blockAccess, blockPos);
    }
    
    @Deprecated
    public static boolean isSideSolid(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.isSideSolid(blockState, blockAccess, blockPos, enumFacing);
    }
    
    public static boolean doesSideBlockRendering(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.doesSideBlockRendering(blockState, blockAccess, blockPos, enumFacing);
    }
    
    public static boolean isNormalCube(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.isNormalCube(blockState, blockAccess, blockPos);
    }
    
    public static boolean isLadder(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityLivingBase entityLivingBase) {
        return BlockMutagenProducer$.MODULE$.isLadder(blockState, blockAccess, blockPos, entityLivingBase);
    }
    
    public static int getLightValue(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.getLightValue(blockState, blockAccess, blockPos);
    }
    
    public static void setDefaultSlipperiness(final float defaultSlipperiness) {
        BlockMutagenProducer$.MODULE$.setDefaultSlipperiness(defaultSlipperiness);
    }
    
    public static float getSlipperiness(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Entity entity) {
        return BlockMutagenProducer$.MODULE$.getSlipperiness(blockState, blockAccess, blockPos, entity);
    }
    
    @SideOnly(Side.CLIENT)
    public static void addInformation(final ItemStack itemStack, final World world, final java.util.List<String> list, final ITooltipFlag tooltipFlag) {
        BlockMutagenProducer$.MODULE$.func_190948_a(itemStack, world, (java.util.List)list, tooltipFlag);
    }
    
    public static String toString() {
        return BlockMutagenProducer$.MODULE$.toString();
    }
    
    @Deprecated
    public static SoundType getSoundType() {
        return BlockMutagenProducer$.MODULE$.func_185467_w();
    }
    
    @Deprecated
    public static Vec3d getOffset(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.func_190949_e(blockState, blockAccess, blockPos);
    }
    
    public static Block.EnumOffsetType getOffsetType() {
        return BlockMutagenProducer$.MODULE$.func_176218_Q();
    }
    
    public static IBlockState getDefaultState() {
        return BlockMutagenProducer$.MODULE$.func_176223_P();
    }
    
    public static BlockStateContainer getBlockState() {
        return BlockMutagenProducer$.MODULE$.func_176194_O();
    }
    
    @Deprecated
    public static int getComparatorInputOverride(final IBlockState blockState, final World world, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.func_180641_l(blockState, world, blockPos);
    }
    
    @Deprecated
    public static boolean hasComparatorInputOverride(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_149740_M(blockState);
    }
    
    public static boolean isAssociatedBlock(final Block block) {
        return BlockMutagenProducer$.MODULE$.func_149667_c(block);
    }
    
    public static boolean canDropFromExplosion(final Explosion explosion) {
        return BlockMutagenProducer$.MODULE$.func_149659_a(explosion);
    }
    
    public static boolean requiresUpdates() {
        return BlockMutagenProducer$.MODULE$.func_149698_L();
    }
    
    public static void fillWithRain(final World world, final BlockPos blockPos) {
        BlockMutagenProducer$.MODULE$.func_176224_k(world, blockPos);
    }
    
    public static void onBlockHarvested(final World world, final BlockPos blockPos, final IBlockState blockState, final EntityPlayer entityPlayer) {
        BlockMutagenProducer$.MODULE$.func_176208_a(world, blockPos, blockState, entityPlayer);
    }
    
    public static Block setCreativeTab(final CreativeTabs creativeTabs) {
        return BlockMutagenProducer$.MODULE$.func_149647_a(creativeTabs);
    }
    
    public static CreativeTabs getCreativeTabToDisplayOn() {
        return BlockMutagenProducer$.MODULE$.func_149708_J();
    }
    
    public static void getSubBlocks(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        BlockMutagenProducer$.MODULE$.func_149666_a(creativeTabs, (NonNullList)list);
    }
    
    @Deprecated
    public static ItemStack getItem(final World world, final BlockPos blockPos, final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_185473_a(world, blockPos, blockState);
    }
    
    public static void onLanded(final World world, final Entity entity) {
        BlockMutagenProducer$.MODULE$.func_176216_a(world, entity);
    }
    
    public static void onFallenUpon(final World world, final BlockPos blockPos, final Entity entity, final float n) {
        BlockMutagenProducer$.MODULE$.func_180658_a(world, blockPos, entity, n);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static float getAmbientOcclusionLightValue(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_185485_f(blockState);
    }
    
    @Deprecated
    public static EnumPushReaction getMobilityFlag(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_149656_h(blockState);
    }
    
    public static boolean getEnableStats() {
        return BlockMutagenProducer$.MODULE$.func_149652_G();
    }
    
    @Deprecated
    public static boolean eventReceived(final IBlockState blockState, final World world, final BlockPos blockPos, final int n, final int n2) {
        return BlockMutagenProducer$.MODULE$.func_189539_a(blockState, world, blockPos, n, n2);
    }
    
    public static String getUnlocalizedName() {
        return BlockMutagenProducer$.MODULE$.func_149739_a();
    }
    
    public static String getLocalizedName() {
        return BlockMutagenProducer$.MODULE$.func_149732_F();
    }
    
    public static Block setUnlocalizedName(final String s) {
        return BlockMutagenProducer$.MODULE$.func_149663_c(s);
    }
    
    public static boolean canSpawnInBlock() {
        return BlockMutagenProducer$.MODULE$.func_181623_g();
    }
    
    public static void onBlockPlacedBy(final World world, final BlockPos blockPos, final IBlockState blockState, final EntityLivingBase entityLivingBase, final ItemStack itemStack) {
        BlockMutagenProducer$.MODULE$.func_180633_a(world, blockPos, blockState, entityLivingBase, itemStack);
    }
    
    public static int quantityDroppedWithBonus(final int n, final Random random) {
        return BlockMutagenProducer$.MODULE$.func_149679_a(n, random);
    }
    
    @Deprecated
    public static int getStrongPower(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.func_176211_b(blockState, blockAccess, blockPos, enumFacing);
    }
    
    public static void onEntityCollidedWithBlock(final World world, final BlockPos blockPos, final IBlockState blockState, final Entity entity) {
        BlockMutagenProducer$.MODULE$.func_180634_a(world, blockPos, blockState, entity);
    }
    
    public static Vec3d modifyAcceleration(final World world, final BlockPos blockPos, final Entity entity, final Vec3d vec3d) {
        return BlockMutagenProducer$.MODULE$.func_176197_a(world, blockPos, entity, vec3d);
    }
    
    public static void onBlockClicked(final World world, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        BlockMutagenProducer$.MODULE$.func_180649_a(world, blockPos, entityPlayer);
    }
    
    @Deprecated
    public static IBlockState getStateForPlacement(final World world, final BlockPos blockPos, final EnumFacing enumFacing, final float n, final float n2, final float n3, final int n4, final EntityLivingBase entityLivingBase) {
        return BlockMutagenProducer$.MODULE$.func_180642_a(world, blockPos, enumFacing, n, n2, n3, n4, entityLivingBase);
    }
    
    public static void onEntityWalk(final World world, final BlockPos blockPos, final Entity entity) {
        BlockMutagenProducer$.MODULE$.func_176199_a(world, blockPos, entity);
    }
    
    public static boolean canPlaceBlockAt(final World world, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.func_176196_c(world, blockPos);
    }
    
    public static boolean canPlaceBlockOnSide(final World world, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.func_176198_a(world, blockPos, enumFacing);
    }
    
    @SideOnly(Side.CLIENT)
    public static BlockRenderLayer getBlockLayer() {
        return BlockMutagenProducer$.MODULE$.func_180664_k();
    }
    
    public static void onBlockDestroyedByExplosion(final World world, final BlockPos blockPos, final Explosion explosion) {
        BlockMutagenProducer$.MODULE$.func_180652_a(world, blockPos, explosion);
    }
    
    @Nullable
    @Deprecated
    public static RayTraceResult collisionRayTrace(final IBlockState blockState, final World world, final BlockPos blockPos, final Vec3d vec3d, final Vec3d vec3d2) {
        return BlockMutagenProducer$.MODULE$.func_180636_a(blockState, world, blockPos, vec3d, vec3d2);
    }
    
    @Deprecated
    public static float getExplosionResistance(final Entity entity) {
        return BlockMutagenProducer$.MODULE$.func_149638_a(entity);
    }
    
    public static int damageDropped(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_180651_a(blockState);
    }
    
    public static void dropXpOnBlockBreak(final World world, final BlockPos blockPos, final int n) {
        BlockMutagenProducer$.MODULE$.func_180637_b(world, blockPos, n);
    }
    
    public static void dropBlockAsItemWithChance(final World world, final BlockPos blockPos, final IBlockState blockState, final float n, final int n2) {
        BlockMutagenProducer$.MODULE$.func_180653_a(world, blockPos, blockState, n, n2);
    }
    
    public static void dropBlockAsItem(final World world, final BlockPos blockPos, final IBlockState blockState, final int n) {
        BlockMutagenProducer$.MODULE$.func_176226_b(world, blockPos, blockState, n);
    }
    
    @Deprecated
    public static float getPlayerRelativeBlockHardness(final IBlockState blockState, final EntityPlayer entityPlayer, final World world, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.func_180647_a(blockState, entityPlayer, world, blockPos);
    }
    
    public static Item getItemDropped(final IBlockState blockState, final Random random, final int n) {
        return BlockMutagenProducer$.MODULE$.func_180660_a(blockState, random, n);
    }
    
    public static int quantityDropped(final Random random) {
        return BlockMutagenProducer$.MODULE$.func_149745_a(random);
    }
    
    public static void onBlockAdded(final World world, final BlockPos blockPos, final IBlockState blockState) {
        BlockMutagenProducer$.MODULE$.func_176213_c(world, blockPos, blockState);
    }
    
    public static int tickRate(final World world) {
        return BlockMutagenProducer$.MODULE$.func_149738_a(world);
    }
    
    @Deprecated
    public static void neighborChanged(final IBlockState blockState, final World world, final BlockPos blockPos, final Block block, final BlockPos blockPos2) {
        BlockMutagenProducer$.MODULE$.func_189540_a(blockState, world, blockPos, block, blockPos2);
    }
    
    public static void onBlockDestroyedByPlayer(final World world, final BlockPos blockPos, final IBlockState blockState) {
        BlockMutagenProducer$.MODULE$.func_176206_d(world, blockPos, blockState);
    }
    
    @SideOnly(Side.CLIENT)
    public static void randomDisplayTick(final IBlockState blockState, final World world, final BlockPos blockPos, final Random random) {
        BlockMutagenProducer$.MODULE$.func_180655_c(blockState, world, blockPos, random);
    }
    
    public static void updateTick(final World world, final BlockPos blockPos, final IBlockState blockState, final Random random) {
        BlockMutagenProducer$.MODULE$.func_180650_b(world, blockPos, blockState, random);
    }
    
    public static void randomTick(final World world, final BlockPos blockPos, final IBlockState blockState, final Random random) {
        BlockMutagenProducer$.MODULE$.func_180645_a(world, blockPos, blockState, random);
    }
    
    public static boolean isCollidable() {
        return BlockMutagenProducer$.MODULE$.func_149703_v();
    }
    
    public static boolean canCollideCheck(final IBlockState blockState, final boolean b) {
        return BlockMutagenProducer$.MODULE$.func_176209_a(blockState, b);
    }
    
    @Deprecated
    public static boolean isOpaqueCube(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_149662_c(blockState);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static AxisAlignedBB getSelectedBoundingBox(final IBlockState blockState, final World world, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.func_180640_a(blockState, world, blockPos);
    }
    
    @Nullable
    @Deprecated
    public static AxisAlignedBB getCollisionBoundingBox(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.func_180646_a(blockState, blockAccess, blockPos);
    }
    
    @Deprecated
    public static void addCollisionBoxToList(final IBlockState blockState, final World world, final BlockPos blockPos, final AxisAlignedBB axisAlignedBB, final java.util.List<AxisAlignedBB> list, final Entity entity, final boolean b) {
        BlockMutagenProducer$.MODULE$.func_185477_a(blockState, world, blockPos, axisAlignedBB, (java.util.List)list, entity, b);
    }
    
    @Deprecated
    public static BlockFaceShape getBlockFaceShape(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.func_193383_a(blockAccess, blockState, blockPos, enumFacing);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static boolean shouldSideBeRendered(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockMutagenProducer$.MODULE$.func_176225_a(blockState, blockAccess, blockPos, enumFacing);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static int getPackedLightmapCoords(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.func_185484_c(blockState, blockAccess, blockPos);
    }
    
    @Deprecated
    public static AxisAlignedBB getBoundingBox(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.func_185496_a(blockState, blockAccess, blockPos);
    }
    
    @Deprecated
    public static boolean hasTileEntity() {
        return BlockMutagenProducer$.MODULE$.func_149716_u();
    }
    
    public static boolean getTickRandomly() {
        return BlockMutagenProducer$.MODULE$.func_149653_t();
    }
    
    public static Block setTickRandomly(final boolean b) {
        return BlockMutagenProducer$.MODULE$.func_149675_a(b);
    }
    
    @Deprecated
    public static float getBlockHardness(final IBlockState blockState, final World world, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.func_176195_g(blockState, world, blockPos);
    }
    
    public static Block setBlockUnbreakable() {
        return BlockMutagenProducer$.MODULE$.func_149722_s();
    }
    
    public static Block setHardness(final float n) {
        return BlockMutagenProducer$.MODULE$.func_149711_c(n);
    }
    
    public static boolean isReplaceable(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.func_176200_f(blockAccess, blockPos);
    }
    
    @Deprecated
    public static EnumBlockRenderType getRenderType(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_149645_b(blockState);
    }
    
    public static boolean isPassable(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.func_176205_b(blockAccess, blockPos);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static boolean hasCustomBreakingProgress(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_190946_v(blockState);
    }
    
    @Deprecated
    public static boolean isFullCube(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_149686_d(blockState);
    }
    
    @Deprecated
    public static boolean causesSuffocation(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_176214_u(blockState);
    }
    
    @Deprecated
    public static boolean isNormalCube(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_149721_r(blockState);
    }
    
    @Deprecated
    public static boolean isBlockNormalCube(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_149637_q(blockState);
    }
    
    public static Block setResistance(final float n) {
        return BlockMutagenProducer$.MODULE$.func_149752_b(n);
    }
    
    public static Block setLightLevel(final float n) {
        return BlockMutagenProducer$.MODULE$.func_149715_a(n);
    }
    
    public static Block setLightOpacity(final int n) {
        return BlockMutagenProducer$.MODULE$.func_149713_g(n);
    }
    
    @Deprecated
    public static IBlockState withMirror(final IBlockState blockState, final Mirror mirror) {
        return BlockMutagenProducer$.MODULE$.func_185471_a(blockState, mirror);
    }
    
    @Deprecated
    public static IBlockState withRotation(final IBlockState blockState, final Rotation rotation) {
        return BlockMutagenProducer$.MODULE$.func_185499_a(blockState, rotation);
    }
    
    @Deprecated
    public static IBlockState getActualState(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.func_176221_a(blockState, blockAccess, blockPos);
    }
    
    public static int getMetaFromState(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_176201_c(blockState);
    }
    
    @Deprecated
    public static IBlockState getStateFromMeta(final int n) {
        return BlockMutagenProducer$.MODULE$.func_176203_a(n);
    }
    
    @Deprecated
    public static MapColor getMapColor(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockMutagenProducer$.MODULE$.func_180659_g(blockState, blockAccess, blockPos);
    }
    
    @Deprecated
    public static Material getMaterial(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_149688_o(blockState);
    }
    
    @Deprecated
    public static boolean getUseNeighborBrightness(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_149710_n(blockState);
    }
    
    @Deprecated
    public static int getLightValue(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_149750_m(blockState);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static boolean isTranslucent(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_149751_l(blockState);
    }
    
    @Deprecated
    public static int getLightOpacity(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_149717_k(blockState);
    }
    
    @Deprecated
    public static boolean canEntitySpawn(final IBlockState blockState, final Entity entity) {
        return BlockMutagenProducer$.MODULE$.func_189872_a(blockState, entity);
    }
    
    @Deprecated
    public static boolean isFullBlock(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_149730_j(blockState);
    }
    
    @Deprecated
    public static boolean isTopSolid(final IBlockState blockState) {
        return BlockMutagenProducer$.MODULE$.func_185481_k(blockState);
    }
    
    public static Class<Block> getRegistryType() {
        return BlockMutagenProducer$.MODULE$.getRegistryType();
    }
    
    @Nullable
    public static ResourceLocation getRegistryName() {
        return BlockMutagenProducer$.MODULE$.getRegistryName();
    }
    
    public static IForgeRegistryEntry setRegistryName(final String s, final String s2) {
        return BlockMutagenProducer$.MODULE$.setRegistryName(s, s2);
    }
    
    public static IForgeRegistryEntry setRegistryName(final ResourceLocation registryName) {
        return BlockMutagenProducer$.MODULE$.setRegistryName(registryName);
    }
    
    public static IForgeRegistryEntry setRegistryName(final String registryName) {
        return BlockMutagenProducer$.MODULE$.setRegistryName(registryName);
    }
}
