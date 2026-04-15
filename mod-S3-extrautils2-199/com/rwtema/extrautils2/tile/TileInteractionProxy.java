// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.google.common.collect.UnmodifiableIterator;
import com.rwtema.extrautils2.gui.backend.WidgetBase;
import java.util.function.Consumer;
import com.rwtema.extrautils2.gui.backend.UpDownIntSelector;
import com.rwtema.extrautils2.gui.backend.WidgetText;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import com.rwtema.extrautils2.gui.backend.WidgetTextData;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.google.common.collect.ImmutableSet;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import javax.annotation.Nonnull;
import net.minecraftforge.common.util.INBTSerializable;
import java.util.Map;
import com.google.common.collect.ImmutableMap;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.rwtema.extrautils2.particles.PacketParticleSplineCurve;
import com.rwtema.extrautils2.utils.helpers.VecHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nullable;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Optional;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraftforge.common.capabilities.Capability;
import java.util.Set;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import java.util.function.BiConsumer;
import net.minecraft.util.math.BlockPos;
import java.util.function.Function;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraft.util.ITickable;

public class TileInteractionProxy extends TilePower implements ITickable, IRemoteTarget, IDynamicHandler
{
    public static final Function<BlockPos, Integer> GET_X;
    public static final Function<BlockPos, Integer> GET_Y;
    public static final Function<BlockPos, Integer> GET_Z;
    public static final BiConsumer<NBTSerializable.NBTMutableBlockPos, Integer> SET_POS_X;
    public static final BiConsumer<NBTSerializable.NBTMutableBlockPos, Integer> SET_POS_Y;
    public static final BiConsumer<NBTSerializable.NBTMutableBlockPos, Integer> SET_POS_Z;
    public static final Set<Capability<?>> VALID_CAPS;
    public NBTSerializable.NBTMutableBlockPos targetA;
    public NBTSerializable.NBTMutableBlockPos targetB;
    public NBTSerializable.NBTMutableBlockPos currentPos;
    public NBTSerializable.Float power;
    boolean searching;
    long time;
    
