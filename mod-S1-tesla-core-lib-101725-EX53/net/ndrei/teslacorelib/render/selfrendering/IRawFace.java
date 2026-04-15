// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import org.jetbrains.annotations.Nullable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.EnumFacing;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0012\u001a\u00020\u0000H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u00020\rX¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/IRawFace;", "", "face", "Lnet/minecraft/util/EnumFacing;", "getFace", "()Lnet/minecraft/util/EnumFacing;", "sprite", "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "getSprite", "()Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "setSprite", "(Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;)V", "tintIndex", "", "getTintIndex", "()I", "setTintIndex", "(I)V", "clone", "tesla-core-lib" })
public interface IRawFace
{
    @NotNull
    EnumFacing getFace();
    
    @Nullable
    TextureAtlasSprite getSprite();
    
    void setSprite(@Nullable final TextureAtlasSprite p0);
    
    int getTintIndex();
    
    void setTintIndex(final int p0);
    
    @NotNull
    IRawFace clone();
}
