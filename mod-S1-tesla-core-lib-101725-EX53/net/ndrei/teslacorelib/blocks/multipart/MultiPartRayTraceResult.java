// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.blocks.multipart;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/multipart/MultiPartRayTraceResult;", "", "part", "Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPart;", "hitBox", "Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPartHitBox;", "(Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPart;Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPartHitBox;)V", "getHitBox", "()Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPartHitBox;", "getPart", "()Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPart;", "tesla-core-lib" })
public final class MultiPartRayTraceResult
{
    @NotNull
    private final IBlockPart part;
    @NotNull
    private final IBlockPartHitBox hitBox;
    
    @NotNull
    public final IBlockPart getPart() {
        return this.part;
    }
    
    @NotNull
    public final IBlockPartHitBox getHitBox() {
        return this.hitBox;
    }
    
    public MultiPartRayTraceResult(@NotNull final IBlockPart part, @NotNull final IBlockPartHitBox hitBox) {
        Intrinsics.checkParameterIsNotNull((Object)part, "part");
        Intrinsics.checkParameterIsNotNull((Object)hitBox, "hitBox");
        this.part = part;
        this.hitBox = hitBox;
    }
}
