// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.blocks.multipart;

import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPartProvider;", "", "getParts", "", "Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPart;", "onPartActivated", "", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "hand", "Lnet/minecraft/util/EnumHand;", "part", "hitBox", "Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPartHitBox;", "tesla-core-lib" })
public interface IBlockPartProvider
{
    @NotNull
    List<IBlockPart> getParts();
    
    boolean onPartActivated(@NotNull final EntityPlayer p0, @NotNull final EnumHand p1, @NotNull final IBlockPart p2, @NotNull final IBlockPartHitBox p3);
}
