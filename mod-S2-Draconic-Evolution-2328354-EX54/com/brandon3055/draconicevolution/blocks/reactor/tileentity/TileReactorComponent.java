// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.reactor.tileentity;

import codechicken.lib.data.MCDataOutput;
import net.minecraft.util.EnumActionResult;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import com.brandon3055.brandonscore.utils.Utils;
import java.util.HashMap;
import com.brandon3055.draconicevolution.integration.computers.ArgHelper;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.Vec3i;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.data.MCDataInput;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.util.EnumParticleTypes;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.Vec3I;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.datamanager.ManagedEnum;
import com.brandon3055.brandonscore.lib.datamanager.ManagedVec3I;
import com.brandon3055.draconicevolution.integration.funkylocomotion.IMovableStructure;
import com.brandon3055.draconicevolution.integration.computers.IDEPeripheral;
import net.minecraft.util.ITickable;
import com.brandon3055.brandonscore.blocks.TileEnergyBase;

public abstract class TileReactorComponent extends TileEnergyBase implements ITickable, IDEPeripheral, IMovableStructure
{
    private final ManagedVec3I coreOffset;
    public final ManagedEnum<EnumFacing> facing;
    public final ManagedBool isBound;
    public final ManagedEnum<RSMode> rsMode;
    public final ManagedInt rsPower;
    public float animRotation;
    public float animRotationSpeed;
    private TileReactorCore cachedCore;
    public boolean coreFalureIminent;
    private boolean moveCheckComplete;
    
    public TileReactorComponent() {
        this.coreOffset = (ManagedVec3I)this.register("coreOffset", (IManagedData)new ManagedVec3I(new Vec3I(0, 0, 0))).saveToTile().syncViaTile().finish();
        this.facing = (ManagedEnum<EnumFacing>)this.register("facing", (IManagedData)new ManagedEnum((Enum)EnumFacing.UP)).saveToTile().syncViaTile().finish();
        this.isBound = (ManagedBool)this.register("isBound", (IManagedData)new ManagedBool(false)).saveToTile().syncViaTile().finish();
        this.rsMode = (ManagedEnum<RSMode>)this.register("rsMode", (IManagedData)new ManagedEnum((Enum)RSMode.TEMP)).saveToTile().syncViaTile().finish();
        this.rsPower = (ManagedInt)this.register("rsPower", (IManagedData)new ManagedInt(0)).saveToTile().syncViaTile().trigerUpdate().finish();
        this.animRotation = 0.0f;
        this.animRotationSpeed = 0.0f;
        this.cachedCore = null;
        this.coreFalureIminent = false;
        this.moveCheckComplete = false;
    }
    
