// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.blocks;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.ndrei.teslacorelib.blocks.multipart.MultiPartRayTraceResult;
import net.minecraft.client.entity.EntityPlayerSP;
import net.ndrei.teslacorelib.utils.KotlinmagicKt;
import net.minecraft.client.Minecraft;
import net.minecraft.server.management.PlayerInteractionManager;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.ndrei.teslacorelib.blocks.multipart.IBlockPartHitBox;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import org.jetbrains.annotations.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import kotlin.collections.CollectionsKt;
import net.ndrei.teslacorelib.blocks.multipart.IBlockPartProvider;
import kotlin.jvm.internal.Intrinsics;
import net.ndrei.teslacorelib.blocks.multipart.IBlockPart;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import net.minecraft.world.World;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJH\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J2\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016J>\u0010 \u001a\u0004\u0018\u00010\u001b2\b\u0010!\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J0\u0010%\u001a\u00020\u00192\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u001c\u001a\u0004\u0018\u00010&2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J \u0010,\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0017J\u0012\u0010-\u001a\u00020\u00192\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010.\u001a\u00020\u00192\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010/\u001a\u00020\u00192\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\\\u00100\u001a\u00020\u00192\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u00101\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u00010(2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u000207H\u0016J(\u0010:\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010;\u001a\u0002022\u0006\u0010<\u001a\u00020=J:\u0010:\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010;\u001a\u0004\u0018\u0001022\u0006\u0010<\u001a\u00020=J0\u0010>\u001a\u00020\u00192\b\u0010?\u001a\u0004\u0018\u00010\r2\b\u0010@\u001a\u0004\u0018\u00010&2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010A\u001a\u0004\u0018\u00010(H\u0016J\u0018\u0010B\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rH\u0014J\u0014\u0010C\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\f\u001a\u00020\rH\u0002¨\u0006D" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/MultiPartBlock;", "Lnet/ndrei/teslacorelib/blocks/RegisteredBlock;", "modId", "", "tab", "Lnet/minecraft/creativetab/CreativeTabs;", "registryName", "material", "Lnet/minecraft/block/material/Material;", "(Ljava/lang/String;Lnet/minecraft/creativetab/CreativeTabs;Ljava/lang/String;Lnet/minecraft/block/material/Material;)V", "addCollisionBoxToList", "", "state", "Lnet/minecraft/block/state/IBlockState;", "worldIn", "Lnet/minecraft/world/World;", "pos", "Lnet/minecraft/util/math/BlockPos;", "entityBox", "Lnet/minecraft/util/math/AxisAlignedBB;", "collidingBoxes", "", "entityIn", "Lnet/minecraft/entity/Entity;", "isActualState", "", "collisionRayTrace", "Lnet/minecraft/util/math/RayTraceResult;", "world", "start", "Lnet/minecraft/util/math/Vec3d;", "end", "computeTrace", "lastBest", "aabb", "info", "Lnet/ndrei/teslacorelib/blocks/multipart/MultiPartRayTraceResult;", "doesSideBlockRendering", "Lnet/minecraft/world/IBlockAccess;", "face", "Lnet/minecraft/util/EnumFacing;", "getParts", "", "Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPart;", "getSelectedBoundingBox", "getUseNeighborBrightness", "isFullBlock", "isFullCube", "onBlockActivated", "playerIn", "Lnet/minecraft/entity/player/EntityPlayer;", "hand", "Lnet/minecraft/util/EnumHand;", "facing", "hitX", "", "hitY", "hitZ", "rayTrace", "player", "stack", "Lnet/minecraft/item/ItemStack;", "shouldSideBeRendered", "blockState", "blockAccess", "side", "transformCollisionAABB", "transform", "tesla-core-lib" })
public abstract class MultiPartBlock extends RegisteredBlock
{
    @NotNull
    protected List<IBlockPart> getParts(@NotNull final World world, @NotNull final BlockPos pos) {
        Intrinsics.checkParameterIsNotNull((Object)world, "world");
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof IBlockPartProvider) {
            return ((IBlockPartProvider)te).getParts();
        }
        return CollectionsKt.emptyList();
    }
    
    public boolean func_149686_d(@Nullable final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(@Nullable final IBlockState state) {
        return false;
    }
    
    public boolean func_149710_n(@Nullable final IBlockState state) {
        return true;
    }
    
    public boolean doesSideBlockRendering(@Nullable final IBlockState state, @Nullable final IBlockAccess world, @Nullable final BlockPos pos, @Nullable final EnumFacing face) {
        return false;
    }
    
    public boolean func_176225_a(@Nullable final IBlockState blockState, @Nullable final IBlockAccess blockAccess, @Nullable final BlockPos pos, @Nullable final EnumFacing side) {
        return true;
    }
    
    @NotNull
    protected AxisAlignedBB transformCollisionAABB(@NotNull final AxisAlignedBB aabb, @NotNull final IBlockState state) {
        Intrinsics.checkParameterIsNotNull((Object)aabb, "aabb");
        Intrinsics.checkParameterIsNotNull((Object)state, "state");
        return aabb;
    }
    
    private final AxisAlignedBB transform(@NotNull final AxisAlignedBB $receiver, final IBlockState state) {
        return this.transformCollisionAABB($receiver, state);
    }
    
    public void func_185477_a(@NotNull final IBlockState state, @NotNull final World worldIn, @NotNull final BlockPos pos, @NotNull final AxisAlignedBB entityBox, @NotNull final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean isActualState) {
        Intrinsics.checkParameterIsNotNull((Object)state, "state");
        Intrinsics.checkParameterIsNotNull((Object)worldIn, "worldIn");
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        Intrinsics.checkParameterIsNotNull((Object)entityBox, "entityBox");
        Intrinsics.checkParameterIsNotNull((Object)collidingBoxes, "collidingBoxes");
        final Iterable $receiver$iv = this.getParts(worldIn, pos);
        for (final Object element$iv : $receiver$iv) {
            final IBlockPart blockPart;
            final IBlockPart it = blockPart = (IBlockPart)element$iv;
            final EntityPlayer entityPlayer = null;
            final ItemStack field_190927_a = ItemStack.field_190927_a;
            Intrinsics.checkExpressionValueIsNotNull((Object)field_190927_a, "ItemStack.EMPTY");
            if (blockPart.canBeHitWith(worldIn, pos, state, entityPlayer, field_190927_a)) {
                final Iterable $receiver$iv2 = it.getHitBoxes();
                for (final Object element$iv2 : $receiver$iv2) {
                    final IBlockPartHitBox it2 = (IBlockPartHitBox)element$iv2;
                    access$addCollisionBoxToList$s64279661(pos, entityBox, collidingBoxes, this.transform(it2.getAabb(), state));
                }
            }
        }
    }
    
    @Nullable
    public final RayTraceResult rayTrace(@NotNull final World world, @NotNull final BlockPos pos, @NotNull final EntityPlayer player, @NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)world, "world");
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        Intrinsics.checkParameterIsNotNull((Object)player, "player");
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        final Vec3d start = player.func_174791_d().func_72441_c(0.0, (double)player.func_70047_e(), 0.0);
        double reachDistance = 5.0;
        if (player instanceof EntityPlayerMP) {
            final PlayerInteractionManager field_71134_c = ((EntityPlayerMP)player).field_71134_c;
            Intrinsics.checkExpressionValueIsNotNull((Object)field_71134_c, "player.interactionManager");
            reachDistance = field_71134_c.getBlockReachDistance();
        }
        final Vec3d end = start.func_178787_e(player.func_70040_Z().func_72432_b().func_186678_a(reachDistance));
        final Vec3d start2 = start;
        Intrinsics.checkExpressionValueIsNotNull((Object)start2, "start");
        final Vec3d end2 = end;
        Intrinsics.checkExpressionValueIsNotNull((Object)end2, "end");
        return this.rayTrace(world, pos, start2, end2, player, stack);
    }
    
    @Nullable
    public RayTraceResult func_180636_a(@NotNull final IBlockState state, @NotNull final World world, @NotNull final BlockPos pos, @NotNull final Vec3d start, @NotNull final Vec3d end) {
        Intrinsics.checkParameterIsNotNull((Object)state, "state");
        Intrinsics.checkParameterIsNotNull((Object)world, "world");
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        Intrinsics.checkParameterIsNotNull((Object)start, "start");
        Intrinsics.checkParameterIsNotNull((Object)end, "end");
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        final EntityPlayer player2 = (EntityPlayer)player;
        final EntityPlayerSP entityPlayerSP = player;
        Intrinsics.checkExpressionValueIsNotNull((Object)entityPlayerSP, "player");
        return this.rayTrace(world, pos, start, end, player2, KotlinmagicKt.getHeldItem((EntityPlayer)entityPlayerSP));
    }
    
    @Nullable
    public final RayTraceResult rayTrace(@NotNull final World world, @NotNull final BlockPos pos, @NotNull final Vec3d start, @NotNull final Vec3d end, @Nullable final EntityPlayer player, @NotNull final ItemStack stack) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "world"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* pos */
        //     7: ldc             "pos"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* start */
        //    13: ldc             "start"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           end
        //    20: ldc             "end"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload           stack
        //    27: ldc             "stack"
        //    29: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: aload_0         /* this */
        //    33: aload_1         /* world */
        //    34: aload_2         /* pos */
        //    35: invokevirtual   net/ndrei/teslacorelib/blocks/MultiPartBlock.getParts:(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Ljava/util/List;
        //    38: checkcast       Ljava/lang/Iterable;
        //    41: astore          7
        //    43: nop            
        //    44: aload           $receiver$iv
        //    46: astore          8
        //    48: new             Ljava/util/ArrayList;
        //    51: dup            
        //    52: invokespecial   java/util/ArrayList.<init>:()V
        //    55: checkcast       Ljava/util/Collection;
        //    58: astore          destination$iv$iv
        //    60: aload           $receiver$iv$iv
        //    62: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    67: astore          10
        //    69: aload           10
        //    71: invokeinterface java/util/Iterator.hasNext:()Z
        //    76: ifeq            136
        //    79: aload           10
        //    81: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    86: astore          element$iv$iv
        //    88: aload           element$iv$iv
        //    90: checkcast       Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPart;
        //    93: astore          it
        //    95: aload           it
        //    97: aload_1         /* world */
        //    98: aload_2         /* pos */
        //    99: aload_1         /* world */
        //   100: aload_2         /* pos */
        //   101: invokevirtual   net/minecraft/world/World.func_180495_p:(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;
        //   104: dup            
        //   105: ldc_w           "world.getBlockState(pos)"
        //   108: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   111: aload           player
        //   113: aload           stack
        //   115: invokeinterface net/ndrei/teslacorelib/blocks/multipart/IBlockPart.canBeHitWith:(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/item/ItemStack;)Z
        //   120: ifeq            69
        //   123: aload           destination$iv$iv
        //   125: aload           element$iv$iv
        //   127: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   132: pop            
        //   133: goto            69
        //   136: aload           destination$iv$iv
        //   138: checkcast       Ljava/util/List;
        //   141: checkcast       Ljava/lang/Iterable;
        //   144: astore          7
        //   146: aconst_null    
        //   147: astore          initial$iv
        //   149: aload           initial$iv
        //   151: astore          accumulator$iv
        //   153: aload           $receiver$iv
        //   155: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   160: astore          10
        //   162: aload           10
        //   164: invokeinterface java/util/Iterator.hasNext:()Z
        //   169: ifeq            304
        //   172: aload           10
        //   174: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   179: astore          element$iv
        //   181: aload           accumulator$iv
        //   183: aload           element$iv
        //   185: checkcast       Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPart;
        //   188: astore          12
        //   190: astore          b1
        //   192: aload           part
        //   194: invokeinterface net/ndrei/teslacorelib/blocks/multipart/IBlockPart.getHitBoxes:()Ljava/util/List;
        //   199: checkcast       Ljava/lang/Iterable;
        //   202: astore          $receiver$iv
        //   204: aload           b1
        //   206: astore          accumulator$iv
        //   208: aload           $receiver$iv
        //   210: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   215: astore          16
        //   217: aload           16
        //   219: invokeinterface java/util/Iterator.hasNext:()Z
        //   224: ifeq            296
        //   227: aload           16
        //   229: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   234: astore          element$iv
        //   236: aload           accumulator$iv
        //   238: aload           element$iv
        //   240: checkcast       Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPartHitBox;
        //   243: astore          18
        //   245: astore          b2
        //   247: aload_0         /* this */
        //   248: aload           b2
        //   250: aload_2         /* pos */
        //   251: aload_3         /* start */
        //   252: aload           end
        //   254: aload_0         /* this */
        //   255: aload           hitBox
        //   257: invokeinterface net/ndrei/teslacorelib/blocks/multipart/IBlockPartHitBox.getAabb:()Lnet/minecraft/util/math/AxisAlignedBB;
        //   262: aload_1         /* world */
        //   263: aload_2         /* pos */
        //   264: invokevirtual   net/minecraft/world/World.func_180495_p:(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;
        //   267: dup            
        //   268: ldc_w           "world.getBlockState(pos)"
        //   271: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   274: invokespecial   net/ndrei/teslacorelib/blocks/MultiPartBlock.transform:(Lnet/minecraft/util/math/AxisAlignedBB;Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/util/math/AxisAlignedBB;
        //   277: new             Lnet/ndrei/teslacorelib/blocks/multipart/MultiPartRayTraceResult;
        //   280: dup            
        //   281: aload           part
        //   283: aload           hitBox
        //   285: invokespecial   net/ndrei/teslacorelib/blocks/multipart/MultiPartRayTraceResult.<init>:(Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPart;Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPartHitBox;)V
        //   288: invokespecial   net/ndrei/teslacorelib/blocks/MultiPartBlock.computeTrace:(Lnet/minecraft/util/math/RayTraceResult;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/AxisAlignedBB;Lnet/ndrei/teslacorelib/blocks/multipart/MultiPartRayTraceResult;)Lnet/minecraft/util/math/RayTraceResult;
        //   291: astore          accumulator$iv
        //   293: goto            217
        //   296: aload           accumulator$iv
        //   298: nop            
        //   299: astore          accumulator$iv
        //   301: goto            162
        //   304: aload           accumulator$iv
        //   306: areturn        
        //    StackMapTable: 00 06 FF 00 45 00 0B 07 00 02 07 00 5C 07 00 AA 07 00 D8 07 00 D8 07 00 CE 07 00 97 07 00 85 07 00 85 07 01 1B 07 00 8B 00 00 FB 00 42 FF 00 19 00 0B 07 00 02 07 00 5C 07 00 AA 07 00 D8 07 00 D8 07 00 CE 07 00 97 07 00 85 05 07 01 27 07 00 8B 00 00 FF 00 36 00 11 07 00 02 07 00 5C 07 00 AA 07 00 D8 07 00 D8 07 00 CE 07 00 97 07 00 85 05 07 01 27 07 00 8B 07 00 B2 07 00 95 07 01 27 07 00 85 07 01 27 07 00 8B 00 00 FB 00 4E FF 00 07 00 0B 07 00 02 07 00 5C 07 00 AA 07 00 D8 07 00 D8 07 00 CE 07 00 97 07 00 85 05 07 01 27 07 00 8B 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final RayTraceResult computeTrace(final RayTraceResult lastBest, final BlockPos pos, final Vec3d start, final Vec3d end, final AxisAlignedBB aabb, final MultiPartRayTraceResult info) {
        final RayTraceResult func_185503_a = super.func_185503_a(pos, start, end, aabb);
        if (func_185503_a == null) {
            return lastBest;
        }
        final RayTraceResult next = func_185503_a;
        next.subHit = ((info == null) ? -1 : 42);
        next.hitInfo = info;
        if (lastBest == null) {
            return next;
        }
        final double distLast = lastBest.field_72307_f.func_72436_e(start);
        final double distNext = next.field_72307_f.func_72436_e(start);
        return (distLast > distNext) ? next : lastBest;
    }
    
    @SideOnly(Side.CLIENT)
    @NotNull
    public AxisAlignedBB func_180640_a(@NotNull final IBlockState state, @NotNull final World world, @NotNull final BlockPos pos) {
        Intrinsics.checkParameterIsNotNull((Object)state, "state");
        Intrinsics.checkParameterIsNotNull((Object)world, "world");
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        final RayTraceResult trace = Minecraft.func_71410_x().field_71476_x;
        if (trace == null || trace.subHit < 0 || (Intrinsics.areEqual((Object)pos, (Object)trace.func_178782_a()) ^ true)) {
            final AxisAlignedBB field_185505_j = Block.field_185505_j;
            Intrinsics.checkExpressionValueIsNotNull((Object)field_185505_j, "FULL_BLOCK_AABB");
            return field_185505_j;
        }
        final int mainId = trace.subHit;
        Object hitInfo;
        if (!((hitInfo = trace.hitInfo) instanceof MultiPartRayTraceResult)) {
            hitInfo = null;
        }
        final MultiPartRayTraceResult info = (MultiPartRayTraceResult)hitInfo;
        final AxisAlignedBB aabb = (mainId == 1 && info != null) ? this.transform(info.getHitBox().getAabb(), state) : Block.field_185505_j;
        final AxisAlignedBB func_186670_a = aabb.func_186662_g(0.03125).func_186670_a(pos);
        Intrinsics.checkExpressionValueIsNotNull((Object)func_186670_a, "aabb.grow(1 / 32.0).offset(pos)");
        return func_186670_a;
    }
    
    @Override
    public boolean func_180639_a(@Nullable final World worldIn, @Nullable final BlockPos pos, @Nullable final IBlockState state, @Nullable final EntityPlayer playerIn, @Nullable final EnumHand hand, @Nullable final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (worldIn != null && pos != null && playerIn != null) {
            final RayTraceResult trace = this.rayTrace(worldIn, pos, playerIn, KotlinmagicKt.getHeldItem(playerIn));
            if (trace != null) {
                MultiPartRayTraceResult multiPartRayTraceResult;
                if (trace.subHit == 42) {
                    Object hitInfo;
                    if (!((hitInfo = trace.hitInfo) instanceof MultiPartRayTraceResult)) {
                        hitInfo = null;
                    }
                    multiPartRayTraceResult = (MultiPartRayTraceResult)hitInfo;
                }
                else {
                    multiPartRayTraceResult = null;
                }
                final MultiPartRayTraceResult info = multiPartRayTraceResult;
                if (info != null) {
                    final TileEntity te = worldIn.func_175625_s(pos);
                    if (te instanceof IBlockPartProvider) {
                        final IBlockPartProvider blockPartProvider = (IBlockPartProvider)te;
                        EnumHand main_HAND;
                        if ((main_HAND = hand) == null) {
                            main_HAND = EnumHand.MAIN_HAND;
                        }
                        return blockPartProvider.onPartActivated(playerIn, main_HAND, info.getPart(), info.getHitBox());
                    }
                }
            }
        }
        return super.func_180639_a(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
    }
    
    public MultiPartBlock(@NotNull final String modId, @Nullable final CreativeTabs tab, @NotNull final String registryName, @NotNull final Material material) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)registryName, "registryName");
        Intrinsics.checkParameterIsNotNull((Object)material, "material");
        super(modId, tab, registryName, material);
    }
    
    public static final /* synthetic */ void access$addCollisionBoxToList$s64279661(final BlockPos p0, final AxisAlignedBB p1, final List p2, @javax.annotation.Nullable @Nullable final AxisAlignedBB p3) {
        Block.func_185492_a(p0, p1, p2, p3);
    }
}
