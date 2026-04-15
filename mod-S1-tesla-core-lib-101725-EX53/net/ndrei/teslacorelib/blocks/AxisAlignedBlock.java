// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.blocks;

import net.minecraft.block.BlockHorizontal;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.EnumFacing$Axis;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.ndrei.teslacorelib.UtilsKt;
import net.minecraft.entity.Entity;
import net.minecraft.block.properties.IProperty;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import net.minecraft.block.properties.PropertyDirection;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000  2\u00020\u0001:\u0001 B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0014J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\rH\u0016J:\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J \u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fH\u0016¨\u0006!" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/AxisAlignedBlock;", "Lnet/ndrei/teslacorelib/blocks/RegisteredBlock;", "modId", "", "tab", "Lnet/minecraft/creativetab/CreativeTabs;", "registryName", "material", "Lnet/minecraft/block/material/Material;", "(Ljava/lang/String;Lnet/minecraft/creativetab/CreativeTabs;Ljava/lang/String;Lnet/minecraft/block/material/Material;)V", "createBlockState", "Lnet/minecraft/block/state/BlockStateContainer;", "getMetaFromState", "", "state", "Lnet/minecraft/block/state/IBlockState;", "getStateFromMeta", "meta", "onBlockPlacedBy", "", "world", "Lnet/minecraft/world/World;", "pos", "Lnet/minecraft/util/math/BlockPos;", "placer", "Lnet/minecraft/entity/EntityLivingBase;", "stack", "Lnet/minecraft/item/ItemStack;", "rotateBlock", "", "axis", "Lnet/minecraft/util/EnumFacing;", "Companion", "tesla-core-lib" })
public class AxisAlignedBlock extends RegisteredBlock
{
    @NotNull
    private static final PropertyDirection FACING;
    public static final Companion Companion;
    
    @Override
    public void func_180633_a(@Nullable final World world, @Nullable final BlockPos pos, @Nullable final IBlockState state, @Nullable final EntityLivingBase placer, @Nullable final ItemStack stack) {
        if (world == null) {
            Intrinsics.throwNpe();
        }
        if (pos == null) {
            Intrinsics.throwNpe();
        }
        if (state == null) {
            Intrinsics.throwNpe();
        }
        final IProperty property = (IProperty)AxisAlignedBlock.FACING;
        if (placer == null) {
            Intrinsics.throwNpe();
        }
        world.func_180501_a(pos, state.func_177226_a(property, (Comparable)UtilsKt.getFacingFromEntity(pos, (Entity)placer)), 2);
        super.func_180633_a(world, pos, state, placer, stack);
    }
    
    public boolean rotateBlock(@NotNull final World world, @NotNull final BlockPos pos, @NotNull final EnumFacing axis) {
        Intrinsics.checkParameterIsNotNull((Object)world, "world");
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        Intrinsics.checkParameterIsNotNull((Object)axis, "axis");
        final IBlockState func_180495_p;
        IBlockState state = func_180495_p = world.func_180495_p(pos);
        Intrinsics.checkExpressionValueIsNotNull((Object)func_180495_p, "state");
        if (func_180495_p.func_177230_c() == this) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            state = state.func_177226_a((IProperty)AxisAlignedBlock.FACING, (Comparable)((EnumFacing)state.func_177229_b((IProperty)AxisAlignedBlock.FACING)).func_176746_e());
            world.func_175656_a(pos, state);
            if (tileEntity != null) {
                tileEntity.func_145829_t();
                world.func_175690_a(pos, tileEntity);
            }
            return true;
        }
        return false;
    }
    
    @NotNull
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)AxisAlignedBlock.FACING });
    }
    
    @NotNull
    public IBlockState func_176203_a(final int meta) {
        final EnumFacing func_82600_a;
        EnumFacing enumfacing = func_82600_a = EnumFacing.func_82600_a(meta);
        Intrinsics.checkExpressionValueIsNotNull((Object)func_82600_a, "enumfacing");
        if (func_82600_a.func_176740_k() == EnumFacing$Axis.Y) {
            enumfacing = EnumFacing.NORTH;
        }
        final IBlockState func_177226_a = this.func_176223_P().func_177226_a((IProperty)AxisAlignedBlock.FACING, (Comparable)enumfacing);
        Intrinsics.checkExpressionValueIsNotNull((Object)func_177226_a, "this.defaultState.withPr\u2026Block.FACING, enumfacing)");
        return func_177226_a;
    }
    
    public int func_176201_c(@NotNull final IBlockState state) {
        Intrinsics.checkParameterIsNotNull((Object)state, "state");
        final Comparable func_177229_b = state.func_177229_b((IProperty)AxisAlignedBlock.FACING);
        Intrinsics.checkExpressionValueIsNotNull((Object)func_177229_b, "state.getValue(AxisAlignedBlock.FACING)");
        return ((EnumFacing)func_177229_b).func_176745_a();
    }
    
    public AxisAlignedBlock(@NotNull final String modId, @Nullable final CreativeTabs tab, @NotNull final String registryName, @NotNull final Material material) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)registryName, "registryName");
        Intrinsics.checkParameterIsNotNull((Object)material, "material");
        super(modId, tab, registryName, material);
        final BlockStateContainer field_176227_L = this.field_176227_L;
        Intrinsics.checkExpressionValueIsNotNull((Object)field_176227_L, "this.blockState");
        this.func_180632_j(field_176227_L.func_177621_b().func_177226_a((IProperty)AxisAlignedBlock.FACING, (Comparable)EnumFacing.NORTH));
    }
    
    static {
        Companion = new Companion(null);
        final PropertyDirection field_185512_D = BlockHorizontal.field_185512_D;
        if (field_185512_D == null) {
            Intrinsics.throwNpe();
        }
        FACING = field_185512_D;
    }
    
    @NotNull
    public static final /* synthetic */ PropertyDirection access$getFACING$cp() {
        return AxisAlignedBlock.FACING;
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/AxisAlignedBlock$Companion;", "", "()V", "FACING", "Lnet/minecraft/block/properties/PropertyDirection;", "getFACING", "()Lnet/minecraft/block/properties/PropertyDirection;", "tesla-core-lib" })
    public static final class Companion
    {
        @NotNull
        public final PropertyDirection getFACING() {
            return AxisAlignedBlock.access$getFACING$cp();
        }
        
        private Companion() {
        }
    }
}
