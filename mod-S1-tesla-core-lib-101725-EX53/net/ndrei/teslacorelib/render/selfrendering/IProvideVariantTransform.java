// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import net.minecraftforge.common.model.TRSRTransformation;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/IProvideVariantTransform;", "", "getTransform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "variant", "", "tesla-core-lib" })
public interface IProvideVariantTransform
{
    @NotNull
    TRSRTransformation getTransform(@NotNull final String p0);
}
