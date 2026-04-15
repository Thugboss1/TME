// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items;

import org.jetbrains.annotations.NotNull;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.ndrei.teslacorelib.capabilities.TeslaCoreCapabilities;
import kotlin.TypeCastException;
import net.ndrei.teslacorelib.capabilities.wrench.ITeslaWrenchHandler;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import kotlin.Metadata;
import net.ndrei.teslacorelib.annotations.AutoRegisterItem;

@AutoRegisterItem(configFlags = {})
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JR\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¨\u0006\u0013" }, d2 = { "Lnet/ndrei/teslacorelib/items/TeslaWrench;", "Lnet/ndrei/teslacorelib/items/CoreItem;", "()V", "onItemUseFirst", "Lnet/minecraft/util/EnumActionResult;", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "worldIn", "Lnet/minecraft/world/World;", "pos", "Lnet/minecraft/util/math/BlockPos;", "facing", "Lnet/minecraft/util/EnumFacing;", "hitX", "", "hitY", "hitZ", "hand", "Lnet/minecraft/util/EnumHand;", "tesla-core-lib" })
public final class TeslaWrench extends CoreItem
{
    public static final TeslaWrench INSTANCE;
    
    @NotNull
    public EnumActionResult onItemUseFirst(@Nullable final EntityPlayer player, @Nullable final World worldIn, @Nullable final BlockPos pos, @Nullable final EnumFacing facing, final float hitX, final float hitY, final float hitZ, @Nullable final EnumHand hand) {
        EnumActionResult result = EnumActionResult.PASS;
        if (worldIn == null) {
            Intrinsics.throwNpe();
        }
        if (pos == null) {
            Intrinsics.throwNpe();
        }
        final IBlockState func_180495_p;
        final IBlockState state = func_180495_p = worldIn.func_180495_p(pos);
        Intrinsics.checkExpressionValueIsNotNull((Object)func_180495_p, "state");
        if (func_180495_p.func_177230_c() instanceof ITeslaWrenchHandler) {
            final Block func_177230_c = state.func_177230_c();
            if (func_177230_c == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ndrei.teslacorelib.capabilities.wrench.ITeslaWrenchHandler");
            }
            final ITeslaWrenchHandler teslaWrenchHandler = (ITeslaWrenchHandler)func_177230_c;
            if (player == null) {
                Intrinsics.throwNpe();
            }
            if (hand == null) {
                Intrinsics.throwNpe();
            }
            if (facing == null) {
                Intrinsics.throwNpe();
            }
            result = teslaWrenchHandler.onWrenchUse(this, player, worldIn, pos, hand, facing, hitX, hitY, hitZ);
        }
        if (result == EnumActionResult.PASS) {
            final TileEntity entity = worldIn.func_175625_s(pos);
            if (entity != null && entity.hasCapability((Capability)TeslaCoreCapabilities.INSTANCE.getCAPABILITY_WRENCH(), facing)) {
                final Object capability = entity.getCapability((Capability)TeslaCoreCapabilities.INSTANCE.getCAPABILITY_WRENCH(), facing);
                if (capability == null) {
                    Intrinsics.throwNpe();
                }
                final ITeslaWrenchHandler teslaWrenchHandler2 = (ITeslaWrenchHandler)capability;
                if (player == null) {
                    Intrinsics.throwNpe();
                }
                if (hand == null) {
                    Intrinsics.throwNpe();
                }
                if (facing == null) {
                    Intrinsics.throwNpe();
                }
                result = teslaWrenchHandler2.onWrenchUse(this, player, worldIn, pos, hand, facing, hitX, hitY, hitZ);
            }
        }
        return result;
    }
    
    private TeslaWrench() {
        super("wrench");
    }
    
    static {
        (INSTANCE = new TeslaWrench()).func_77625_d(1);
    }
}
