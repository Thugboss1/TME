// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.capabilities.container;

import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import org.jetbrains.annotations.Nullable;
import net.ndrei.teslacorelib.containers.BasicTeslaContainer;
import org.jetbrains.annotations.NotNull;
import net.minecraft.entity.player.EntityPlayer;
import kotlin.Metadata;
import net.ndrei.teslacorelib.gui.IGuiContainerPiecesProvider;
import net.ndrei.teslacorelib.containers.IContainerSlotsProvider;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u001e\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\u000b" }, d2 = { "Lnet/ndrei/teslacorelib/capabilities/container/IGuiContainerProvider;", "Lnet/ndrei/teslacorelib/containers/IContainerSlotsProvider;", "Lnet/ndrei/teslacorelib/gui/IGuiContainerPiecesProvider;", "getContainer", "Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;", "id", "", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "getGuiContainer", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "tesla-core-lib" })
public interface IGuiContainerProvider extends IContainerSlotsProvider, IGuiContainerPiecesProvider
{
    @Nullable
    BasicTeslaContainer<?> getContainer(final int p0, @NotNull final EntityPlayer p1);
    
    @Nullable
    BasicTeslaGuiContainer<?> getGuiContainer(final int p0, @NotNull final EntityPlayer p1);
}
