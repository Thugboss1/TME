// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.compatibility;

import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import kotlin.Metadata;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "Lnet/ndrei/teslacorelib/compatibility/FontRendererUtil;", "", "()V", "fontRenderer", "Lnet/minecraft/client/gui/FontRenderer;", "getFontRenderer", "()Lnet/minecraft/client/gui/FontRenderer;", "tesla-core-lib" })
public final class FontRendererUtil
{
    public static final FontRendererUtil INSTANCE;
    
    @NotNull
    public final FontRenderer getFontRenderer() {
        final FontRenderer field_71466_p = Minecraft.func_71410_x().field_71466_p;
        Intrinsics.checkExpressionValueIsNotNull((Object)field_71466_p, "Minecraft.getMinecraft().fontRenderer");
        return field_71466_p;
    }
    
    private FontRendererUtil() {
    }
    
    static {
        INSTANCE = new FontRendererUtil();
    }
}
