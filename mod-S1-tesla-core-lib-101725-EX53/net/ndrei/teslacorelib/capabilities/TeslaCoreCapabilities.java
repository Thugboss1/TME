// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.capabilities;

import net.minecraft.inventory.Slot;
import net.ndrei.teslacorelib.containers.BasicTeslaContainer;
import java.util.ArrayList;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.ndrei.teslacorelib.items.TeslaWrench;
import org.jetbrains.annotations.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability$IStorage;
import net.minecraftforge.common.capabilities.CapabilityManager;
import kotlin.jvm.internal.Intrinsics;
import net.ndrei.teslacorelib.capabilities.container.IGuiContainerProvider;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.ndrei.teslacorelib.capabilities.wrench.ITeslaWrenchHandler;
import net.minecraftforge.common.capabilities.Capability;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0004\u0010\u0011\u0012\u0013B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020\u000fR$\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\t¨\u0006\u0014" }, d2 = { "Lnet/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities;", "", "()V", "CAPABILITY_GUI_CONTAINER", "Lnet/minecraftforge/common/capabilities/Capability;", "Lnet/ndrei/teslacorelib/capabilities/container/IGuiContainerProvider;", "getCAPABILITY_GUI_CONTAINER", "()Lnet/minecraftforge/common/capabilities/Capability;", "setCAPABILITY_GUI_CONTAINER", "(Lnet/minecraftforge/common/capabilities/Capability;)V", "CAPABILITY_WRENCH", "Lnet/ndrei/teslacorelib/capabilities/wrench/ITeslaWrenchHandler;", "getCAPABILITY_WRENCH", "setCAPABILITY_WRENCH", "register", "", "CapabilityGuiContainer", "CapabilityWrenchHandler", "DefaultGuiContainer", "DefaultWrenchHandler", "tesla-core-lib" })
public final class TeslaCoreCapabilities
{
    @CapabilityInject(ITeslaWrenchHandler.class)
    @NotNull
    public static Capability<ITeslaWrenchHandler> CAPABILITY_WRENCH;
    @CapabilityInject(IGuiContainerProvider.class)
    @NotNull
    public static Capability<IGuiContainerProvider> CAPABILITY_GUI_CONTAINER;
    public static final TeslaCoreCapabilities INSTANCE;
    
    @NotNull
    public final Capability<ITeslaWrenchHandler> getCAPABILITY_WRENCH() {
        final Capability<ITeslaWrenchHandler> capability_WRENCH = TeslaCoreCapabilities.CAPABILITY_WRENCH;
        if (capability_WRENCH == null) {
            Intrinsics.throwUninitializedPropertyAccessException("CAPABILITY_WRENCH");
        }
        return capability_WRENCH;
    }
    
    public final void setCAPABILITY_WRENCH(@NotNull final Capability<ITeslaWrenchHandler> <set-?>) {
        Intrinsics.checkParameterIsNotNull((Object)<set-?>, "<set-?>");
        TeslaCoreCapabilities.CAPABILITY_WRENCH = <set-?>;
    }
    
    @NotNull
    public final Capability<IGuiContainerProvider> getCAPABILITY_GUI_CONTAINER() {
        final Capability<IGuiContainerProvider> capability_GUI_CONTAINER = TeslaCoreCapabilities.CAPABILITY_GUI_CONTAINER;
        if (capability_GUI_CONTAINER == null) {
            Intrinsics.throwUninitializedPropertyAccessException("CAPABILITY_GUI_CONTAINER");
        }
        return capability_GUI_CONTAINER;
    }
    
    public final void setCAPABILITY_GUI_CONTAINER(@NotNull final Capability<IGuiContainerProvider> <set-?>) {
        Intrinsics.checkParameterIsNotNull((Object)<set-?>, "<set-?>");
        TeslaCoreCapabilities.CAPABILITY_GUI_CONTAINER = <set-?>;
    }
    
