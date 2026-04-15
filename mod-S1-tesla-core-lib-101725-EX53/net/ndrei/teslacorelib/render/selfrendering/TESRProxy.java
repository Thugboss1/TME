// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.FontRenderer;
import org.jetbrains.annotations.NotNull;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0015" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/TESRProxy;", "", "fontRenderer", "Lnet/minecraft/client/gui/FontRenderer;", "getFontRenderer", "()Lnet/minecraft/client/gui/FontRenderer;", "rendererDispatcher", "Lnet/minecraft/client/renderer/tileentity/TileEntityRendererDispatcher;", "getRendererDispatcher", "()Lnet/minecraft/client/renderer/tileentity/TileEntityRendererDispatcher;", "world", "Lnet/minecraft/world/World;", "getWorld", "()Lnet/minecraft/world/World;", "bindTexture", "", "location", "Lnet/minecraft/util/ResourceLocation;", "setLightmapDisabled", "disabled", "", "tesla-core-lib" })
public interface TESRProxy
{
    @Nullable
    TileEntityRendererDispatcher getRendererDispatcher();
    
    @NotNull
    World getWorld();
    
    @NotNull
    FontRenderer getFontRenderer();
    
    void setLightmapDisabled(final boolean p0);
    
    void bindTexture(@NotNull final ResourceLocation p0);
}