    public void func_73660_a() {
        super.update();
        this.moveCheckComplete = false;
        if (this.field_145850_b.field_72995_K) {
            final TileReactorCore core = this.tryGetCore();
            if (core != null) {
                this.animRotationSpeed = core.shieldAnimationState * 15.0f;
                this.coreFalureIminent = (core.reactorState.value == TileReactorCore.ReactorState.BEYOND_HOPE);
            }
            else {
                this.coreFalureIminent = false;
                this.animRotationSpeed = 0.0f;
            }
            this.animRotation += this.animRotationSpeed;
            if (this.coreFalureIminent && this.field_145850_b.field_73012_v.nextInt(10) == 0) {
                this.animRotation += (float)((this.field_145850_b.field_73012_v.nextDouble() - 0.5) * 360.0);
                if (this.field_145850_b.field_73012_v.nextBoolean()) {
                    this.field_145850_b.func_175688_a(EnumParticleTypes.SMOKE_LARGE, this.field_174879_c.func_177958_n() + this.field_145850_b.field_73012_v.nextDouble(), this.field_174879_c.func_177956_o() + this.field_145850_b.field_73012_v.nextDouble(), this.field_174879_c.func_177952_p() + this.field_145850_b.field_73012_v.nextDouble(), 0.0, 0.0, 0.0, new int[0]);
                }
                else {
                    this.field_145850_b.func_175688_a(EnumParticleTypes.CLOUD, this.field_174879_c.func_177958_n() + this.field_145850_b.field_73012_v.nextDouble(), this.field_174879_c.func_177956_o() + this.field_145850_b.field_73012_v.nextDouble(), this.field_174879_c.func_177952_p() + this.field_145850_b.field_73012_v.nextDouble(), 0.0, 0.0, 0.0, new int[0]);
                }
            }
        }
        else {
            final TileReactorCore core = this.getCachedCore();
            if (core != null) {
                final int rs = ((RSMode)this.rsMode.value).getRSSignal(core);
                if (rs != this.rsPower.value) {
                    this.rsPower.value = rs;
                    this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), true);
                }
            }
        }
    }
    
    public void bindToCore(final TileReactorCore core) {
        LogHelper.dev((Object)"Reactor-Comp: Bind To Core");
        this.isBound.value = true;
        this.coreOffset.vec = this.getCoreOffset(core.func_174877_v());
    }
    
    public void pokeCore() {
        LogHelper.dev((Object)"Reactor-Comp: Try Poke Core");
        if (this.isBound.value) {
            final TileReactorCore core = this.checkAndGetCore();
            if (core != null) {
                core.pokeCore(this, ((EnumFacing)this.facing.value).func_176734_d());
                return;
            }
        }
        LogHelper.dev((Object)"Reactor-Comp: Try Poke Core | Find");
        for (int i = 1; i < 8; ++i) {
            final BlockPos searchPos = this.field_174879_c.func_177967_a((EnumFacing)this.facing.value, i);
            if (!this.field_145850_b.func_175623_d(searchPos)) {
                final TileEntity tile = this.field_145850_b.func_175625_s(searchPos);
                LogHelper.dev((Object)("Reactor-Comp: Check: " + tile));
                LogHelper.dev((Object)("Reactor-Comp: Try Poke Core | Found: " + tile));
                if (tile instanceof TileReactorCore && i > 1) {
                    ((TileReactorCore)tile).pokeCore(this, ((EnumFacing)this.facing.value).func_176734_d());
                }
                return;
            }
        }
    }
    
    public void invalidateComponent() {
        this.isBound.value = false;
    }
    
    public void onPlaced() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.pokeCore();
    }
    
    public void onBroken() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final TileReactorCore core = this.checkAndGetCore();
        if (core != null) {
            core.componentBroken(this, ((EnumFacing)this.facing.value).func_176734_d());
        }
    }
    
    public void onActivated(final EntityPlayer player) {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.pokeCore();
        final TileReactorCore core = this.checkAndGetCore();
        if (core != null) {
            core.onComponentClicked(player, this);
        }
    }
    
    public void setRSMode(final EntityPlayer player, final RSMode rsMode) {
        if (this.field_145850_b.field_72995_K) {
            this.sendPacketToServer(output -> output.writeString(rsMode.name()), 0);
        }
        else {
            this.rsMode.value = rsMode;
        }
    }
    
    public void receivePacketFromClient(final MCDataInput data, final EntityPlayerMP client, final int id) {
        if (id == 0) {
            this.setRSMode((EntityPlayer)client, RSMode.valueOf(data.readString()));
        }
    }
    
    protected BlockPos getCorePos() {
        return this.field_174879_c.func_177973_b((Vec3i)this.coreOffset.vec.getPos());
    }
    
    protected Vec3I getCoreOffset(final BlockPos corePos) {
        return new Vec3I(this.field_174879_c.func_177973_b((Vec3i)corePos));
    }
    
    protected TileReactorCore checkAndGetCore() {
        if (!this.isBound.value) {
            LogHelper.dev((Object)"Reactor-Comp: Not Bound");
            return null;
        }
        final TileEntity tile = this.field_145850_b.func_175625_s(this.getCorePos());
        if (tile instanceof TileReactorCore) {
            return (TileReactorCore)tile;
        }
        if (this.field_145850_b.func_175726_f(this.getCorePos()).func_177410_o()) {
            this.invalidateComponent();
        }
        LogHelper.dev((Object)"Reactor-Comp: Core Connection Lost");
        return null;
    }
    
    public TileReactorCore tryGetCore() {
        if (!this.isBound.value) {
            return null;
        }
        final TileEntity tile = this.field_145850_b.func_175625_s(this.getCorePos());
        if (tile instanceof TileReactorCore) {
            return (TileReactorCore)tile;
        }
        return null;
    }
    
    protected TileReactorCore getCachedCore() {
        if (this.isBound.value) {
            final BlockPos corePos = this.getCorePos();
            final Chunk coreChunk = this.field_145850_b.func_175726_f(corePos);
            if (!coreChunk.func_177410_o()) {
                return this.cachedCore = null;
            }
            final TileEntity tileAtPos = coreChunk.func_177424_a(corePos, Chunk.EnumCreateEntityType.CHECK);
            if (tileAtPos == null || this.cachedCore == null || tileAtPos != this.cachedCore || tileAtPos.func_145837_r()) {
                final TileEntity tile = this.field_145850_b.func_175625_s(corePos);
                if (tile instanceof TileReactorCore) {
                    this.cachedCore = (TileReactorCore)tile;
                }
                else {
                    this.cachedCore = null;
                    this.isBound.value = false;
                }
            }
        }
        return this.cachedCore;
    }
    
    public boolean canRenderBreaking() {
        return true;
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return from == ((EnumFacing)this.facing.value).func_176734_d();
    }
    
    public String getPeripheralName() {
        return "draconic_reactor";
    }
    
    public String[] getMethodNames() {
        return new String[] { "getReactorInfo", "chargeReactor", "activateReactor", "stopReactor", "setFailSafe" };
    }
    
    public Object[] callMethod(final String method, final ArgHelper args) {
        final TileReactorCore reactor = this.getCachedCore();
        if (reactor == null) {
            return null;
        }
        if (method.equals("getReactorInfo")) {
            final Map<Object, Object> map = new HashMap<Object, Object>();
            map.put("temperature", Utils.round(reactor.temperature.value, 100.0));
            map.put("fieldStrength", Utils.round(reactor.shieldCharge.value, 100.0));
            map.put("maxFieldStrength", Utils.round(reactor.maxShieldCharge.value, 100.0));
            map.put("energySaturation", reactor.saturation.value);
            map.put("maxEnergySaturation", reactor.maxSaturation.value);
            map.put("fuelConversion", Utils.round(reactor.convertedFuel.value, 1000.0));
            map.put("maxFuelConversion", reactor.reactableFuel.value + reactor.convertedFuel.value);
            map.put("generationRate", (int)reactor.generationRate.value);
            map.put("fieldDrainRate", reactor.fieldDrain.value);
            map.put("fuelConversionRate", (int)Math.round(reactor.fuelUseRate.value * 1000000.0));
            map.put("status", reactor.reactorState.value.name().toLowerCase());
            map.put("failSafe", reactor.failSafeMode.value);
            return new Object[] { map };
        }
        if (method.equals("chargeReactor")) {
            if (reactor.canCharge()) {
                reactor.chargeReactor();
                return new Object[] { true };
            }
            return new Object[] { false };
        }
        else if (method.equals("activateReactor")) {
            if (reactor.canActivate()) {
                reactor.activateReactor();
                return new Object[] { true };
            }
            return new Object[] { false };
        }
        else if (method.equals("stopReactor")) {
            if (reactor.canStop()) {
                reactor.shutdownReactor();
                return new Object[] { true };
            }
            return new Object[] { false };
        }
        else {
            if (method.equals("setFailSafe")) {
                reactor.failSafeMode.value = args.checkBoolean(0);
                return new Object[] { true };
            }
            return new Object[0];
        }
    }
    
    public Iterable<BlockPos> getBlocksForFrameMove() {
        final TileReactorCore core = this.getCachedCore();
        if (core != null && !core.moveBlocksProvided) {
            final HashSet<BlockPos> blocks = new HashSet<BlockPos>();
            for (final EnumFacing facing : EnumFacing.values()) {
                final TileReactorComponent comp = core.getComponent(facing);
                if (comp != null) {
                    blocks.add(comp.func_174877_v());
                }
            }
            blocks.add(core.func_174877_v());
            core.moveBlocksProvided = true;
            return blocks;
        }
        return (Iterable<BlockPos>)Collections.emptyList();
    }
    
    public EnumActionResult canMove() {
        final TileReactorCore core = this.getCachedCore();
        if (core != null) {
            if (core.isFrameMoving) {
                return EnumActionResult.SUCCESS;
            }
            if (!this.moveCheckComplete) {
                final TileReactorCore tileReactorCore = core;
                ++tileReactorCore.frameMoveContactPoints;
            }
            final HashSet<BlockPos> blocks = new HashSet<BlockPos>();
            for (final EnumFacing facing : EnumFacing.values()) {
                final TileReactorComponent comp = core.getComponent(facing);
                if (comp != null) {
                    blocks.add(comp.func_174877_v());
                }
            }
            this.moveCheckComplete = true;
            if (core.frameMoveContactPoints == blocks.size()) {
                core.frameMoveContactPoints = 0;
                core.isFrameMoving = true;
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.FAIL;
    }
    
    public enum RSMode
    {
        TEMP {
            @Override
            public int getRSSignal(final TileReactorCore tile) {
                return (int)(tile.temperature.value / 10000.0 * 15.0);
            }
        }, 
        TEMP_INV {
            @Override
            public int getRSSignal(final TileReactorCore tile) {
                return 15 - TileReactorComponent$RSMode$2.TEMP.getRSSignal(tile);
            }
        }, 
        FIELD {
            @Override
            public int getRSSignal(final TileReactorCore tile) {
                double value = tile.shieldCharge.value / tile.maxShieldCharge.value;
                value -= 0.05;
                value *= 1.2;
                return (int)(value * 15.0);
            }
        }, 
        FIELD_INV {
            @Override
            public int getRSSignal(final TileReactorCore tile) {
                return 15 - TileReactorComponent$RSMode$4.FIELD.getRSSignal(tile);
            }
        }, 
        SAT {
            @Override
            public int getRSSignal(final TileReactorCore tile) {
                return (int)(tile.saturation.value / (double)tile.maxSaturation.value * 15.0);
            }
        }, 
        SAT_INV {
            @Override
            public int getRSSignal(final TileReactorCore tile) {
                return 15 - TileReactorComponent$RSMode$6.SAT.getRSSignal(tile);
            }
        }, 
        FUEL {
            @Override
            public int getRSSignal(final TileReactorCore tile) {
                double value = tile.convertedFuel.value / (tile.convertedFuel.value + tile.reactableFuel.value);
                value += 0.1;
                value = Utils.map(value, 0.1, 1.0, 0.0, 1.0);
                return (int)(value * 15.0);
            }
        }, 
        FUEL_INV {
            @Override
            public int getRSSignal(final TileReactorCore tile) {
                return 15 - TileReactorComponent$RSMode$8.FUEL.getRSSignal(tile);
            }
        };
        
        public abstract int getRSSignal(final TileReactorCore p0);
    }
}
