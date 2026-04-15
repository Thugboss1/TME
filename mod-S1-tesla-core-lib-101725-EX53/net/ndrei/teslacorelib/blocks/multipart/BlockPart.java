// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.blocks.multipart;

import org.jetbrains.annotations.Nullable;
import net.ndrei.teslacorelib.utils.MiscextensionsKt;
import java.awt.Color;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.ArrayList;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ0\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J \u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J0\u0010\"\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0014J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006'" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/multipart/BlockPart;", "Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPart;", "outlineColor", "", "hoverValidOutlineColor", "hoverInvalidOutlineColor", "outlineDepthCheck", "", "(IIIZ)V", "boxes", "", "Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPartHitBox;", "getBoxes", "()Ljava/util/List;", "hitBoxes", "", "getHitBoxes", "getHoverInvalidOutlineColor", "()I", "getHoverValidOutlineColor", "getOutlineColor", "getOutlineDepthCheck", "()Z", "getHoverOutlineColor", "world", "Lnet/minecraft/world/World;", "pos", "Lnet/minecraft/util/math/BlockPos;", "state", "Lnet/minecraft/block/state/IBlockState;", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "stack", "Lnet/minecraft/item/ItemStack;", "isItemValid", "renderOutline", "", "event", "Lnet/minecraftforge/client/event/DrawBlockHighlightEvent;", "tesla-core-lib" })
public abstract class BlockPart implements IBlockPart
{
    @NotNull
    private final List<IBlockPartHitBox> boxes;
    private final int outlineColor;
    private final int hoverValidOutlineColor;
    private final int hoverInvalidOutlineColor;
    private final boolean outlineDepthCheck;
    
    @NotNull
    protected final List<IBlockPartHitBox> getBoxes() {
        return this.boxes;
    }
    
    @NotNull
    @Override
    public List<IBlockPartHitBox> getHitBoxes() {
        return CollectionsKt.toList((Iterable)this.boxes);
    }
    
    @Override
    public int getOutlineColor(@NotNull final World world, @NotNull final BlockPos pos, @NotNull final IBlockState state) {
        Intrinsics.checkParameterIsNotNull((Object)world, "world");
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        Intrinsics.checkParameterIsNotNull((Object)state, "state");
        return this.outlineColor;
    }
    
    @Override
    public int getHoverOutlineColor(@NotNull final World world, @NotNull final BlockPos pos, @NotNull final IBlockState state, @NotNull final EntityPlayer player, @NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)world, "world");
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        Intrinsics.checkParameterIsNotNull((Object)state, "state");
        Intrinsics.checkParameterIsNotNull((Object)player, "player");
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return this.isItemValid(world, pos, state, player, stack) ? this.hoverValidOutlineColor : this.hoverInvalidOutlineColor;
    }
    
    protected boolean isItemValid(@NotNull final World world, @NotNull final BlockPos pos, @NotNull final IBlockState state, @NotNull final EntityPlayer player, @NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)world, "world");
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        Intrinsics.checkParameterIsNotNull((Object)state, "state");
        Intrinsics.checkParameterIsNotNull((Object)player, "player");
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return true;
    }
    
    @Override
    public void renderOutline(@NotNull final DrawBlockHighlightEvent event) {
        Intrinsics.checkParameterIsNotNull((Object)event, "event");
        OutlineRenderUtil.INSTANCE.renderDefaultOutline(event, this);
    }
    
    protected final int getOutlineColor() {
        return this.outlineColor;
    }
    
    protected final int getHoverValidOutlineColor() {
        return this.hoverValidOutlineColor;
    }
    
    protected final int getHoverInvalidOutlineColor() {
        return this.hoverInvalidOutlineColor;
    }
    
    @Override
    public boolean getOutlineDepthCheck() {
        return this.outlineDepthCheck;
    }
    
    public BlockPart(final int outlineColor, final int hoverValidOutlineColor, final int hoverInvalidOutlineColor, final boolean outlineDepthCheck) {
        this.outlineColor = outlineColor;
        this.hoverValidOutlineColor = hoverValidOutlineColor;
        this.hoverInvalidOutlineColor = hoverInvalidOutlineColor;
        this.outlineDepthCheck = outlineDepthCheck;
        this.boxes = new ArrayList<IBlockPartHitBox>();
    }
    
    public BlockPart() {
        this(0, 0, 0, false, 15, null);
    }
    
    @Override
    public boolean canBeHitWith(@NotNull final World world, @NotNull final BlockPos pos, @NotNull final IBlockState state, @Nullable final EntityPlayer player, @NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)world, "world");
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        Intrinsics.checkParameterIsNotNull((Object)state, "state");
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return DefaultImpls.canBeHitWith(this, world, pos, state, player, stack);
    }
}
