// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.apiary;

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
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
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

@ScalaSignature(bytes = "\u0006\u0001\u0005Et!B\u0001\u0003\u0011\u0003i\u0011a\u0003\"m_\u000e\\\u0017\t]5befT!a\u0001\u0003\u0002\r\u0005\u0004\u0018.\u0019:z\u0015\t)a!\u0001\u0005nC\u000eD\u0017N\\3t\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001!\tqq\"D\u0001\u0003\r\u0015\u0001\"\u0001#\u0001\u0012\u0005-\u0011En\\2l\u0003BL\u0017M]=\u0014\u000f=\u0011\"\u0004\t\u0014-_A\u00111\u0003G\u0007\u0002))\u0011QCF\u0001\u0006E2|7m\u001b\u0006\u0003/!\t1\u0001\\5c\u0013\tIBCA\u0005CCN,'\t\\8dWB\u00191cG\u000f\n\u0005q!\"!\u0002%bgR+\u0005C\u0001\b\u001f\u0013\ty\"A\u0001\u0006US2,\u0017\t]5bef\u0004\"!\t\u0013\u000e\u0003\tR!a\t\f\u0002\r\r|g/\u001a:t\u0013\t)#E\u0001\bCY>\u001c7nQ8wKJ\f'\r\\3\u0011\u0005\u001dRS\"\u0001\u0015\u000b\u0005%2\u0011aA4vS&\u00111\u0006\u000b\u0002\u0013\u00052|7m[$vS^\u0013XM\\2iC\ndW\r\u0005\u0002\u0014[%\u0011a\u0006\u0006\u0002\r\u00052|7m\u001b+p_2$\u0018\u000e\u001d\t\u0003'AJ!!\r\u000b\u0003\u001b\tcwnY6LK\u0016\u0004H)\u0019;b\u0011\u0015\u0019t\u0002\"\u00015\u0003\u0019a\u0014N\\5u}Q\tQ\u0002C\u00047\u001f\t\u0007I\u0011A\u001c\u0002\u000fQ+5\t\\1tgV\t\u0001\bE\u0002:}ui\u0011A\u000f\u0006\u0003wq\nA\u0001\\1oO*\tQ(\u0001\u0003kCZ\f\u0017BA ;\u0005\u0015\u0019E.Y:t\u0011\u0019\tu\u0002)A\u0005q\u0005AA+R\"mCN\u001c\b\u0005\u0003\u0005D\u001f!\u0015\r\u0011\"\u0001E\u0003\u00159W/[%e+\u0005)\u0005C\u0001$J\u001b\u00059%\"\u0001%\u0002\u000bM\u001c\u0017\r\\1\n\u0005);%aA%oi\"AAj\u0004E\u0001B\u0003&Q)\u0001\u0004hk&LE\r\t\u0005\u0006\u001d>!\teT\u0001\u000eO\u0016$H*[4iiZ\u000bG.^3\u0015\t\u0015\u0003&,\u0019\u0005\u0006#6\u0003\rAU\u0001\u0006gR\fG/\u001a\t\u0003'bk\u0011\u0001\u0016\u0006\u0003#VS!!\u0006,\u000b\u0005]S\u0011!C7j]\u0016\u001c'/\u00194u\u0013\tIFKA\u0006J\u00052|7m[*uCR,\u0007\"B.N\u0001\u0004a\u0016!B<pe2$\u0007CA/`\u001b\u0005q&BA.W\u0013\t\u0001gL\u0001\u0007J\u00052|7m[!dG\u0016\u001c8\u000fC\u0003c\u001b\u0002\u00071-A\u0002q_N\u0004\"\u0001Z5\u000e\u0003\u0015T!AZ4\u0002\t5\fG\u000f\u001b\u0006\u0003QZ\u000bA!\u001e;jY&\u0011!.\u001a\u0002\t\u00052|7m\u001b)pg\")An\u0004C![\u0006Qq-\u001a;U_>dG/\u001b9\u0015\u000f9\f\u0019!a\u0005\u0002\u001cA\u0019qn\u001e>\u000f\u0005A,hBA9u\u001b\u0005\u0011(BA:\r\u0003\u0019a$o\\8u}%\t\u0001*\u0003\u0002w\u000f\u00069\u0001/Y2lC\u001e,\u0017B\u0001=z\u0005\u0011a\u0015n\u001d;\u000b\u0005Y<\u0005CA>\u007f\u001d\t1E0\u0003\u0002~\u000f\u00061\u0001K]3eK\u001aL1a`A\u0001\u0005\u0019\u0019FO]5oO*\u0011Qp\u0012\u0005\b\u0003\u000bY\u0007\u0019AA\u0004\u0003\u0015\u0019H/Y2l!\u0011\tI!a\u0004\u000e\u0005\u0005-!bAA\u0007-\u0006!\u0011\u000e^3n\u0013\u0011\t\t\"a\u0003\u0003\u0013%#X-\\*uC\u000e\\\u0007BB.l\u0001\u0004\t)\u0002E\u0002^\u0003/I1!!\u0007_\u0005\u00159vN\u001d7e\u0011\u001d\tib\u001ba\u0001\u0003?\tQA\u001a7bON\u0004B!!\t\u0002*5\u0011\u00111\u0005\u0006\u0004Q\u0006\u0015\"bAA\u0014-\u000611\r\\5f]RLA!a\u000b\u0002$\ta\u0011\nV8pYRL\u0007O\u00127bO\"9\u0011qF\b\u0005B\u0005E\u0012!\u0005:fgR|'/\u001a+jY\u0016,e\u000e^5usRQ\u00111GA\u001d\u0003w\ti$!\u0011\u0011\u0007\u0019\u000b)$C\u0002\u00028\u001d\u0013A!\u00168ji\"91,!\fA\u0002\u0005U\u0001B\u00022\u0002.\u0001\u00071\r\u0003\u0005\u0002@\u00055\u0002\u0019AA\u0004\u0003\tI7\u000f\u0003\u0005\u0002D\u00055\u0002\u0019AA#\u0003\u0019\u0001H.Y=feB!\u0011qIA(\u001b\t\tIE\u0003\u0003\u0002D\u0005-#bAA'-\u00061QM\u001c;jifLA!!\u0015\u0002J\taQI\u001c;jif\u0004F.Y=fe\"9\u0011QK\b\u0005B\u0005]\u0013AE2b]\u000e{gN\\3diJ+Gm\u001d;p]\u0016$\"\"!\u0017\u0002`\u0005\u0005\u00141MA3!\r1\u00151L\u0005\u0004\u0003;:%a\u0002\"p_2,\u0017M\u001c\u0005\u0007#\u0006M\u0003\u0019\u0001*\t\rm\u000b\u0019\u00061\u0001]\u0011\u0019\u0011\u00171\u000ba\u0001G\"A\u0011qMA*\u0001\u0004\tI'\u0001\u0003tS\u0012,\u0007\u0003BA6\u0003[j\u0011aZ\u0005\u0004\u0003_:'AC#ok64\u0015mY5oO\u0002")
public final class BlockApiary
{
    public static IExtendedBlockState getExtendedStateFromTE(final IExtendedBlockState state, final IBlockAccess world, final BlockPos pos, final Object te) {
        return BlockApiary$.MODULE$.getExtendedStateFromTE(state, world, pos, te);
    }
    