    public TileInteractionProxy() {
        this.targetA = this.registerNBT("target_a", new NBTSerializable.NBTMutableBlockPos());
        this.targetB = this.registerNBT("target_b", new NBTSerializable.NBTMutableBlockPos());
        this.currentPos = this.registerNBT("pos", new NBTSerializable.NBTMutableBlockPos());
        this.power = this.registerNBT("power", new NBTSerializable.Float(0.0f));
        this.time = -1L;
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    public float getPower() {
        return this.power.value;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final long totalWorldTime = this.field_145850_b.func_82737_E();
        if (totalWorldTime != this.time && totalWorldTime % 20L == 0L) {
            this.time = totalWorldTime;
            this.nextPos();
            this.markForUpdate();
            CompatHelper.notifyNeighbours(this.field_145850_b, this.field_174879_c, this.func_145838_q());
            this.func_70296_d();
            this.power.value = (float)(Math.abs(this.currentPos.func_177958_n()) + Math.abs(this.currentPos.func_177956_o()) + Math.abs(this.currentPos.func_177952_p()));
        }
    }
    
    @Nullable
    public Optional<Pair<World, BlockPos>> getTargetPos() {
        if (!this.active) {
            return Optional.empty();
        }
        this.verifyPos();
        if (this.currentPos.equals(BlockPos.field_177992_a)) {
            return Optional.empty();
        }
        return Optional.of(Pair.of((Object)this.field_145850_b, (Object)this.func_174877_v().func_177971_a((Vec3i)this.currentPos)));
    }
    
    public void verifyPos() {
        this.currentPos.func_181079_c(MathHelper.func_76125_a(this.currentPos.func_177958_n(), Math.min(this.targetA.func_177958_n(), this.targetB.func_177958_n()), Math.max(this.targetA.func_177958_n(), this.targetB.func_177958_n())), MathHelper.func_76125_a(this.currentPos.func_177956_o(), Math.min(this.targetA.func_177956_o(), this.targetB.func_177956_o()), Math.max(this.targetA.func_177956_o(), this.targetB.func_177956_o())), MathHelper.func_76125_a(this.currentPos.func_177952_p(), Math.min(this.targetA.func_177952_p(), this.targetB.func_177952_p()), Math.max(this.targetA.func_177952_p(), this.targetB.func_177952_p())));
    }
    
    public void nextPos() {
        this.verifyPos();
        if (this.tryAdvance(TileInteractionProxy.GET_X, TileInteractionProxy.SET_POS_X) && this.tryAdvance(TileInteractionProxy.GET_Z, TileInteractionProxy.SET_POS_Z)) {
            this.tryAdvance(TileInteractionProxy.GET_Y, TileInteractionProxy.SET_POS_Y);
        }
    }
    
    public boolean tryAdvance(final Function<BlockPos, Integer> getter, final BiConsumer<NBTSerializable.NBTMutableBlockPos, Integer> setter) {
        int t = getter.apply((BlockPos)this.currentPos);
        if (--t < getter.apply((BlockPos)this.targetA) && t < getter.apply((BlockPos)this.targetB)) {
            t = Math.max(getter.apply((BlockPos)this.targetA), getter.apply((BlockPos)this.targetB));
            setter.accept(this.currentPos, t);
            return true;
        }
        setter.accept(this.currentPos, t);
        return false;
    }
    
    public void onSuccessfulInteract(final World world, final BlockPos pos, final EnumFacing side, final boolean success) {
        final int VELOCITY = -8;
        if (success && world == this.func_145831_w()) {
            final Vec3d start = new Vec3d((Vec3i)this.func_174877_v()).func_72441_c(0.5, 0.5, 0.5);
            final Vec3d startVel = VecHelper.addSide(Vec3d.field_186680_a, side.func_176734_d(), 8.0);
            NetworkHandler.sendToAllAround(new PacketParticleSplineCurve(start, new Vec3d((Vec3i)pos).func_72441_c(0.5, 0.5, 0.5), startVel, VecHelper.addSide(Vec3d.field_186680_a, side, -4.0), -7539486), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 40.0));
        }
    }
    
    @Nullable
    public NBTTagCompound getSaveInfo() {
        return NBTSerializable.saveData(new NBTTagCompound(), (Map<String, INBTSerializable>)ImmutableMap.builder().put((Object)"targetA", (Object)this.targetA).put((Object)"targetB", (Object)this.targetB).build());
    }
    
    public void loadSaveInfo(@Nonnull final NBTTagCompound tag) {
        NBTSerializable.loadData(tag, (Map<String, INBTSerializable>)ImmutableMap.builder().put((Object)"targetA", (Object)this.targetA).put((Object)"targetB", (Object)this.targetB).build());
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        super.addToDescriptionPacket(packet);
        packet.writeVarInt(this.targetA.func_177958_n());
        packet.writeVarInt(this.targetA.func_177956_o());
        packet.writeVarInt(this.targetA.func_177952_p());
        packet.writeVarInt(this.targetB.func_177958_n());
        packet.writeVarInt(this.targetB.func_177956_o());
        packet.writeVarInt(this.targetB.func_177952_p());
        packet.writeVarInt(this.currentPos.func_177958_n());
        packet.writeVarInt(this.currentPos.func_177956_o());
        packet.writeVarInt(this.currentPos.func_177952_p());
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        super.handleDescriptionPacket(packet);
        this.targetA.func_181079_c(packet.readVarInt(), packet.readVarInt(), packet.readVarInt());
        this.targetB.func_181079_c(packet.readVarInt(), packet.readVarInt(), packet.readVarInt());
        this.currentPos.func_181079_c(packet.readVarInt(), packet.readVarInt(), packet.readVarInt());
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerInteractionProxy(this);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (this.searching || this.field_145850_b.field_72995_K || !TileInteractionProxy.VALID_CAPS.contains(capability)) {
            return null;
        }
        final BlockPos add = this.func_174877_v().func_177971_a((Vec3i)this.currentPos);
        if (this.func_174877_v().equals((Object)add) || !this.field_145850_b.func_175667_e(add)) {
            return null;
        }
        final TileEntity tileEntity = this.field_145850_b.func_175625_s(add);
        if (tileEntity == null) {
            return null;
        }
        try {
            this.searching = true;
            return (T)(tileEntity.hasCapability((Capability)capability, facing) ? tileEntity.getCapability((Capability)capability, facing) : null);
        }
        finally {
            this.searching = false;
        }
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        return this.getCapability(capability, facing) != null;
    }
    
