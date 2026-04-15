// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import net.minecraft.client.renderer.texture.TextureMap;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.Nullable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.ResourceLocation;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\rH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000e" }, d2 = { "Lnet/ndrei/teslacorelib/gui/IGuiTexture;", "", "resource", "Lnet/minecraft/util/ResourceLocation;", "getResource", "()Lnet/minecraft/util/ResourceLocation;", "sprite", "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "getSprite", "()Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "bind", "", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "tesla-core-lib" })
public interface IGuiTexture
{
    @NotNull
    ResourceLocation getResource();
    
    @NotNull
    TextureAtlasSprite getSprite();
    
    void bind(@Nullable final BasicTeslaGuiContainer<?> p0);
    
    void bind();
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        @NotNull
        public static TextureAtlasSprite getSprite(final IGuiTexture $this) {
            final Minecraft func_71410_x = Minecraft.func_71410_x();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_71410_x, "Minecraft.getMinecraft()");
            TextureAtlasSprite textureAtlasSprite;
            if ((textureAtlasSprite = func_71410_x.func_147117_R().getTextureExtry($this.getResource().toString())) == null) {
                final Minecraft func_71410_x2 = Minecraft.func_71410_x();
                Intrinsics.checkExpressionValueIsNotNull((Object)func_71410_x2, "Minecraft.getMinecraft()");
                final TextureMap func_147117_R = func_71410_x2.func_147117_R();
                Intrinsics.checkExpressionValueIsNotNull((Object)func_147117_R, "Minecraft.getMinecraft().textureMapBlocks");
                Intrinsics.checkExpressionValueIsNotNull((Object)(textureAtlasSprite = func_147117_R.func_174944_f()), "Minecraft.getMinecraft()\u2026reMapBlocks.missingSprite");
            }
            return textureAtlasSprite;
        }
        
        public static void bind(final IGuiTexture $this, @Nullable final BasicTeslaGuiContainer<?> container) {
            Minecraft field_146297_k;
            Minecraft func_71410_x;
            if (container == null || (func_71410_x = (field_146297_k = container.field_146297_k)) == null) {
                field_146297_k = (func_71410_x = Minecraft.func_71410_x());
            }
            Intrinsics.checkExpressionValueIsNotNull((Object)func_71410_x, "(container?.mc ?: Minecraft.getMinecraft())");
            field_146297_k.func_110434_K().func_110577_a($this.getResource());
        }
        
        public static void bind(final IGuiTexture $this) {
            final Minecraft func_71410_x = Minecraft.func_71410_x();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_71410_x, "Minecraft.getMinecraft()");
            func_71410_x.func_110434_K().func_110577_a($this.getResource());
        }
    }
}