    public static Option<TileApiary> getTE(final IBlockAccess w, final BlockPos pos) {
        return BlockApiary$.MODULE$.getTE(w, pos);
    }
    
    public static Object getTE(final World w, final BlockPos pos) {
        return BlockApiary$.MODULE$.getTE(w, pos);
    }
    
    public static TileEntity createNewTileEntity(final World world, final int meta) {
        return BlockApiary$.MODULE$.func_149915_a(world, meta);
    }
    
    public static void breakBlock(final World world, final BlockPos pos, final IBlockState state) {
        BlockApiary$.MODULE$.func_180663_b(world, pos, state);
    }
    
    public static void coverChanged(final World w, final BlockPos pos, final EnumFacing side) {
        BlockApiary$.MODULE$.coverChanged(w, pos, side);
    }
    
    public static int getWeakPower(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return BlockApiary$.MODULE$.func_180656_a(blockState, blockAccess, pos, side);
    }
    
    public static boolean canProvidePower(final IBlockState state) {
        return BlockApiary$.MODULE$.func_149744_f(state);
    }
    
    public static boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return BlockApiary$.MODULE$.canRenderInLayer(state, layer);
    }
    
    public static IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockApiary$.MODULE$.getExtendedState(state, world, pos);
    }
    
    public static List<IUnlistedProperty<?>> getUnlistedProperties() {
        return BlockApiary$.MODULE$.getUnlistedProperties();
    }
    
    public static boolean onBlockActivated(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return BlockApiary$.MODULE$.func_180639_a(world, pos, state, player, hand, facing, hitX, hitY, hitZ);
    }
    
    public static boolean tryFluidInteract(final World world, final BlockPos pos, final EntityPlayer player, final EnumFacing side) {
        return BlockApiary$.MODULE$.tryFluidInteract(world, pos, player, side);
    }
    
    public static void net$bdew$lib$block$BlockTooltip$_setter_$itemBlockInstance_$eq(final ItemBlock x$1) {
        BlockApiary$.MODULE$.net$bdew$lib$block$BlockTooltip$_setter_$itemBlockInstance_$eq(x$1);
    }
    
    public static ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return BlockApiary$.MODULE$.getPickBlock(state, target, world, pos, player);
    }
    
    public static void harvestBlock(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, final ItemStack stack) {
        BlockApiary$.MODULE$.func_180657_a(world, player, pos, state, te, stack);
    }
    
    public static boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return BlockApiary$.MODULE$.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public static ArrayList<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        return BlockApiary$.MODULE$.getDrops(world, pos, state, fortune);
    }
    
    public static ItemStack getSavedBlock(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        return BlockApiary$.MODULE$.getSavedBlock(world, pos, state);
    }
    
    public static void net$bdew$lib$block$BlockKeepData$_setter_$itemBlockInstance_$eq(final ItemBlock x$1) {
        BlockApiary$.MODULE$.net$bdew$lib$block$BlockKeepData$_setter_$itemBlockInstance_$eq(x$1);
    }
    
    public static ItemBlock itemBlockInstance() {
        return BlockApiary$.MODULE$.itemBlockInstance();
    }
    
    public static boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return BlockApiary$.MODULE$.canConnectRedstone(state, world, pos, side);
    }
    
    public static void restoreTileEntity(final World world, final BlockPos pos, final ItemStack is, final EntityPlayer player) {
        BlockApiary$.MODULE$.restoreTileEntity(world, pos, is, player);
    }
    
    public static List<String> getTooltip(final ItemStack stack, final World world, final ITooltipFlag flags) {
        return BlockApiary$.MODULE$.getTooltip(stack, world, flags);
    }
    
    public static int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockApiary$.MODULE$.getLightValue(state, world, pos);
    }
    
    public static int guiId() {
        return BlockApiary$.MODULE$.guiId();
    }
    
    public static Class<TileApiary> TEClass() {
        return BlockApiary$.MODULE$.TEClass();
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerItemModels() {
        BlockApiary$.MODULE$.registerItemModels();
    }
    
    public static void setDefaultBlockState(final IBlockState defaultBlockState) {
        BlockApiary$.MODULE$.setDefaultBlockState(defaultBlockState);
    }
    
    public static BlockStateContainer createBlockState() {
        return BlockApiary$.MODULE$.func_180661_e();
    }
    
    public static List<IProperty<? extends Comparable<Comparable>>> getProperties() {
        return (List<IProperty<? extends Comparable<Comparable>>>)BlockApiary$.MODULE$.getProperties();
    }
    
    public static void net$bdew$lib$block$BaseBlockMixin$_setter_$modId_$eq(final String s) {
        BlockApiary$.MODULE$.net$bdew$lib$block$BaseBlockMixin$_setter_$modId_$eq(s);
    }
    
    public static String modId() {
        return BlockApiary$.MODULE$.modId();
    }
    
    public static String name() {
        return BlockApiary$.MODULE$.name();
    }
    
    public static boolean isStickyBlock(final IBlockState blockState) {
        return BlockApiary$.MODULE$.isStickyBlock(blockState);
    }
    
    public static boolean doesSideBlockChestOpening(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockApiary$.MODULE$.doesSideBlockChestOpening(blockState, blockAccess, blockPos, enumFacing);
    }
    
    @Nullable
    public static PathNodeType getAiPathNodeType(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityLiving entityLiving) {
        return BlockApiary$.MODULE$.getAiPathNodeType(blockState, blockAccess, blockPos, entityLiving);
    }
    
    @Deprecated
    @Nullable
    public static PathNodeType getAiPathNodeType(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.getAiPathNodeType(blockState, blockAccess, blockPos);
    }
    
    public static boolean canBeConnectedTo(final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockApiary$.MODULE$.canBeConnectedTo(blockAccess, blockPos, enumFacing);
    }
    
    public static IBlockState getStateForPlacement(final World world, final BlockPos blockPos, final EnumFacing enumFacing, final float n, final float n2, final float n3, final int n4, final EntityLivingBase entityLivingBase, final EnumHand enumHand) {
        return BlockApiary$.MODULE$.getStateForPlacement(world, blockPos, enumFacing, n, n2, n3, n4, entityLivingBase, enumHand);
    }
    
    public static IBlockState getStateAtViewpoint(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Vec3d vec3d) {
        return BlockApiary$.MODULE$.getStateAtViewpoint(blockState, blockAccess, blockPos, vec3d);
    }
    
    @SideOnly(Side.CLIENT)
    public static Vec3d getFogColor(final World world, final BlockPos blockPos, final IBlockState blockState, final Entity entity, final Vec3d vec3d, final float n) {
        return BlockApiary$.MODULE$.getFogColor(world, blockPos, blockState, entity, vec3d, n);
    }
    
    @Nullable
    public static float[] getBeaconColorMultiplier(final IBlockState blockState, final World world, final BlockPos blockPos, final BlockPos blockPos2) {
        return BlockApiary$.MODULE$.getBeaconColorMultiplier(blockState, world, blockPos, blockPos2);
    }
    
    public static SoundType getSoundType(final IBlockState blockState, final World world, final BlockPos blockPos, final Entity entity) {
        return BlockApiary$.MODULE$.getSoundType(blockState, world, blockPos, entity);
    }
    
    public static float getBlockLiquidHeight(final World world, final BlockPos blockPos, final IBlockState blockState, final Material material) {
        return BlockApiary$.MODULE$.getBlockLiquidHeight(world, blockPos, blockState, material);
    }
    
    @Nullable
    public static Boolean isAABBInsideLiquid(final World world, final BlockPos blockPos, final AxisAlignedBB axisAlignedBB) {
        return BlockApiary$.MODULE$.isAABBInsideLiquid(world, blockPos, axisAlignedBB);
    }
    
    @Nullable
    public static Boolean isAABBInsideMaterial(final World world, final BlockPos blockPos, final AxisAlignedBB axisAlignedBB, final Material material) {
        return BlockApiary$.MODULE$.isAABBInsideMaterial(world, blockPos, axisAlignedBB, material);
    }
    
    @Nullable
    public static Boolean isEntityInsideMaterial(final IBlockAccess blockAccess, final BlockPos blockPos, final IBlockState blockState, final Entity entity, final double n, final Material material, final boolean b) {
        return BlockApiary$.MODULE$.isEntityInsideMaterial(blockAccess, blockPos, blockState, entity, n, material, b);
    }
    
    public static boolean isToolEffective(final String s, final IBlockState blockState) {
        return BlockApiary$.MODULE$.isToolEffective(s, blockState);
    }
    
    public static int getHarvestLevel(final IBlockState blockState) {
        return BlockApiary$.MODULE$.getHarvestLevel(blockState);
    }
    
    @Nullable
    public static String getHarvestTool(final IBlockState blockState) {
        return BlockApiary$.MODULE$.getHarvestTool(blockState);
    }
    
    public static void setHarvestLevel(final String s, final int n, final IBlockState blockState) {
        BlockApiary$.MODULE$.setHarvestLevel(s, n, blockState);
    }
    
    public static void setHarvestLevel(final String s, final int n) {
        BlockApiary$.MODULE$.setHarvestLevel(s, n);
    }
    
    public static boolean getWeakChanges(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.getWeakChanges(blockAccess, blockPos);
    }
    
    public static boolean shouldCheckWeakPower(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockApiary$.MODULE$.shouldCheckWeakPower(blockState, blockAccess, blockPos, enumFacing);
    }
    
    public static void observedNeighborChange(final IBlockState blockState, final World world, final BlockPos blockPos, final Block block, final BlockPos blockPos2) {
        BlockApiary$.MODULE$.observedNeighborChange(blockState, world, blockPos, block, blockPos2);
    }
    
    public static void onNeighborChange(final IBlockAccess blockAccess, final BlockPos blockPos, final BlockPos blockPos2) {
        BlockApiary$.MODULE$.onNeighborChange(blockAccess, blockPos, blockPos2);
    }
    
    public static int getExpDrop(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final int n) {
        return BlockApiary$.MODULE$.getExpDrop(blockState, blockAccess, blockPos, n);
    }
    
    public static boolean recolorBlock(final World world, final BlockPos blockPos, final EnumFacing enumFacing, final EnumDyeColor enumDyeColor) {
        return BlockApiary$.MODULE$.recolorBlock(world, blockPos, enumFacing, enumDyeColor);
    }
    
    public static float getEnchantPowerBonus(final World world, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.getEnchantPowerBonus(world, blockPos);
    }
    
    @Nullable
    public static EnumFacing[] getValidRotations(final World world, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.getValidRotations(world, blockPos);
    }
    
    public static boolean rotateBlock(final World world, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockApiary$.MODULE$.rotateBlock(world, blockPos, enumFacing);
    }
    
    public static boolean isBeaconBase(final IBlockAccess blockAccess, final BlockPos blockPos, final BlockPos blockPos2) {
        return BlockApiary$.MODULE$.isBeaconBase(blockAccess, blockPos, blockPos2);
    }
    
    public static boolean canEntityDestroy(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Entity entity) {
        return BlockApiary$.MODULE$.canEntityDestroy(blockState, blockAccess, blockPos, entity);
    }
    
    public static int getLightOpacity(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.getLightOpacity(blockState, blockAccess, blockPos);
    }
    
    public static boolean isFertile(final World world, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.isFertile(world, blockPos);
    }
    
    public static void onPlantGrow(final IBlockState blockState, final World world, final BlockPos blockPos, final BlockPos blockPos2) {
        BlockApiary$.MODULE$.onPlantGrow(blockState, world, blockPos, blockPos2);
    }
    
    public static boolean canSustainPlant(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing, final IPlantable plantable) {
        return BlockApiary$.MODULE$.canSustainPlant(blockState, blockAccess, blockPos, enumFacing, plantable);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean addDestroyEffects(final World world, final BlockPos blockPos, final ParticleManager particleManager) {
        return BlockApiary$.MODULE$.addDestroyEffects(world, blockPos, particleManager);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean addHitEffects(final IBlockState blockState, final World world, final RayTraceResult rayTraceResult, final ParticleManager particleManager) {
        return BlockApiary$.MODULE$.addHitEffects(blockState, world, rayTraceResult, particleManager);
    }
    
    public static boolean addRunningEffects(final IBlockState blockState, final World world, final BlockPos blockPos, final Entity entity) {
        return BlockApiary$.MODULE$.addRunningEffects(blockState, world, blockPos, entity);
    }
    
    public static boolean addLandingEffects(final IBlockState blockState, final WorldServer worldServer, final BlockPos blockPos, final IBlockState blockState2, final EntityLivingBase entityLivingBase, final int n) {
        return BlockApiary$.MODULE$.addLandingEffects(blockState, worldServer, blockPos, blockState2, entityLivingBase, n);
    }
    
    public static boolean isFoliage(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.isFoliage(blockAccess, blockPos);
    }
    
    public static boolean canPlaceTorchOnTop(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.canPlaceTorchOnTop(blockState, blockAccess, blockPos);
    }
    
    public static void onBlockExploded(final World world, final BlockPos blockPos, final Explosion explosion) {
        BlockApiary$.MODULE$.onBlockExploded(world, blockPos, explosion);
    }
    
    public static float getExplosionResistance(final World world, final BlockPos blockPos, final Entity entity, final Explosion explosion) {
        return BlockApiary$.MODULE$.getExplosionResistance(world, blockPos, entity, explosion);
    }
    
    public static boolean isReplaceableOreGen(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Predicate<IBlockState> predicate) {
        return BlockApiary$.MODULE$.isReplaceableOreGen(blockState, blockAccess, blockPos, (Predicate)predicate);
    }
    
    public static boolean isWood(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.isWood(blockAccess, blockPos);
    }
    
    public static boolean canBeReplacedByLeaves(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.canBeReplacedByLeaves(blockState, blockAccess, blockPos);
    }
    
    public static boolean isLeaves(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.isLeaves(blockState, blockAccess, blockPos);
    }
    
    public static boolean canSustainLeaves(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.canSustainLeaves(blockState, blockAccess, blockPos);
    }
    
    public static void beginLeavesDecay(final IBlockState blockState, final World world, final BlockPos blockPos) {
        BlockApiary$.MODULE$.beginLeavesDecay(blockState, world, blockPos);
    }
    
    public static boolean isBedFoot(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.isBedFoot(blockAccess, blockPos);
    }
    
    public static EnumFacing getBedDirection(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.getBedDirection(blockState, blockAccess, blockPos);
    }
    
    public static void setBedOccupied(final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer, final boolean b) {
        BlockApiary$.MODULE$.setBedOccupied(blockAccess, blockPos, entityPlayer, b);
    }
    
    @Nullable
    public static BlockPos getBedSpawnPosition(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return BlockApiary$.MODULE$.getBedSpawnPosition(blockState, blockAccess, blockPos, entityPlayer);
    }
    
    public static boolean isBed(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Entity entity) {
        return BlockApiary$.MODULE$.isBed(blockState, blockAccess, blockPos, entity);
    }
    
    public static boolean canCreatureSpawn(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityLiving.SpawnPlacementType spawnPlacementType) {
        return BlockApiary$.MODULE$.canCreatureSpawn(blockState, blockAccess, blockPos, spawnPlacementType);
    }
    
    public static boolean canSilkHarvest(final World world, final BlockPos blockPos, final IBlockState blockState, final EntityPlayer entityPlayer) {
        return BlockApiary$.MODULE$.canSilkHarvest(world, blockPos, blockState, entityPlayer);
    }
    
    public static void getDrops(final NonNullList<ItemStack> list, final IBlockAccess blockAccess, final BlockPos blockPos, final IBlockState blockState, final int n) {
        BlockApiary$.MODULE$.getDrops((NonNullList)list, blockAccess, blockPos, blockState, n);
    }
    
    @Deprecated
    public static java.util.List<ItemStack> getDrops(final IBlockAccess x$1, final BlockPos x$2, final IBlockState x$3, final int x$4) {
        return BlockApiary$.MODULE$.getDrops(x$1, x$2, x$3, x$4);
    }
    
    public static int quantityDropped(final IBlockState blockState, final int n, final Random random) {
        return BlockApiary$.MODULE$.quantityDropped(blockState, n, random);
    }
    
    @Nullable
    public static TileEntity createTileEntity(final World world, final IBlockState blockState) {
        return BlockApiary$.MODULE$.createTileEntity(world, blockState);
    }
    
    public static boolean hasTileEntity(final IBlockState blockState) {
        return BlockApiary$.MODULE$.hasTileEntity(blockState);
    }
    
    public static boolean isFireSource(final World world, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockApiary$.MODULE$.isFireSource(world, blockPos, enumFacing);
    }
    
    public static int getFireSpreadSpeed(final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockApiary$.MODULE$.getFireSpreadSpeed(blockAccess, blockPos, enumFacing);
    }
    
    public static boolean isFlammable(final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockApiary$.MODULE$.isFlammable(blockAccess, blockPos, enumFacing);
    }
    
    public static int getFlammability(final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockApiary$.MODULE$.getFlammability(blockAccess, blockPos, enumFacing);
    }
    
    public static boolean canHarvestBlock(final IBlockAccess blockAccess, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        return BlockApiary$.MODULE$.canHarvestBlock(blockAccess, blockPos, entityPlayer);
    }
    
    public static boolean isAir(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.isAir(blockState, blockAccess, blockPos);
    }
    
    public static boolean isBurning(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.isBurning(blockAccess, blockPos);
    }
    
    @Deprecated
    public static boolean isSideSolid(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockApiary$.MODULE$.isSideSolid(blockState, blockAccess, blockPos, enumFacing);
    }
    
    public static boolean doesSideBlockRendering(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockApiary$.MODULE$.doesSideBlockRendering(blockState, blockAccess, blockPos, enumFacing);
    }
    
    public static boolean isNormalCube(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.isNormalCube(blockState, blockAccess, blockPos);
    }
    
    public static boolean isLadder(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EntityLivingBase entityLivingBase) {
        return BlockApiary$.MODULE$.isLadder(blockState, blockAccess, blockPos, entityLivingBase);
    }
    
    public static void setDefaultSlipperiness(final float defaultSlipperiness) {
        BlockApiary$.MODULE$.setDefaultSlipperiness(defaultSlipperiness);
    }
    
    public static float getSlipperiness(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final Entity entity) {
        return BlockApiary$.MODULE$.getSlipperiness(blockState, blockAccess, blockPos, entity);
    }
    
    @SideOnly(Side.CLIENT)
    public static void addInformation(final ItemStack itemStack, final World world, final java.util.List<String> list, final ITooltipFlag tooltipFlag) {
        BlockApiary$.MODULE$.func_190948_a(itemStack, world, (java.util.List)list, tooltipFlag);
    }
    
    public static String toString() {
        return BlockApiary$.MODULE$.toString();
    }
    
    @Deprecated
    public static SoundType getSoundType() {
        return BlockApiary$.MODULE$.func_185467_w();
    }
    
    @Deprecated
    public static Vec3d getOffset(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.func_190949_e(blockState, blockAccess, blockPos);
    }
    
    public static Block.EnumOffsetType getOffsetType() {
        return BlockApiary$.MODULE$.func_176218_Q();
    }
    
    public static IBlockState getDefaultState() {
        return BlockApiary$.MODULE$.func_176223_P();
    }
    
    public static BlockStateContainer getBlockState() {
        return BlockApiary$.MODULE$.func_176194_O();
    }
    
    @Deprecated
    public static int getComparatorInputOverride(final IBlockState blockState, final World world, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.func_180641_l(blockState, world, blockPos);
    }
    
    @Deprecated
    public static boolean hasComparatorInputOverride(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_149740_M(blockState);
    }
    
    public static boolean isAssociatedBlock(final Block block) {
        return BlockApiary$.MODULE$.func_149667_c(block);
    }
    
    public static boolean canDropFromExplosion(final Explosion explosion) {
        return BlockApiary$.MODULE$.func_149659_a(explosion);
    }
    
    public static boolean requiresUpdates() {
        return BlockApiary$.MODULE$.func_149698_L();
    }
    
    public static void fillWithRain(final World world, final BlockPos blockPos) {
        BlockApiary$.MODULE$.func_176224_k(world, blockPos);
    }
    
    public static void onBlockHarvested(final World world, final BlockPos blockPos, final IBlockState blockState, final EntityPlayer entityPlayer) {
        BlockApiary$.MODULE$.func_176208_a(world, blockPos, blockState, entityPlayer);
    }
    
    public static Block setCreativeTab(final CreativeTabs creativeTabs) {
        return BlockApiary$.MODULE$.func_149647_a(creativeTabs);
    }
    
    public static CreativeTabs getCreativeTabToDisplayOn() {
        return BlockApiary$.MODULE$.func_149708_J();
    }
    
    public static void getSubBlocks(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        BlockApiary$.MODULE$.func_149666_a(creativeTabs, (NonNullList)list);
    }
    
    @Deprecated
    public static ItemStack getItem(final World world, final BlockPos blockPos, final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_185473_a(world, blockPos, blockState);
    }
    
    public static void onLanded(final World world, final Entity entity) {
        BlockApiary$.MODULE$.func_176216_a(world, entity);
    }
    
    public static void onFallenUpon(final World world, final BlockPos blockPos, final Entity entity, final float n) {
        BlockApiary$.MODULE$.func_180658_a(world, blockPos, entity, n);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static float getAmbientOcclusionLightValue(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_185485_f(blockState);
    }
    
    @Deprecated
    public static EnumPushReaction getMobilityFlag(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_149656_h(blockState);
    }
    
    public static boolean getEnableStats() {
        return BlockApiary$.MODULE$.func_149652_G();
    }
    
    @Deprecated
    public static boolean eventReceived(final IBlockState blockState, final World world, final BlockPos blockPos, final int n, final int n2) {
        return BlockApiary$.MODULE$.func_189539_a(blockState, world, blockPos, n, n2);
    }
    
    public static String getUnlocalizedName() {
        return BlockApiary$.MODULE$.func_149739_a();
    }
    
    public static String getLocalizedName() {
        return BlockApiary$.MODULE$.func_149732_F();
    }
    
    public static Block setUnlocalizedName(final String s) {
        return BlockApiary$.MODULE$.func_149663_c(s);
    }
    
    public static boolean canSpawnInBlock() {
        return BlockApiary$.MODULE$.func_181623_g();
    }
    
    public static void onBlockPlacedBy(final World world, final BlockPos blockPos, final IBlockState blockState, final EntityLivingBase entityLivingBase, final ItemStack itemStack) {
        BlockApiary$.MODULE$.func_180633_a(world, blockPos, blockState, entityLivingBase, itemStack);
    }
    
    public static int quantityDroppedWithBonus(final int n, final Random random) {
        return BlockApiary$.MODULE$.func_149679_a(n, random);
    }
    
    @Deprecated
    public static int getStrongPower(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockApiary$.MODULE$.func_176211_b(blockState, blockAccess, blockPos, enumFacing);
    }
    
    public static void onEntityCollidedWithBlock(final World world, final BlockPos blockPos, final IBlockState blockState, final Entity entity) {
        BlockApiary$.MODULE$.func_180634_a(world, blockPos, blockState, entity);
    }
    
    public static Vec3d modifyAcceleration(final World world, final BlockPos blockPos, final Entity entity, final Vec3d vec3d) {
        return BlockApiary$.MODULE$.func_176197_a(world, blockPos, entity, vec3d);
    }
    
    public static void onBlockClicked(final World world, final BlockPos blockPos, final EntityPlayer entityPlayer) {
        BlockApiary$.MODULE$.func_180649_a(world, blockPos, entityPlayer);
    }
    
    @Deprecated
    public static IBlockState getStateForPlacement(final World world, final BlockPos blockPos, final EnumFacing enumFacing, final float n, final float n2, final float n3, final int n4, final EntityLivingBase entityLivingBase) {
        return BlockApiary$.MODULE$.func_180642_a(world, blockPos, enumFacing, n, n2, n3, n4, entityLivingBase);
    }
    
    public static void onEntityWalk(final World world, final BlockPos blockPos, final Entity entity) {
        BlockApiary$.MODULE$.func_176199_a(world, blockPos, entity);
    }
    
    public static boolean canPlaceBlockAt(final World world, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.func_176196_c(world, blockPos);
    }
    
    public static boolean canPlaceBlockOnSide(final World world, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockApiary$.MODULE$.func_176198_a(world, blockPos, enumFacing);
    }
    
    @SideOnly(Side.CLIENT)
    public static BlockRenderLayer getBlockLayer() {
        return BlockApiary$.MODULE$.func_180664_k();
    }
    
    public static void onBlockDestroyedByExplosion(final World world, final BlockPos blockPos, final Explosion explosion) {
        BlockApiary$.MODULE$.func_180652_a(world, blockPos, explosion);
    }
    
    @Nullable
    @Deprecated
    public static RayTraceResult collisionRayTrace(final IBlockState blockState, final World world, final BlockPos blockPos, final Vec3d vec3d, final Vec3d vec3d2) {
        return BlockApiary$.MODULE$.func_180636_a(blockState, world, blockPos, vec3d, vec3d2);
    }
    
    @Deprecated
    public static float getExplosionResistance(final Entity entity) {
        return BlockApiary$.MODULE$.func_149638_a(entity);
    }
    
    public static int damageDropped(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_180651_a(blockState);
    }
    
    public static void dropXpOnBlockBreak(final World world, final BlockPos blockPos, final int n) {
        BlockApiary$.MODULE$.func_180637_b(world, blockPos, n);
    }
    
    public static void dropBlockAsItemWithChance(final World world, final BlockPos blockPos, final IBlockState blockState, final float n, final int n2) {
        BlockApiary$.MODULE$.func_180653_a(world, blockPos, blockState, n, n2);
    }
    
    public static void dropBlockAsItem(final World world, final BlockPos blockPos, final IBlockState blockState, final int n) {
        BlockApiary$.MODULE$.func_176226_b(world, blockPos, blockState, n);
    }
    
    @Deprecated
    public static float getPlayerRelativeBlockHardness(final IBlockState blockState, final EntityPlayer entityPlayer, final World world, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.func_180647_a(blockState, entityPlayer, world, blockPos);
    }
    
    public static Item getItemDropped(final IBlockState blockState, final Random random, final int n) {
        return BlockApiary$.MODULE$.func_180660_a(blockState, random, n);
    }
    
    public static int quantityDropped(final Random random) {
        return BlockApiary$.MODULE$.func_149745_a(random);
    }
    
    public static void onBlockAdded(final World world, final BlockPos blockPos, final IBlockState blockState) {
        BlockApiary$.MODULE$.func_176213_c(world, blockPos, blockState);
    }
    
    public static int tickRate(final World world) {
        return BlockApiary$.MODULE$.func_149738_a(world);
    }
    
    @Deprecated
    public static void neighborChanged(final IBlockState blockState, final World world, final BlockPos blockPos, final Block block, final BlockPos blockPos2) {
        BlockApiary$.MODULE$.func_189540_a(blockState, world, blockPos, block, blockPos2);
    }
    
    public static void onBlockDestroyedByPlayer(final World world, final BlockPos blockPos, final IBlockState blockState) {
        BlockApiary$.MODULE$.func_176206_d(world, blockPos, blockState);
    }
    
    @SideOnly(Side.CLIENT)
    public static void randomDisplayTick(final IBlockState blockState, final World world, final BlockPos blockPos, final Random random) {
        BlockApiary$.MODULE$.func_180655_c(blockState, world, blockPos, random);
    }
    
    public static void updateTick(final World world, final BlockPos blockPos, final IBlockState blockState, final Random random) {
        BlockApiary$.MODULE$.func_180650_b(world, blockPos, blockState, random);
    }
    
    public static void randomTick(final World world, final BlockPos blockPos, final IBlockState blockState, final Random random) {
        BlockApiary$.MODULE$.func_180645_a(world, blockPos, blockState, random);
    }
    
    public static boolean isCollidable() {
        return BlockApiary$.MODULE$.func_149703_v();
    }
    
    public static boolean canCollideCheck(final IBlockState blockState, final boolean b) {
        return BlockApiary$.MODULE$.func_176209_a(blockState, b);
    }
    
    @Deprecated
    public static boolean isOpaqueCube(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_149662_c(blockState);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static AxisAlignedBB getSelectedBoundingBox(final IBlockState blockState, final World world, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.func_180640_a(blockState, world, blockPos);
    }
    
    @Nullable
    @Deprecated
    public static AxisAlignedBB getCollisionBoundingBox(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.func_180646_a(blockState, blockAccess, blockPos);
    }
    
    @Deprecated
    public static void addCollisionBoxToList(final IBlockState blockState, final World world, final BlockPos blockPos, final AxisAlignedBB axisAlignedBB, final java.util.List<AxisAlignedBB> list, final Entity entity, final boolean b) {
        BlockApiary$.MODULE$.func_185477_a(blockState, world, blockPos, axisAlignedBB, (java.util.List)list, entity, b);
    }
    
    @Deprecated
    public static BlockFaceShape getBlockFaceShape(final IBlockAccess blockAccess, final IBlockState blockState, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockApiary$.MODULE$.func_193383_a(blockAccess, blockState, blockPos, enumFacing);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static boolean shouldSideBeRendered(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos, final EnumFacing enumFacing) {
        return BlockApiary$.MODULE$.func_176225_a(blockState, blockAccess, blockPos, enumFacing);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static int getPackedLightmapCoords(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.func_185484_c(blockState, blockAccess, blockPos);
    }
    
    @Deprecated
    public static AxisAlignedBB getBoundingBox(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.func_185496_a(blockState, blockAccess, blockPos);
    }
    
    @Deprecated
    public static boolean hasTileEntity() {
        return BlockApiary$.MODULE$.func_149716_u();
    }
    
    public static boolean getTickRandomly() {
        return BlockApiary$.MODULE$.func_149653_t();
    }
    
    public static Block setTickRandomly(final boolean b) {
        return BlockApiary$.MODULE$.func_149675_a(b);
    }
    
    @Deprecated
    public static float getBlockHardness(final IBlockState blockState, final World world, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.func_176195_g(blockState, world, blockPos);
    }
    
    public static Block setBlockUnbreakable() {
        return BlockApiary$.MODULE$.func_149722_s();
    }
    
    public static Block setHardness(final float n) {
        return BlockApiary$.MODULE$.func_149711_c(n);
    }
    
    public static boolean isReplaceable(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.func_176200_f(blockAccess, blockPos);
    }
    
    @Deprecated
    public static EnumBlockRenderType getRenderType(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_149645_b(blockState);
    }
    
    public static boolean isPassable(final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.func_176205_b(blockAccess, blockPos);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static boolean hasCustomBreakingProgress(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_190946_v(blockState);
    }
    
    @Deprecated
    public static boolean isFullCube(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_149686_d(blockState);
    }
    
    @Deprecated
    public static boolean causesSuffocation(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_176214_u(blockState);
    }
    
    @Deprecated
    public static boolean isNormalCube(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_149721_r(blockState);
    }
    
    @Deprecated
    public static boolean isBlockNormalCube(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_149637_q(blockState);
    }
    
    public static Block setResistance(final float n) {
        return BlockApiary$.MODULE$.func_149752_b(n);
    }
    
    public static Block setLightLevel(final float n) {
        return BlockApiary$.MODULE$.func_149715_a(n);
    }
    
    public static Block setLightOpacity(final int n) {
        return BlockApiary$.MODULE$.func_149713_g(n);
    }
    
    @Deprecated
    public static IBlockState withMirror(final IBlockState blockState, final Mirror mirror) {
        return BlockApiary$.MODULE$.func_185471_a(blockState, mirror);
    }
    
    @Deprecated
    public static IBlockState withRotation(final IBlockState blockState, final Rotation rotation) {
        return BlockApiary$.MODULE$.func_185499_a(blockState, rotation);
    }
    
    @Deprecated
    public static IBlockState getActualState(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.func_176221_a(blockState, blockAccess, blockPos);
    }
    
    public static int getMetaFromState(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_176201_c(blockState);
    }
    
    @Deprecated
    public static IBlockState getStateFromMeta(final int n) {
        return BlockApiary$.MODULE$.func_176203_a(n);
    }
    
    @Deprecated
    public static MapColor getMapColor(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos blockPos) {
        return BlockApiary$.MODULE$.func_180659_g(blockState, blockAccess, blockPos);
    }
    
    @Deprecated
    public static Material getMaterial(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_149688_o(blockState);
    }
    
    @Deprecated
    public static boolean getUseNeighborBrightness(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_149710_n(blockState);
    }
    
    @Deprecated
    public static int getLightValue(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_149750_m(blockState);
    }
    
    @SideOnly(Side.CLIENT)
    @Deprecated
    public static boolean isTranslucent(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_149751_l(blockState);
    }
    
    @Deprecated
    public static int getLightOpacity(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_149717_k(blockState);
    }
    
    @Deprecated
    public static boolean canEntitySpawn(final IBlockState blockState, final Entity entity) {
        return BlockApiary$.MODULE$.func_189872_a(blockState, entity);
    }
    
    @Deprecated
    public static boolean isFullBlock(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_149730_j(blockState);
    }
    
    @Deprecated
    public static boolean isTopSolid(final IBlockState blockState) {
        return BlockApiary$.MODULE$.func_185481_k(blockState);
    }
    
    public static Class<Block> getRegistryType() {
        return BlockApiary$.MODULE$.getRegistryType();
    }
    
    @Nullable
    public static ResourceLocation getRegistryName() {
        return BlockApiary$.MODULE$.getRegistryName();
    }
    
    public static IForgeRegistryEntry setRegistryName(final String s, final String s2) {
        return BlockApiary$.MODULE$.setRegistryName(s, s2);
    }
    
    public static IForgeRegistryEntry setRegistryName(final ResourceLocation registryName) {
        return BlockApiary$.MODULE$.setRegistryName(registryName);
    }
    
    public static IForgeRegistryEntry setRegistryName(final String registryName) {
        return BlockApiary$.MODULE$.setRegistryName(registryName);
    }
}
