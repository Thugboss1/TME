// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.annotations;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import net.minecraftforge.fml.common.ModContainer;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¨\u0006\u0006" }, d2 = { "processPreInitAnnotations", "", "asm", "Lnet/minecraftforge/fml/common/discovery/ASMDataTable;", "container", "Lnet/minecraftforge/fml/common/ModContainer;", "tesla-core-lib" })
public final class AnnotationPreInitHandlerKt
{
    public static final void processPreInitAnnotations(@NotNull final ASMDataTable asm, @Nullable final ModContainer container) {
        Intrinsics.checkParameterIsNotNull((Object)asm, "asm");
        AutoRegisterFluidHandler.INSTANCE.process(asm, container);
        AnnotationPreInitHandlerHandlerHandler.INSTANCE.process(asm, container);
    }
}
