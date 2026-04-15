// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.blocks.multipart;

import net.ndrei.teslacorelib.utils.MiscextensionsKt;
import java.awt.Color;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J2\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J0\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J \u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u001d" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPart;", "", "hitBoxes", "", "Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPartHitBox;", "getHitBoxes", "()Ljava/util/List;", "outlineDepthCheck", "", "getOutlineDepthCheck", "()Z", "canBeHitWith", "world", "Lnet/minecraft/world/World;", "pos", "Lnet/minecraft/util/math/BlockPos;", "state", "Lnet/minecraft/block/state/IBlockState;", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "stack", "Lnet/minecraft/item/ItemStack;", "getHoverOutlineColor", "", "getOutlineColor", "renderOutline", "", "event", "Lnet/minecraftforge/client/event/DrawBlockHighlightEvent;", "tesla-core-lib" })
public interface IBlockPart
{
    @NotNull
    List<IBlockPartHitBox> getHitBoxes();
    
    boolean canBeHitWith(@NotNull final World p0, @NotNull final BlockPos p1, @NotNull final IBlockState p2, @Nullable final EntityPlayer p3, @NotNull final ItemStack p4);
    
    boolean getOutlineDepthCheck();
    
    int getOutlineColor(@NotNull final World p0, @NotNull final BlockPos p1, @NotNull final IBlockState p2);
    
    int getHoverOutlineColor(@NotNull final World p0, @NotNull final BlockPos p1, @NotNull final IBlockState p2, @NotNull final EntityPlayer p3, @NotNull final ItemStack p4);
    
    void renderOutline(@NotNull final DrawBlockHighlightEvent p0);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static boolean canBeHitWith(final IBlockPart $this, @NotNull final World world, @NotNull final BlockPos pos, @NotNull final IBlockState state, @Nullable final EntityPlayer player, @NotNull final ItemStack stack) {
            Intrinsics.checkParameterIsNotNull((Object)world, "world");
            Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
            Intrinsics.checkParameterIsNotNull((Object)state, "state");
            Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
            return true;
        }
        
        public static boolean getOutlineDepthCheck(final IBlockPart $this) {
            return true;
        }
        
        public static int getOutlineColor(final IBlockPart $this, @NotNull final World world, @NotNull final BlockPos pos, @NotNull final IBlockState state) {
            Intrinsics.checkParameterIsNotNull((Object)world, "world");
            Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
            Intrinsics.checkParameterIsNotNull((Object)state, "state");
            final Color black = Color.BLACK;
            Intrinsics.checkExpressionValueIsNotNull((Object)black, "Color.BLACK");
            return MiscextensionsKt.withAlpha(black, 0.4f).getRGB();
        }
        
        public static int getHoverOutlineColor(final IBlockPart $this, @NotNull final World world, @NotNull final BlockPos pos, @NotNull final IBlockState state, @NotNull final EntityPlayer player, @NotNull final ItemStack stack) {
            Intrinsics.checkParameterIsNotNull((Object)world, "world");
            Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
            Intrinsics.checkParameterIsNotNull((Object)state, "state");
            Intrinsics.checkParameterIsNotNull((Object)player, "player");
            Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
            final Color blue = Color.BLUE;
            Intrinsics.checkExpressionValueIsNotNull((Object)blue, "Color.BLUE");
            return MiscextensionsKt.withAlpha(blue, 0.75f).getRGB();
        }
    }
}
