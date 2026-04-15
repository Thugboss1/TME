// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import org.jetbrains.annotations.Nullable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¨\u0006\n" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/IRawFigure;", "Lnet/ndrei/teslacorelib/render/selfrendering/IBakeable;", "clone", "sprite", "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "reTexture", "", "getFaces", "", "Lnet/ndrei/teslacorelib/render/selfrendering/IRawFace;", "tesla-core-lib" })
public interface IRawFigure extends IBakeable
{
    @NotNull
    List<IRawFace> getFaces();
    
    @NotNull
    IRawFigure clone(@Nullable final TextureAtlasSprite p0, final boolean p1);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
    }
}
