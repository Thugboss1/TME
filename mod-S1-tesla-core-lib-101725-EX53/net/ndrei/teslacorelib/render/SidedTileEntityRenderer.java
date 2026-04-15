// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render;

import java.util.Collection;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J@\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¨\u0006\u0012" }, d2 = { "Lnet/ndrei/teslacorelib/render/SidedTileEntityRenderer;", "Lnet/minecraft/client/renderer/tileentity/TileEntitySpecialRenderer;", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "()V", "isGlobalRenderer", "", "te", "render", "", "x", "", "y", "z", "partialTicks", "", "destroyStage", "", "alpha", "tesla-core-lib" })
public final class SidedTileEntityRenderer extends TileEntitySpecialRenderer<SidedTileEntity>
{
    public static final SidedTileEntityRenderer INSTANCE;
    
    public void render(@NotNull final SidedTileEntity te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        Intrinsics.checkParameterIsNotNull((Object)te, "te");
        final Iterable $receiver$iv = te.getRenderers();
        for (final Object element$iv : $receiver$iv) {
            final TileEntitySpecialRenderer it = (TileEntitySpecialRenderer)element$iv;
            it.func_147497_a(SidedTileEntityRenderer.INSTANCE.field_147501_a);
            it.func_192841_a((TileEntity)te, x, y, z, partialTicks, destroyStage, alpha);
        }
    }
    
    public boolean isGlobalRenderer(@NotNull final SidedTileEntity te) {
        Intrinsics.checkParameterIsNotNull((Object)te, "te");
        final Iterable $receiver$iv = te.getRenderers();
        boolean b;
        if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $receiver$iv) {
                final TileEntitySpecialRenderer it = (TileEntitySpecialRenderer)element$iv;
                if (it.func_188185_a((TileEntity)te)) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    private SidedTileEntityRenderer() {
    }
    
    static {
        INSTANCE = new SidedTileEntityRenderer();
    }
}