    public final void register() {
        CapabilityManager.INSTANCE.register((Class)ITeslaWrenchHandler.class, (Capability$IStorage)new CapabilityWrenchHandler(), (Class)DefaultWrenchHandler.class);
        CapabilityManager.INSTANCE.register((Class)IGuiContainerProvider.class, (Capability$IStorage)new CapabilityGuiContainer(), (Class)DefaultGuiContainer.class);
    }
    
    private TeslaCoreCapabilities() {
    }
    
    static {
        INSTANCE = new TeslaCoreCapabilities();
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J3\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¢\u0006\u0002\u0010\u000eJ-\u0010\u000f\u001a\u0004\u0018\u00010\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\u0010¨\u0006\u0011" }, d2 = { "Lnet/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities$CapabilityWrenchHandler;", "T", "Lnet/ndrei/teslacorelib/capabilities/wrench/ITeslaWrenchHandler;", "Lnet/minecraftforge/common/capabilities/Capability$IStorage;", "()V", "readNBT", "", "capability", "Lnet/minecraftforge/common/capabilities/Capability;", "instance", "side", "Lnet/minecraft/util/EnumFacing;", "nbt", "Lnet/minecraft/nbt/NBTBase;", "(Lnet/minecraftforge/common/capabilities/Capability;Lnet/ndrei/teslacorelib/capabilities/wrench/ITeslaWrenchHandler;Lnet/minecraft/util/EnumFacing;Lnet/minecraft/nbt/NBTBase;)V", "writeNBT", "(Lnet/minecraftforge/common/capabilities/Capability;Lnet/ndrei/teslacorelib/capabilities/wrench/ITeslaWrenchHandler;Lnet/minecraft/util/EnumFacing;)Lnet/minecraft/nbt/NBTBase;", "tesla-core-lib" })
    public static final class CapabilityWrenchHandler<T extends ITeslaWrenchHandler> implements Capability$IStorage<T>
    {
        @Nullable
        public NBTBase writeNBT(@NotNull final Capability<T> capability, @NotNull final T instance, @NotNull final EnumFacing side) {
            Intrinsics.checkParameterIsNotNull((Object)capability, "capability");
            Intrinsics.checkParameterIsNotNull((Object)instance, "instance");
            Intrinsics.checkParameterIsNotNull((Object)side, "side");
            return null;
        }
        
        public void readNBT(@NotNull final Capability<T> capability, @NotNull final T instance, @NotNull final EnumFacing side, @NotNull final NBTBase nbt) {
            Intrinsics.checkParameterIsNotNull((Object)capability, "capability");
            Intrinsics.checkParameterIsNotNull((Object)instance, "instance");
            Intrinsics.checkParameterIsNotNull((Object)side, "side");
            Intrinsics.checkParameterIsNotNull((Object)nbt, "nbt");
        }
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J3\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¢\u0006\u0002\u0010\u000eJ-\u0010\u000f\u001a\u0004\u0018\u00010\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\u0010¨\u0006\u0011" }, d2 = { "Lnet/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities$CapabilityGuiContainer;", "T", "Lnet/ndrei/teslacorelib/capabilities/container/IGuiContainerProvider;", "Lnet/minecraftforge/common/capabilities/Capability$IStorage;", "()V", "readNBT", "", "capability", "Lnet/minecraftforge/common/capabilities/Capability;", "instance", "side", "Lnet/minecraft/util/EnumFacing;", "nbt", "Lnet/minecraft/nbt/NBTBase;", "(Lnet/minecraftforge/common/capabilities/Capability;Lnet/ndrei/teslacorelib/capabilities/container/IGuiContainerProvider;Lnet/minecraft/util/EnumFacing;Lnet/minecraft/nbt/NBTBase;)V", "writeNBT", "(Lnet/minecraftforge/common/capabilities/Capability;Lnet/ndrei/teslacorelib/capabilities/container/IGuiContainerProvider;Lnet/minecraft/util/EnumFacing;)Lnet/minecraft/nbt/NBTBase;", "tesla-core-lib" })
    public static final class CapabilityGuiContainer<T extends IGuiContainerProvider> implements Capability$IStorage<T>
    {
        @Nullable
        public NBTBase writeNBT(@NotNull final Capability<T> capability, @NotNull final T instance, @NotNull final EnumFacing side) {
            Intrinsics.checkParameterIsNotNull((Object)capability, "capability");
            Intrinsics.checkParameterIsNotNull((Object)instance, "instance");
            Intrinsics.checkParameterIsNotNull((Object)side, "side");
            return null;
        }
        
        public void readNBT(@NotNull final Capability<T> capability, @NotNull final T instance, @NotNull final EnumFacing side, @NotNull final NBTBase nbt) {
            Intrinsics.checkParameterIsNotNull((Object)capability, "capability");
            Intrinsics.checkParameterIsNotNull((Object)instance, "instance");
            Intrinsics.checkParameterIsNotNull((Object)side, "side");
            Intrinsics.checkParameterIsNotNull((Object)nbt, "nbt");
        }
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JP\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¨\u0006\u0015" }, d2 = { "Lnet/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities$DefaultWrenchHandler;", "Lnet/ndrei/teslacorelib/capabilities/wrench/ITeslaWrenchHandler;", "()V", "onWrenchUse", "Lnet/minecraft/util/EnumActionResult;", "wrench", "Lnet/ndrei/teslacorelib/items/TeslaWrench;", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "world", "Lnet/minecraft/world/World;", "pos", "Lnet/minecraft/util/math/BlockPos;", "hand", "Lnet/minecraft/util/EnumHand;", "facing", "Lnet/minecraft/util/EnumFacing;", "hitX", "", "hitY", "hitZ", "tesla-core-lib" })
    public static final class DefaultWrenchHandler implements ITeslaWrenchHandler
    {
        @NotNull
        @Override
        public EnumActionResult onWrenchUse(@NotNull final TeslaWrench wrench, @NotNull final EntityPlayer player, @NotNull final World world, @NotNull final BlockPos pos, @NotNull final EnumHand hand, @NotNull final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
            Intrinsics.checkParameterIsNotNull((Object)wrench, "wrench");
            Intrinsics.checkParameterIsNotNull((Object)player, "player");
            Intrinsics.checkParameterIsNotNull((Object)world, "world");
            Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
            Intrinsics.checkParameterIsNotNull((Object)hand, "hand");
            Intrinsics.checkParameterIsNotNull((Object)facing, "facing");
            return EnumActionResult.PASS;
        }
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001e\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\nH\u0016J\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¨\u0006\u0011" }, d2 = { "Lnet/ndrei/teslacorelib/capabilities/TeslaCoreCapabilities$DefaultGuiContainer;", "Lnet/ndrei/teslacorelib/capabilities/container/IGuiContainerProvider;", "()V", "getContainer", "Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;", "id", "", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "getGuiContainer", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "getGuiContainerPieces", "", "Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;", "container", "getSlots", "Lnet/minecraft/inventory/Slot;", "tesla-core-lib" })
    public static final class DefaultGuiContainer implements IGuiContainerProvider
    {
        @NotNull
        @Override
        public List<IGuiContainerPiece> getGuiContainerPieces(@NotNull final BasicTeslaGuiContainer<?> container) {
            Intrinsics.checkParameterIsNotNull((Object)container, "container");
            return new ArrayList<IGuiContainerPiece>();
        }
        
        @NotNull
        @Override
        public List<Slot> getSlots(@NotNull final BasicTeslaContainer<?> container) {
            Intrinsics.checkParameterIsNotNull((Object)container, "container");
            return new ArrayList<Slot>();
        }
        
        @Nullable
        @Override
        public BasicTeslaContainer<?> getContainer(final int id, @NotNull final EntityPlayer player) {
            Intrinsics.checkParameterIsNotNull((Object)player, "player");
            return null;
        }
        
        @Nullable
        @Override
        public BasicTeslaGuiContainer<?> getGuiContainer(final int id, @NotNull final EntityPlayer player) {
            Intrinsics.checkParameterIsNotNull((Object)player, "player");
            return null;
        }
    }
}
