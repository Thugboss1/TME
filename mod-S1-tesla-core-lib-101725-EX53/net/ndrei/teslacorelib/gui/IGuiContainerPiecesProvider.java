// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006H&¨\u0006\u0007" }, d2 = { "Lnet/ndrei/teslacorelib/gui/IGuiContainerPiecesProvider;", "", "getGuiContainerPieces", "", "Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "tesla-core-lib" })
public interface IGuiContainerPiecesProvider
{
    @NotNull
    List<IGuiContainerPiece> getGuiContainerPieces(@NotNull final BasicTeslaGuiContainer<?> p0);
}
