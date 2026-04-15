// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import org.jetbrains.annotations.Nullable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.ResourceLocation;
import kotlin.Metadata;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tj\u0002\b\n¨\u0006\u000b" }, d2 = { "Lnet/ndrei/teslacorelib/gui/GuiTexture;", "", "Lnet/ndrei/teslacorelib/gui/IGuiTexture;", "path", "", "(Ljava/lang/String;ILjava/lang/String;)V", "resource", "Lnet/minecraft/util/ResourceLocation;", "getResource", "()Lnet/minecraft/util/ResourceLocation;", "BASIC_MACHINES", "tesla-core-lib" })
public enum GuiTexture implements IGuiTexture
{
    BASIC_MACHINES("textures/gui/basic-machine.png");
    
    @NotNull
    private final ResourceLocation resource;
    
    @NotNull
    @Override
    public ResourceLocation getResource() {
        return this.resource;
    }
    
    protected GuiTexture(final String path) {
        Intrinsics.checkParameterIsNotNull((Object)path, "path");
        super($enum_name_or_ordinal$0, $enum_name_or_ordinal$1);
        this.resource = new ResourceLocation("teslacorelib", path);
    }
    
    @NotNull
    @Override
    public TextureAtlasSprite getSprite() {
        return DefaultImpls.getSprite(this);
    }
    
    @Override
    public void bind(@Nullable final BasicTeslaGuiContainer<?> container) {
        DefaultImpls.bind(this, container);
    }
    
    @Override
    public void bind() {
        DefaultImpls.bind(this);
    }
}
