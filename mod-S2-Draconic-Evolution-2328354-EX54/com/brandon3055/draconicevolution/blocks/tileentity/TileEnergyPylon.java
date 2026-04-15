// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import java.util.Collections;
import com.brandon3055.brandonscore.lib.EnergyHandlerWrapper;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.common.capabilities.Capability;
import com.brandon3055.draconicevolution.integration.computers.ArgHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Random;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.machines.EnergyPylon;
import net.minecraft.init.Blocks;
import java.util.Iterator;
import com.brandon3055.draconicevolution.DEFeatures;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import com.brandon3055.brandonscore.blocks.TileEnergyBase;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.Vec3I;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedByte;
import com.brandon3055.brandonscore.lib.datamanager.ManagedVec3I;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.draconicevolution.integration.funkylocomotion.IMovableStructure;
import com.brandon3055.draconicevolution.integration.computers.IDEPeripheral;
import com.brandon3055.draconicevolution.api.IExtendedRFStorage;
import net.minecraft.util.ITickable;
import cofh.redstoneflux.api.IEnergyProvider;
import cofh.redstoneflux.api.IEnergyReceiver;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public class TileEnergyPylon extends TileBCBase implements IEnergyReceiver, IEnergyProvider, ITickable, IMultiBlockPart, IExtendedRFStorage, IDEPeripheral, IMovableStructure
{
    public final ManagedBool isOutputMode;
    public final ManagedBool structureValid;
    public final ManagedVec3I coreOffset;
    public final ManagedBool sphereOnTop;
    private final ManagedBool hasCoreLock;
    private final ManagedByte particleRate;
    private TileEnergyStorageCore core;
    private int coreSelection;
    private int tick;
    private int lastCompOverride;
    
    public TileEnergyPylon() {
        this.isOutputMode = (ManagedBool)this.register("isOutputMode", (IManagedData)new ManagedBool(false)).syncViaTile().trigerUpdate().saveToTile().finish();
        this.structureValid = (ManagedBool)this.register("structureValid", (IManagedData)new ManagedBool(false)).syncViaTile().trigerUpdate().saveToTile().finish();
        this.coreOffset = (ManagedVec3I)this.register("coreOffset", (IManagedData)new ManagedVec3I(new Vec3I(0, -1, 0))).syncViaTile().saveToTile().finish();
        this.sphereOnTop = (ManagedBool)this.register("sphereOnTop", (IManagedData)new ManagedBool(true)).syncViaTile().saveToTile().finish();
        this.hasCoreLock = (ManagedBool)this.register("hasCoreLock", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().finish();
        this.particleRate = (ManagedByte)this.register("particleRate", (IManagedData)new ManagedByte(0)).syncViaTile().saveToTile().finish();
        this.core = null;
        this.coreSelection = 0;
        this.tick = 0;
        this.lastCompOverride = 0;
        this.setShouldRefreshOnBlockChange();
    }
    
    public void func_73660_a() {
        super.update();
        if (!this.structureValid.value || !this.hasCoreLock.value || this.getCore() == null || !this.getCore().active.value) {
            return;
        }
        if (this.tick++ % 10 == 0 && this.getExtendedCapacity() > 0L) {
            this.updateComparators();
        }
        if (!this.field_145850_b.field_72995_K && this.isOutputMode.value) {
            final int extracted = this.getCore().extractEnergy(TileEnergyBase.sendEnergyToAll((IBlockAccess)this.field_145850_b, this.field_174879_c, this.getEnergyStored(null)), false);
            if (extracted > 0) {
                this.particleRate.value = (byte)Math.min(20, (extracted < 500 && extracted > 0) ? 1 : (extracted / 500));
            }
        }
        if (this.field_145850_b.field_72995_K) {
            this.spawnParticles();
        }
        if (!this.field_145850_b.field_72995_K && (this.particleRate.value > 1 || (this.particleRate.value > 0 && this.field_145850_b.field_73012_v.nextInt(2) == 0))) {
            final ManagedByte particleRate = this.particleRate;
            particleRate.value -= 2;
        }
    }
    
    public void updateComparators() {
        final int cOut = (int)(this.getExtendedStorage() / (double)this.getExtendedCapacity() * 15.0);
        if (cOut != this.lastCompOverride) {
            this.lastCompOverride = cOut;
            this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), true);
        }
    }
    
    private TileEnergyStorageCore getCore() {
        if (this.hasCoreLock.value) {
            final BlockPos corePos = this.field_174879_c.func_177973_b((Vec3i)this.coreOffset.vec.getPos());
            final Chunk coreChunk = this.field_145850_b.func_175726_f(corePos);
            if (!coreChunk.func_177410_o()) {
                return this.core = null;
            }
            final TileEntity tileAtPos = coreChunk.func_177424_a(corePos, Chunk.EnumCreateEntityType.CHECK);
            if (tileAtPos == null || this.core == null || tileAtPos != this.core) {
                final TileEntity tile = this.field_145850_b.func_175625_s(corePos);
                if (tile instanceof TileEnergyStorageCore) {
                    this.core = (TileEnergyStorageCore)tile;
                }
                else {
                    this.core = null;
                    this.hasCoreLock.value = false;
                }
            }
        }
        return this.core;
    }
    
    private List<TileEnergyStorageCore> findActiveCores() {
        final List<TileEnergyStorageCore> list = new LinkedList<TileEnergyStorageCore>();
        final int yMod = this.sphereOnTop.value ? 18 : -18;
        final int range = 18;
        final Iterable<BlockPos> positions = BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-range, -range + yMod, -range), this.field_174879_c.func_177982_a(range, range + yMod, range));
        for (final BlockPos blockPos : positions) {
            if (this.field_145850_b.func_180495_p(blockPos).func_177230_c() == DEFeatures.energyStorageCore) {
                final TileEntity tile = this.field_145850_b.func_175625_s(blockPos);
                if (!(tile instanceof TileEnergyStorageCore) || !((TileEnergyStorageCore)tile).active.value) {
                    continue;
                }
                list.add((TileEnergyStorageCore)tile);
            }
        }
        return list;
    }
    
    public void selectNextCore() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final List<TileEnergyStorageCore> cores = this.findActiveCores();
        if (cores.size() == 0) {
            this.core = null;
            this.hasCoreLock.value = false;
            return;
        }
        if (this.coreSelection >= cores.size()) {
            this.coreSelection = 0;
        }
        final TileEnergyStorageCore selectedCore = cores.get(this.coreSelection);
        this.coreOffset.vec = new Vec3I(this.field_174879_c.func_177973_b((Vec3i)selectedCore.func_174877_v()));
        this.core = selectedCore;
        this.hasCoreLock.value = true;
        this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), true);
        ++this.coreSelection;
        if (this.hasCoreLock.value) {
            this.drawParticleBeam();
        }
        this.updateBlock();
    }
    
    public boolean validateStructure() {
        if (!this.structureValid.value) {
            if (this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(0, 1, 0)).func_177230_c() == Blocks.field_150359_w) {
                this.field_145850_b.func_175656_a(this.field_174879_c.func_177982_a(0, 1, 0), DEFeatures.invisECoreBlock.func_176223_P());
                final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177982_a(0, 1, 0));
                if (tile instanceof TileInvisECoreBlock) {
                    ((TileInvisECoreBlock)tile).blockName = "minecraft:glass";
                    ((TileInvisECoreBlock)tile).setController(this);
                }
                this.sphereOnTop.value = true;
                this.field_145850_b.func_175656_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177226_a((IProperty)EnergyPylon.FACING, (Comparable)"up"));
            }
            else {
                if (this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(0, -1, 0)).func_177230_c() != Blocks.field_150359_w) {
                    this.field_145850_b.func_175656_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177226_a((IProperty)EnergyPylon.FACING, (Comparable)"null"));
                    return false;
                }
                this.field_145850_b.func_175656_a(this.field_174879_c.func_177982_a(0, -1, 0), DEFeatures.invisECoreBlock.func_176223_P());
                final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177982_a(0, -1, 0));
                if (tile instanceof TileInvisECoreBlock) {
                    ((TileInvisECoreBlock)tile).blockName = "minecraft:glass";
                    ((TileInvisECoreBlock)tile).setController(this);
                }
                this.sphereOnTop.value = false;
                this.field_145850_b.func_175656_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177226_a((IProperty)EnergyPylon.FACING, (Comparable)"down"));
            }
        }
        this.structureValid.value = this.isStructureValid();
        if (this.structureValid.value && !this.hasCoreLock.value) {
            this.selectNextCore();
        }
        else if (!this.structureValid.value && this.hasCoreLock.value) {
            this.hasCoreLock.value = false;
        }
        if (this.hasCoreLock.value && this.field_145850_b.field_72995_K) {
            this.drawParticleBeam();
        }
        return this.structureValid.value;
    }
    
    public boolean isStructureValid() {
        return (this.isGlass(this.field_174879_c.func_177982_a(0, 1, 0)) || this.isGlass(this.field_174879_c.func_177982_a(0, -1, 0))) && (!this.isGlass(this.field_174879_c.func_177982_a(0, 1, 0)) || !this.isGlass(this.field_174879_c.func_177982_a(0, -1, 0)));
    }
    
    private boolean isGlass(final BlockPos pos) {
        final TileEntity tile = this.field_145850_b.func_175625_s(pos);
        return tile instanceof TileInvisECoreBlock && ((TileInvisECoreBlock)tile).blockName.equals("minecraft:glass");
    }
    
    private void drawParticleBeam() {
        if (this.getCore() == null) {
            return;
        }
        final BlockPos thisPos = this.field_174879_c.func_177982_a(0, this.sphereOnTop.value ? 1 : -1, 0);
        final Vec3D coreVec = Vec3D.getDirectionVec(new Vec3D(thisPos).add(0.5, 0.5, 0.5), new Vec3D(this.getCore().func_174877_v()).add(0.5, 0.5, 0.5));
        final double coreDistance = Utils.getDistanceAtoB(new Vec3D(thisPos).add(0.5, 0.5, 0.5), new Vec3D(this.getCore().func_174877_v().func_177963_a(0.5, 0.5, 0.5)));
        for (int i = 0; i < 100; ++i) {
            final double location = i / 100.0;
            final Vec3D particlePos = new Vec3D(thisPos).add(0.5, 0.5, 0.5);
            particlePos.add(coreVec.x * coreDistance * location, coreVec.y * coreDistance * location, coreVec.z * coreDistance * location);
            final double speed = 0.019999999552965164;
            final double offset = 0.20000000298023224;
            final double randX = this.field_145850_b.field_73012_v.nextDouble() - 0.5;
            final double randY = this.field_145850_b.field_73012_v.nextDouble() - 0.5;
            final double randZ = this.field_145850_b.field_73012_v.nextDouble() - 0.5;
            BCEffectHandler.spawnFX(DEParticles.LINE_INDICATOR, this.field_145850_b, particlePos.add(randX * offset, randY * offset, randZ * offset), new Vec3D(randX * speed, randY * speed, randZ * speed), new int[] { 150, 0, 255 });
        }
    }
    
    @SideOnly(Side.CLIENT)
    private void spawnParticles() {
        final Random rand = this.field_145850_b.field_73012_v;
        if (this.getCore() == null || this.particleRate.value <= 0) {
            return;
        }
        if (this.particleRate.value > 20) {
            this.particleRate.value = 20;
        }
        if (this.particleRate.value > 10) {
            for (int i = 0; i <= this.particleRate.value / 10; ++i) {
                final Vec3D spawn = this.getParticleSpawn(rand);
                final Vec3D dest = this.getParticleDest(rand);
                BCEffectHandler.spawnFX(DEParticles.ENERGY_PARTICLE, this.field_145850_b, spawn, dest, new int[] { 0, 200, 255, 200 });
            }
        }
        else if (rand.nextInt(Math.max(1, 10 - this.particleRate.value)) == 0) {
            final Vec3D spawn = this.getParticleSpawn(rand);
            final Vec3D dest = this.getParticleDest(rand);
            BCEffectHandler.spawnFX(DEParticles.ENERGY_PARTICLE, this.field_145850_b, spawn, dest, new int[] { 0, 200, 255, 200 });
        }
    }
    
    @SideOnly(Side.CLIENT)
    private Vec3D getParticleSpawn(final Random random) {
        if (this.isOutputMode.value) {
            final double range = this.getCore().tier.value;
            return new Vec3D(this.getCore().func_174877_v()).add(0.5, 0.5, 0.5).add((random.nextFloat() - 0.5f) * range, (random.nextFloat() - 0.5f) * range, (random.nextFloat() - 0.5f) * range);
        }
        return this.sphereOnTop.value ? new Vec3D(this.field_174879_c).add(0.5, 1.5, 0.5) : new Vec3D(this.field_174879_c).add(0.5, -0.5, 0.5);
    }
    
    @SideOnly(Side.CLIENT)
    private Vec3D getParticleDest(final Random random) {
        if (this.isOutputMode.value) {
            return this.sphereOnTop.value ? new Vec3D(this.field_174879_c).add(0.5, 1.5, 0.5) : new Vec3D(this.field_174879_c).add(0.5, -0.5, 0.5);
        }
        final double range = this.getCore().tier.value / 2.0;
        return new Vec3D(this.getCore().func_174877_v()).add((random.nextFloat() - 0.5f) * range, (random.nextFloat() - 0.5f) * range, (random.nextFloat() - 0.5f) * range);
    }
    
    public boolean shouldRenderInPass(final int pass) {
        return true;
    }
    
    public IMultiBlockPart getController() {
        return this;
    }
    
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        if (!this.hasCoreLock.value || !this.isOutputMode.value || this.getCore() == null || !this.getCore().active.value) {
            return 0;
        }
        final int extracted = this.getCore().extractEnergy(maxExtract, simulate);
        if (!simulate && extracted > 0) {
            this.particleRate.value = (byte)Math.min(20, (extracted < 500 && extracted > 0) ? 1 : (extracted / 500));
        }
        return extracted;
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        if (!this.hasCoreLock.value || this.isOutputMode.value || this.getCore() == null || !this.getCore().active.value) {
            return 0;
        }
        final int received = this.getCore().receiveEnergy(maxReceive, simulate);
        if (!simulate && received > 0) {
            this.particleRate.value = (byte)Math.min(20, (received < 500 && received > 0) ? 1 : (received / 500));
        }
        return received;
    }
    
    public int getEnergyStored(final EnumFacing from) {
        if (!this.hasCoreLock.value || this.getCore() == null) {
            return 0;
        }
        return (int)Math.min(this.getCore().getExtendedStorage(), 2147483647L);
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        if (!this.hasCoreLock.value || this.getCore() == null) {
            return 0;
        }
        return (int)Math.min(this.getCore().getExtendedCapacity(), 2147483647L);
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return this.hasCoreLock.value;
    }
    
    public long getExtendedStorage() {
        if (!this.hasCoreLock.value || this.getCore() == null) {
            return 0L;
        }
        return this.getCore().getExtendedStorage();
    }
    
    public long getExtendedCapacity() {
        if (!this.hasCoreLock.value || this.getCore() == null) {
            return 0L;
        }
        return this.getCore().getExtendedCapacity();
    }
    
    public String getPeripheralName() {
        return "draconic_rf_storage";
    }
    
    public String[] getMethodNames() {
        return new String[] { "getEnergyStored", "getMaxEnergyStored", "getTransferPerTick" };
    }
    
    public Object[] callMethod(final String method, final ArgHelper args) {
        if (method.equals("getEnergyStored")) {
            return new Object[] { this.getExtendedStorage() };
        }
        if (method.equals("getMaxEnergyStored")) {
            return new Object[] { this.getExtendedCapacity() };
        }
        if (!method.equals("getTransferPerTick")) {
            return new Object[0];
        }
        if (!this.hasCoreLock.value || this.getCore() == null) {
            return new Object[0];
        }
        return new Object[] { this.getCore().transferRate.value };
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityEnergy.ENERGY || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)new EnergyHandlerWrapper((TileEntity)this, facing));
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public Iterable<BlockPos> getBlocksForFrameMove() {
        if (this.structureValid.value) {
            return Collections.singleton(this.sphereOnTop.value ? this.field_174879_c.func_177984_a() : this.field_174879_c.func_177977_b());
        }
        return (Iterable<BlockPos>)Collections.emptyList();
    }
}
