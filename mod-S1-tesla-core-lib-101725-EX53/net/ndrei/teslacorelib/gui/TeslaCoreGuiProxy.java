// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import org.jetbrains.annotations.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.ndrei.teslacorelib.capabilities.container.IGuiContainerProvider;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.ndrei.teslacorelib.capabilities.TeslaCoreCapabilities;
import net.minecraft.util.math.BlockPos;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import net.minecraft.entity.player.EntityPlayer;
import kotlin.Metadata;
import net.minecraftforge.fml.common.network.IGuiHandler;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J:\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016J:\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¨\u0006\u000f" }, d2 = { "Lnet/ndrei/teslacorelib/gui/TeslaCoreGuiProxy;", "Lnet/minecraftforge/fml/common/network/IGuiHandler;", "()V", "getClientGuiElement", "", "id", "", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "world", "Lnet/minecraft/world/World;", "x", "y", "z", "getServerGuiElement", "tesla-core-lib" })
public final class TeslaCoreGuiProxy implements IGuiHandler
{
    @Nullable
    public Object getServerGuiElement(final int id, @NotNull final EntityPlayer player, @NotNull final World world, final int x, final int y, final int z) {
        Intrinsics.checkParameterIsNotNull((Object)player, "player");
        Intrinsics.checkParameterIsNotNull((Object)world, "world");
        final BlockPos pos = new BlockPos(x, y, z);
        final TileEntity te = world.func_175625_s(pos);
        if (te != null && te.hasCapability((Capability)TeslaCoreCapabilities.INSTANCE.getCAPABILITY_GUI_CONTAINER(), (EnumFacing)null)) {
            final IGuiContainerProvider provider = (IGuiContainerProvider)te.getCapability((Capability)TeslaCoreCapabilities.INSTANCE.getCAPABILITY_GUI_CONTAINER(), (EnumFacing)null);
            if (provider != null) {
                return provider.getContainer(id, player);
            }
        }
        return null;
    }
    
    @Nullable
    public Object getClientGuiElement(final int id, @NotNull final EntityPlayer player, @NotNull final World world, final int x, final int y, final int z) {
        Intrinsics.checkParameterIsNotNull((Object)player, "player");
        Intrinsics.checkParameterIsNotNull((Object)world, "world");
        final BlockPos pos = new BlockPos(x, y, z);
        final TileEntity te = world.func_175625_s(pos);
        if (te != null && te.hasCapability((Capability)TeslaCoreCapabilities.INSTANCE.getCAPABILITY_GUI_CONTAINER(), (EnumFacing)null)) {
            final IGuiContainerProvider provider = (IGuiContainerProvider)te.getCapability((Capability)TeslaCoreCapabilities.INSTANCE.getCAPABILITY_GUI_CONTAINER(), (EnumFacing)null);
            if (provider != null) {
                return provider.getGuiContainer(id, player);
            }
        }
        return null;
    }
}