    static {
        GET_X = Vec3i::func_177958_n;
        GET_Y = Vec3i::func_177956_o;
        GET_Z = Vec3i::func_177952_p;
        SET_POS_X = NBTSerializable.NBTMutableBlockPos::setPosX;
        SET_POS_Y = NBTSerializable.NBTMutableBlockPos::setPosY;
        SET_POS_Z = NBTSerializable.NBTMutableBlockPos::setPosZ;
        VALID_CAPS = (Set)ImmutableSet.of((Object)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (Object)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (Object)CapabilityEnergy.ENERGY);
    }
    
    public static class ContainerInteractionProxy extends DynamicContainerTile
    {
        public ContainerInteractionProxy(final TileInteractionProxy tile) {
            super(tile);
            this.addTitle(tile);
            this.crop();
            this.addWidget(new WidgetTextData(5, this.height, 152) {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    packet.writeBlockPos(tile.func_174877_v());
                }
                
                @Override
                protected String constructText(final XUPacketBuffer packet) {
                    final BlockPos blockPos = packet.readBlockPos();
                    return Lang.translateArgs("Origin: [%s, %s, %s]", StringHelper.format(blockPos.func_177958_n()), StringHelper.format(blockPos.func_177956_o()), StringHelper.format(blockPos.func_177952_p()));
                }
            });
            this.crop();
            this.addWidget(new WidgetTextData(5, this.height, 152) {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    packet.writeBlockPos(tile.func_174877_v().func_177971_a((Vec3i)tile.currentPos));
                }
                
                @Override
                protected String constructText(final XUPacketBuffer packet) {
                    final BlockPos blockPos = packet.readBlockPos();
                    return Lang.translateArgs("Scanning: [%s, %s, %s]", StringHelper.format(blockPos.func_177958_n()), StringHelper.format(blockPos.func_177956_o()), StringHelper.format(blockPos.func_177952_p()));
                }
            });
            this.crop(5);
            final int w = 45;
            for (final NBTSerializable.NBTMutableBlockPos mutableBlockPos : ImmutableList.of((Object)tile.targetA, (Object)tile.targetB)) {
                int x = 4;
                this.addWidget(new WidgetText(x, this.height, (tile.targetA == mutableBlockPos) ? Lang.translate("Block Range Start") : Lang.translate("Block Range End")));
                this.crop();
                for (final Pair<Function<BlockPos, Integer>, BiConsumer<NBTSerializable.NBTMutableBlockPos, Integer>> pair : ImmutableList.of((Object)Pair.of((Object)TileInteractionProxy.GET_X, (Object)TileInteractionProxy.SET_POS_X), (Object)Pair.of((Object)TileInteractionProxy.GET_Y, (Object)TileInteractionProxy.SET_POS_Y), (Object)Pair.of((Object)TileInteractionProxy.GET_Z, (Object)TileInteractionProxy.SET_POS_Z))) {
                    new UpDownIntSelector(x, this.height, w) {
                        @Override
                        public int getValue() {
                            return ((Function)pair.getLeft()).apply(mutableBlockPos);
                        }
                        
                        @Override
                        public void setValue(final int val) {
                            ((BiConsumer)pair.getRight()).accept(mutableBlockPos, val);
                        }
                    }.forEach(this::addWidget);
                    x += w + 4;
                }
                this.crop();
                this.height += 8;
            }
            this.crop();
            this.validate();
        }
    }
}
