// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.reactor.tileentity;

import net.minecraft.client.resources.I18n;
import java.util.Locale;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.world.World;
import codechicken.lib.data.MCDataOutput;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3i;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.init.Blocks;
import com.brandon3055.brandonscore.utils.FacingUtils;
import java.util.Iterator;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.Block;
import net.minecraft.util.EnumParticleTypes;
import com.brandon3055.brandonscore.BrandonsCore;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import com.brandon3055.draconicevolution.client.gui.GuiReactor;
import net.minecraft.client.Minecraft;
import codechicken.lib.data.MCDataInput;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.handlers.IProcess;
import com.brandon3055.brandonscore.handlers.ProcessHandler;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.DEConfig;
import com.brandon3055.draconicevolution.utils.LogHelper;
import codechicken.lib.math.MathHelper;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.brandonscore.utils.HolidayHelper;
import com.brandon3055.draconicevolution.DraconicEvolution;
import com.brandon3055.brandonscore.lib.Vec3I;
import java.util.HashMap;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.draconicevolution.blocks.reactor.ReactorEffectHandler;
import com.brandon3055.draconicevolution.blocks.reactor.ProcessExplosion;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import com.brandon3055.brandonscore.lib.datamanager.ManagedDouble;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import com.brandon3055.brandonscore.lib.datamanager.ManagedString;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.datamanager.ManagedEnum;
import com.brandon3055.brandonscore.lib.datamanager.ManagedVec3I;
import net.minecraft.util.ITickable;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public class TileReactorCore extends TileBCBase implements ITickable
{
    public int frameMoveContactPoints;
    public boolean isFrameMoving;
    public boolean moveBlocksProvided;
    public static final int COMPONENT_MAX_DISTANCE = 8;
    public final ManagedVec3I[] componentPositions;
    private final ManagedEnum<EnumFacing.Axis> stabilizerAxis;
    public final ManagedBool structureValid;
    public final ManagedString structureError;
    private int tick;
    private Map<BlockPos, Integer> blockIntrusions;
    public final ManagedEnum<ReactorState> reactorState;
    public final ManagedDouble reactableFuel;
    public final ManagedDouble convertedFuel;
    public final ManagedDouble temperature;
    public static final double MAX_TEMPERATURE = 10000.0;
    public final ManagedDouble shieldCharge;
    public final ManagedDouble maxShieldCharge;
    public final ManagedInt saturation;
    public final ManagedInt maxSaturation;
    public final ManagedDouble tempDrainFactor;
    public final ManagedDouble generationRate;
    public final ManagedInt fieldDrain;
    public final ManagedDouble fieldInputRate;
    public final ManagedDouble fuelUseRate;
    public final ManagedBool startupInitialized;
    public final ManagedBool failSafeMode;
    private ProcessExplosion explosionProcess;
    public final ManagedInt explosionCountdown;
    private int minExplosionDelay;
    public float coreAnimation;
    public float shieldAnimation;
    public float shieldAnimationState;
    public final ManagedDouble shaderAnimationState;
    public final ManagedDouble animExtractState;
    private final ReactorEffectHandler effectHandler;
    private static final byte ID_CHARGE = 0;
    private static final byte ID_ACTIVATE = 1;
    private static final byte ID_SHUTDOWN = 2;
    private static final byte ID_FAIL_SAFE = 3;
    public boolean inView;
    public int viewTicks;
    public Roller roller;
    
    public TileReactorCore() {
        this.frameMoveContactPoints = 0;
        this.isFrameMoving = false;
        this.moveBlocksProvided = false;
        this.componentPositions = new ManagedVec3I[6];
        this.stabilizerAxis = (ManagedEnum<EnumFacing.Axis>)this.register("stabilizerAxis", (IManagedData)new ManagedEnum((Enum)EnumFacing.Axis.Y)).saveToTile().syncViaTile().finish();
        this.structureValid = (ManagedBool)this.register("structureValid", (IManagedData)new ManagedBool(false)).saveToTile().syncViaTile().finish();
        this.structureError = (ManagedString)this.register("structureError", (IManagedData)new ManagedString("")).saveToTile().syncViaTile().finish();
        this.tick = 0;
        this.blockIntrusions = new HashMap<BlockPos, Integer>();
        this.reactorState = (ManagedEnum<ReactorState>)this.register("reactorState", (IManagedData)new ManagedEnum((Enum)ReactorState.INVALID)).saveToTile().syncViaTile().finish();
        this.reactableFuel = (ManagedDouble)this.register("reactableFuel", (IManagedData)new ManagedDouble(0.0)).saveToTile().saveToItem().syncViaTile().finish();
        this.convertedFuel = (ManagedDouble)this.register("convertedFuel", (IManagedData)new ManagedDouble(0.0)).saveToTile().saveToItem().syncViaTile().finish();
        this.temperature = (ManagedDouble)this.register("temperature", (IManagedData)new ManagedDouble(20.0)).saveToTile().syncViaTile().finish();
        this.shieldCharge = (ManagedDouble)this.register("shieldCharge", (IManagedData)new ManagedDouble(0.0)).saveToTile().syncViaTile().finish();
        this.maxShieldCharge = (ManagedDouble)this.register("maxShieldCharge", (IManagedData)new ManagedDouble(0.0)).saveToTile().syncViaTile().finish();
        this.saturation = (ManagedInt)this.register("saturation", (IManagedData)new ManagedInt(0)).saveToTile().syncViaContainer().finish();
        this.maxSaturation = (ManagedInt)this.register("maxSaturation", (IManagedData)new ManagedInt(0)).saveToTile().syncViaContainer().finish();
        this.tempDrainFactor = (ManagedDouble)this.register("tempDrainFactor", (IManagedData)new ManagedDouble(0.0)).saveToTile().syncViaContainer().finish();
        this.generationRate = (ManagedDouble)this.register("generationRate", (IManagedData)new ManagedDouble(0.0)).saveToTile().syncViaContainer().finish();
        this.fieldDrain = (ManagedInt)this.register("fieldDrain", (IManagedData)new ManagedInt(0)).saveToTile().syncViaContainer().finish();
        this.fieldInputRate = (ManagedDouble)this.register("fieldInputRate", (IManagedData)new ManagedDouble(0.0)).saveToTile().syncViaContainer().finish();
        this.fuelUseRate = (ManagedDouble)this.register("fuelUseRate", (IManagedData)new ManagedDouble(0.0)).saveToTile().syncViaContainer().finish();
        this.startupInitialized = (ManagedBool)this.register("startupInitialized", (IManagedData)new ManagedBool(false)).saveToTile().syncViaContainer().finish();
        this.failSafeMode = (ManagedBool)this.register("failSafeMode", (IManagedData)new ManagedBool(false)).saveToTile().syncViaTile().finish();
        this.explosionProcess = null;
        this.explosionCountdown = (ManagedInt)this.register("explosionCountdown", (IManagedData)new ManagedInt(-1)).saveToTile().syncViaContainer().finish();
        this.minExplosionDelay = 0;
        this.coreAnimation = 0.0f;
        this.shieldAnimation = 0.0f;
        this.shieldAnimationState = 0.0f;
        this.shaderAnimationState = (ManagedDouble)this.register("shaderAnimationState", (IManagedData)new ManagedDouble(0.0)).saveToTile().syncViaTile().finish();
        this.animExtractState = (ManagedDouble)this.register("animExtractState", (IManagedData)new ManagedDouble(0.0)).saveToTile().syncViaTile().finish();
        this.inView = false;
        this.viewTicks = 0;
        this.roller = null;
        for (int i = 0; i < this.componentPositions.length; ++i) {
            this.componentPositions[i] = (ManagedVec3I)this.register("componentPosition" + i, (IManagedData)new ManagedVec3I(new Vec3I(0, 0, 0))).saveToTile().syncViaTile().finish();
        }
        this.effectHandler = DraconicEvolution.proxy.createReactorFXHandler(this);
    }
    
    public void func_73660_a() {
        super.update();
        this.updateCoreLogic();
        this.frameMoveContactPoints = 0;
        this.isFrameMoving = false;
        this.moveBlocksProvided = false;
        if (this.field_145850_b.field_72995_K && this.effectHandler != null) {
            this.effectHandler.updateEffects();
            if (HolidayHelper.isAprilFools()) {
                if (this.inView) {
                    ++this.viewTicks;
                    if (this.viewTicks > 100 && this.roller == null) {
                        if (this.field_145850_b.field_73012_v.nextInt(25) == 0) {
                            this.roller = new Roller(Vec3D.getCenter((TileEntity)this), this.field_145850_b, this.getCoreDiameter());
                        }
                        else {
                            this.viewTicks = 0;
                        }
                    }
                }
                else {
                    if (this.viewTicks > 0 && this.roller != null && this.roller.age > 100) {
                        this.roller = null;
                    }
                    this.viewTicks = 0;
                }
                if (this.roller != null) {
                    this.roller.update();
                }
            }
        }
        ++this.tick;
    }
    
    private void updateCoreLogic() {
        if (this.field_145850_b.field_72995_K) {
            this.checkPlayerCollision();
            this.coreAnimation += (float)this.shaderAnimationState.value;
            if (this.maxShieldCharge.value == 0.0) {
                final ManagedDouble shaderAnimationState = this.shaderAnimationState;
                final float shieldAnimation = 0.0f;
                this.shieldAnimation = shieldAnimation;
                shaderAnimationState.value = shieldAnimation;
            }
            else {
                this.shieldAnimationState = MathHelper.clip((float)(this.shieldCharge.value / this.maxShieldCharge.value) * 10.0f, 0.0f, 1.0f);
                this.shieldAnimation += this.shieldAnimationState;
            }
            if (this.reactorState.value == ReactorState.BEYOND_HOPE) {
                this.shieldAnimationState = ((this.field_145850_b.field_73012_v.nextInt(10) == 0) ? 0.0f : 1.0f);
                this.shieldAnimation += this.shieldAnimationState;
            }
            return;
        }
        this.shaderAnimationState.value = Math.min(1.0, (this.temperature.value - 20.0) / 1000.0);
        this.animExtractState.value = 0.0;
        switch (this.reactorState.value) {
            case INVALID: {
                this.updateOfflineState();
                break;
            }
            case COLD: {
                this.updateOfflineState();
                break;
            }
            case WARMING_UP: {
                this.initializeStartup();
                this.checkBlockIntrusions();
                break;
            }
            case RUNNING: {
                this.updateOnlineState();
                this.checkBlockIntrusions();
                if (this.failSafeMode.value && this.temperature.value < 2500.0 && this.saturation.value / (double)this.maxSaturation.value >= 0.99) {
                    LogHelper.dev((Object)"Reactor: Initiating Fail-Safe Shutdown!");
                    this.shutdownReactor();
                }
                final double sat = 1.0 - this.saturation.value / (double)this.maxSaturation.value;
                this.animExtractState.value = Math.min(1.0, sat * 10.0);
                break;
            }
            case STOPPING: {
                this.updateOnlineState();
                this.checkBlockIntrusions();
                if (this.temperature.value <= 2000.0) {
                    this.reactorState.value = ReactorState.COOLING;
                    break;
                }
                break;
            }
            case COOLING: {
                this.updateOfflineState();
                if (this.temperature.value <= 100.0) {
                    this.reactorState.value = ReactorState.COLD;
                    break;
                }
                break;
            }
            case BEYOND_HOPE: {
                this.checkBlockIntrusions();
                this.updateCriticalState();
                break;
            }
        }
    }
    
    private void updateOfflineState() {
        if (this.temperature.value > 20.0) {
            final ManagedDouble temperature = this.temperature;
            temperature.value -= 0.5;
        }
        if (this.shieldCharge.value > 0.0) {
            final ManagedDouble shieldCharge = this.shieldCharge;
            shieldCharge.value -= this.maxShieldCharge.value * 5.0E-4;
        }
        else if (this.shieldCharge.value < 0.0) {
            this.shieldCharge.value = 0.0;
        }
        if (this.saturation.value > 0) {
            final ManagedInt saturation = this.saturation;
            saturation.value -= (int)(this.maxSaturation.value * 1.0E-6);
        }
        else if (this.saturation.value < 0) {
            this.saturation.value = 0;
        }
    }
    
    private void initializeStartup() {
        if (!this.startupInitialized.value) {
            final double totalFuel = this.reactableFuel.value + this.convertedFuel.value;
            this.maxShieldCharge.value = totalFuel * 96.45061728395062 * 100.0;
            this.maxSaturation.value = (int)(totalFuel * 96.45061728395062 * 1000.0);
            if (this.saturation.value > this.maxSaturation.value) {
                this.saturation.value = this.maxSaturation.value;
            }
            if (this.shieldCharge.value > this.maxShieldCharge.value) {
                this.shieldCharge.value = this.maxShieldCharge.value;
            }
            this.startupInitialized.value = true;
        }
    }
    
    private void updateOnlineState() {
        final double coreSat = this.saturation.value / (double)this.maxSaturation.value;
        final double negCSat = (1.0 - coreSat) * 99.0;
        final double temp50 = Math.min(this.temperature.value / 10000.0 * 50.0, 99.0);
        final double tFuel = this.convertedFuel.value + this.reactableFuel.value;
        final double convLVL = this.convertedFuel.value / tFuel * 1.3 - 0.3;
        final double tempOffset = 444.7;
        final double tempRiseExpo = negCSat * negCSat * negCSat / (100.0 - negCSat) + tempOffset;
        final double tempRiseResist = temp50 * temp50 * temp50 * temp50 / (100.0 - temp50);
        final double riseAmount = (tempRiseExpo - tempRiseResist * (1.0 - convLVL) + convLVL * 1000.0) / 10000.0;
        if (this.reactorState.value == ReactorState.STOPPING && convLVL < 1.0) {
            if (this.temperature.value <= 2001.0) {
                this.reactorState.value = ReactorState.COOLING;
                this.startupInitialized.value = false;
                return;
            }
            if (this.saturation.value >= this.maxSaturation.value * 0.99 && this.reactableFuel.value > 0.0) {
                final ManagedDouble temperature = this.temperature;
                temperature.value -= 1.0 - convLVL;
            }
            else {
                final ManagedDouble temperature2 = this.temperature;
                temperature2.value += riseAmount * 10.0;
            }
        }
        else {
            final ManagedDouble temperature3 = this.temperature;
            temperature3.value += riseAmount * 10.0;
        }
        final int baseMaxRFt = (int)(this.maxSaturation.value / 1000.0 * DEConfig.reactorOutputMultiplier * 1.5);
        final int maxRFt = (int)(baseMaxRFt * (1.0 + convLVL * 2.0));
        this.generationRate.value = (1.0 - coreSat) * maxRFt;
        final ManagedInt saturation = this.saturation;
        saturation.value += (int)this.generationRate.value;
        this.tempDrainFactor.value = ((this.temperature.value > 8000.0) ? (1.0 + (this.temperature.value - 8000.0) * (this.temperature.value - 8000.0) * 2.5E-6) : ((this.temperature.value > 2000.0) ? 1.0 : ((this.temperature.value > 1000.0) ? ((this.temperature.value - 1000.0) / 1000.0) : 0.0)));
        this.fieldDrain.value = (int)Math.min(this.tempDrainFactor.value * Math.max(0.01, 1.0 - coreSat) * (baseMaxRFt / 10.923556), 2.147483647E9);
        final double fieldNegPercent = 1.0 - this.shieldCharge.value / this.maxShieldCharge.value;
        this.fieldInputRate.value = this.fieldDrain.value / fieldNegPercent;
        final ManagedDouble shieldCharge = this.shieldCharge;
        shieldCharge.value -= Math.min(this.fieldDrain.value, this.shieldCharge.value);
        this.fuelUseRate.value = this.tempDrainFactor.value * (1.0 - coreSat) * (0.001 * DEConfig.reactorFuelUsageMultiplier);
        if (this.reactableFuel.value > 0.0) {
            final ManagedDouble convertedFuel = this.convertedFuel;
            convertedFuel.value += this.fuelUseRate.value;
            final ManagedDouble reactableFuel = this.reactableFuel;
            reactableFuel.value -= this.fuelUseRate.value;
        }
        if (this.shieldCharge.value <= 0.0 && this.temperature.value > 2000.0 && this.reactorState.value != ReactorState.BEYOND_HOPE) {
            this.reactorState.value = ReactorState.BEYOND_HOPE;
            for (int i = 0; i < this.componentPositions.length; ++i) {
                final ManagedVec3I v = this.componentPositions[i];
                if (v.vec.sum() > 0) {
                    final BlockPos p = this.getOffsetPos(v.vec).func_177972_a(EnumFacing.func_82600_a(i).func_176734_d());
                    this.field_145850_b.func_72885_a((Entity)null, p.func_177958_n() + 0.5, p.func_177956_o() + 0.5, p.func_177952_p() + 0.5, 4.0f, true, true);
                }
            }
        }
        if (this.tick % 20 == 0) {
            this.func_70296_d();
        }
    }
    
    public void updateCriticalState() {
        if (!(this.field_145850_b instanceof WorldServer)) {
            return;
        }
        this.shieldCharge.value = this.field_145850_b.field_73012_v.nextInt(Math.max(1, (int)(this.maxShieldCharge.value * 0.01)));
        this.animExtractState.value = 1.0;
        this.temperature.value = MathHelper.approachExp(this.temperature.value, 12000.0, 5.0E-4);
        if (DEConfig.disableLargeReactorBoom) {
            if (this.explosionCountdown.value == -1) {
                this.explosionCountdown.value = 1200 + this.field_145850_b.field_73012_v.nextInt(2400);
            }
            if (this.explosionCountdown.value-- <= 0) {
                this.minimalBoom();
            }
            return;
        }
        if (this.explosionProcess == null) {
            final double radius = Utils.map(this.convertedFuel.value + this.reactableFuel.value, 144.0, 10368.0, 50.0, 350.0) * DEConfig.reactorExplosionScale;
            ProcessHandler.addProcess((IProcess)(this.explosionProcess = new ProcessExplosion(this.field_174879_c, (int)radius, (WorldServer)this.field_145850_b, -1)));
            this.explosionCountdown.value = -1;
            this.minExplosionDelay = 1200 + this.field_145850_b.field_73012_v.nextInt(2400);
            return;
        }
        --this.minExplosionDelay;
        if (!this.explosionProcess.isCalculationComplete()) {
            return;
        }
        if (this.explosionCountdown.value == -1) {
            this.explosionCountdown.value = 1200 + Math.max(0, this.minExplosionDelay);
        }
        if (this.explosionCountdown.value-- <= 0) {
            this.explosionProcess.detonate();
            this.field_145850_b.func_175698_g(this.field_174879_c);
        }
    }
    
    public boolean canCharge() {
        return (this.field_145850_b.field_72995_K || this.validateStructure()) && this.reactorState.value != ReactorState.BEYOND_HOPE && (this.reactorState.value == ReactorState.COLD || this.reactorState.value == ReactorState.COOLING) && this.reactableFuel.value + this.convertedFuel.value >= 144.0;
    }
    
    public boolean canActivate() {
        return (this.field_145850_b.field_72995_K || this.validateStructure()) && this.reactorState.value != ReactorState.BEYOND_HOPE && (this.reactorState.value == ReactorState.WARMING_UP || this.reactorState.value == ReactorState.STOPPING) && this.temperature.value >= 2000.0 && ((this.saturation.value >= this.maxSaturation.value / 2 && this.shieldCharge.value >= this.maxShieldCharge.value / 2.0) || this.reactorState.value == ReactorState.STOPPING);
    }
    
    public boolean canStop() {
        return this.reactorState.value != ReactorState.BEYOND_HOPE && (this.reactorState.value == ReactorState.RUNNING || this.reactorState.value == ReactorState.WARMING_UP);
    }
    
    public void chargeReactor() {
        if (this.field_145850_b.field_72995_K) {
            LogHelper.dev((Object)"Reactor: Start Charging");
            this.sendPacketToServer(output -> output.writeByte(0), 0);
        }
        else if (this.canCharge()) {
            LogHelper.dev((Object)"Reactor: Start Charging");
            this.reactorState.value = ReactorState.WARMING_UP;
        }
    }
    
    public void activateReactor() {
        if (this.field_145850_b.field_72995_K) {
            LogHelper.dev((Object)"Reactor: Activate");
            this.sendPacketToServer(output -> output.writeByte(1), 0);
        }
        else if (this.canActivate()) {
            LogHelper.dev((Object)"Reactor: Activate");
            this.reactorState.value = ReactorState.RUNNING;
        }
    }
    
    public void shutdownReactor() {
        if (this.field_145850_b.field_72995_K) {
            LogHelper.dev((Object)"Reactor: Shutdown");
            this.sendPacketToServer(output -> output.writeByte(2), 0);
        }
        else if (this.canStop()) {
            LogHelper.dev((Object)"Reactor: Shutdown");
            this.reactorState.value = ReactorState.STOPPING;
        }
    }
    
    public void toggleFailSafe() {
        if (this.field_145850_b.field_72995_K) {
            this.sendPacketToServer(output -> output.writeByte(3), 0);
        }
        else {
            this.failSafeMode.value = !this.failSafeMode.value;
        }
    }
    
    public void onComponentClicked(final EntityPlayer player, final TileReactorComponent component) {
        if (!this.field_145850_b.field_72995_K) {
            player.openGui((Object)DraconicEvolution.instance, 14, this.field_145850_b, this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p());
            this.sendPacketToClient((EntityPlayerMP)player, output -> output.writePos(component.func_174877_v()), 1);
        }
    }
    
    public void receivePacketFromClient(final MCDataInput data, final EntityPlayerMP client, final int id) {
        final byte func = data.readByte();
        if (id == 0 && func == 0) {
            this.chargeReactor();
        }
        else if (id == 0 && func == 1) {
            this.activateReactor();
        }
        else if (id == 0 && func == 2) {
            this.shutdownReactor();
        }
        else if (id == 0 && func == 3) {
            this.toggleFailSafe();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void receivePacketFromServer(final MCDataInput data, final int id) {
        if (id == 1) {
            final BlockPos pos = data.readPos();
            final TileEntity tile = this.field_145850_b.func_175625_s(pos);
            final GuiScreen screen = Minecraft.func_71410_x().field_71462_r;
            if (tile instanceof TileReactorComponent && screen instanceof GuiReactor) {
                ((GuiReactor)screen).component = (TileReactorComponent)tile;
            }
        }
    }
    
    private void checkPlayerCollision() {
        final EntityPlayer player = BrandonsCore.proxy.getClientPlayer();
        final double distance = Math.min(Utils.getDistanceAtoB(new Vec3D((Entity)player).add(0.0, (double)player.eyeHeight, 0.0), Vec3D.getCenter(this.field_174879_c)), Utils.getDistanceAtoB(new Vec3D((Entity)player), Vec3D.getCenter(this.field_174879_c)));
        if (distance < this.getCoreDiameter() / 2.0 + 0.5) {
            final double dMod = 1.0 - distance / Math.max(0.1, this.getCoreDiameter() / 2.0 + 0.5);
            final double offsetX = player.field_70165_t - this.field_174879_c.func_177958_n() + 0.5;
            final double offsetY = player.field_70163_u - this.field_174879_c.func_177956_o() + 0.5;
            final double offsetZ = player.field_70161_v - this.field_174879_c.func_177952_p() + 0.5;
            final double m = 1.0 * dMod;
            player.func_70024_g(offsetX * m, offsetY * m, offsetZ * m);
        }
    }
    
    public void pokeCore(final TileReactorComponent component, final EnumFacing pokeFrom) {
        LogHelper.dev((Object)("Reactor: Core Poked, StructValid: " + this.structureValid));
        if (this.structureValid.value) {
            if (component instanceof TileReactorEnergyInjector && !component.isBound.value) {
                final TileEntity tile = this.field_145850_b.func_175625_s(this.getOffsetPos(this.componentPositions[pokeFrom.func_176745_a()].vec));
                if (tile == this) {
                    this.componentPositions[pokeFrom.func_176745_a()].vec = this.getOffsetVec(component.func_174877_v());
                    component.bindToCore(this);
                    LogHelper.dev((Object)"Reactor: Injector Added!");
                }
            }
            this.validateStructure();
        }
        else {
            this.attemptInitialization();
        }
    }
    
    public void componentBroken(final TileReactorComponent component, final EnumFacing componentSide) {
        if (!this.structureValid.value || this.reactorState.value == ReactorState.BEYOND_HOPE) {
            return;
        }
        if (component instanceof TileReactorEnergyInjector) {
            LogHelper.dev((Object)"Reactor: Component broken! (Injector)");
            final TileEntity tile = this.field_145850_b.func_175625_s(this.getOffsetPos(this.componentPositions[componentSide.func_176745_a()].vec));
            if (tile == component || tile == null) {
                LogHelper.dev((Object)"Reactor: -Removed");
                this.componentPositions[componentSide.func_176745_a()].vec.set(0, 0, 0);
            }
        }
        else if (this.reactorState.value != ReactorState.COLD) {
            LogHelper.dev((Object)"Reactor: Component broken, Structure Invalidated (Unsafe!!!!)");
            if (this.temperature.value > 2000.0) {
                this.reactorState.value = ReactorState.BEYOND_HOPE;
            }
            else if (this.temperature.value >= 350.0) {
                this.minimalBoom();
            }
            else {
                this.reactorState.value = ReactorState.INVALID;
            }
            this.structureValid.value = false;
        }
        else {
            LogHelper.dev((Object)"Reactor: Component broken, Structure Invalidated (Safe)");
            this.structureValid.value = false;
            this.reactorState.value = ReactorState.INVALID;
        }
    }
    
    public void checkBlockIntrusions() {
        if (!(this.field_145850_b instanceof WorldServer)) {
            return;
        }
        if (this.tick % 100 == 0) {
            final double rad = this.getCoreDiameter() * 1.05 / 2.0;
            final Iterable<BlockPos> inRange = BlockPos.func_177980_a(this.field_174879_c.func_177963_a(-rad, -rad, -rad), this.field_174879_c.func_177963_a(rad + 1.0, rad + 1.0, rad + 1.0));
            for (final BlockPos p : inRange) {
                if (!p.equals((Object)this.field_174879_c)) {
                    if (Utils.getDistanceAtoB((double)p.func_177958_n(), (double)p.func_177956_o(), (double)p.func_177952_p(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p()) - 0.5 >= rad) {
                        continue;
                    }
                    if (this.field_145850_b.func_175623_d(p) || this.blockIntrusions.containsKey(p)) {
                        continue;
                    }
                    this.blockIntrusions.put(p, 0);
                }
            }
        }
        if (this.blockIntrusions.size() > 0) {
            final Iterator<Map.Entry<BlockPos, Integer>> i = this.blockIntrusions.entrySet().iterator();
            while (i.hasNext()) {
                final Map.Entry<BlockPos, Integer> entry = i.next();
                final Vec3D iPos = new Vec3D((BlockPos)entry.getKey());
                if (this.field_145850_b.field_73012_v.nextInt(10) == 0) {
                    ((WorldServer)this.field_145850_b).func_180505_a(EnumParticleTypes.FLAME, false, iPos.x, iPos.y, iPos.z, 5, this.field_145850_b.field_73012_v.nextDouble(), this.field_145850_b.field_73012_v.nextDouble(), this.field_145850_b.field_73012_v.nextDouble(), 0.01, new int[0]);
                }
                entry.setValue(entry.getValue() + 1);
                if (entry.getValue() > 100) {
                    i.remove();
                    this.field_145850_b.func_175718_b(2001, (BlockPos)entry.getKey(), Block.func_176210_f(this.field_145850_b.func_180495_p((BlockPos)entry.getKey())));
                    this.field_145850_b.func_175698_g((BlockPos)entry.getKey());
                }
            }
            if (this.tick % 20 == 0 || this.field_145850_b.field_73012_v.nextInt(40) == 0) {
                DESoundHandler.playSoundFromServer(this.field_145850_b, Vec3D.getCenter(this.field_174879_c), SoundEvents.field_187646_bt, SoundCategory.BLOCKS, 1.0f, 0.9f + this.field_145850_b.field_73012_v.nextFloat() * 0.2f, false, 64.0);
            }
        }
    }
    
    public void attemptInitialization() {
        LogHelper.dev((Object)"Reactor: Attempt Initialization");
        if (!this.findComponents()) {
            LogHelper.dev((Object)"Failed fo find components");
            return;
        }
        if (!this.checkStabilizerAxis()) {
            LogHelper.dev((Object)"Failed stabilizer check");
            return;
        }
        if (!this.bindComponents()) {
            LogHelper.dev((Object)"Failed fo bind components");
            return;
        }
        this.structureValid.value = true;
        if (this.reactorState.value == ReactorState.INVALID) {
            if (this.temperature.value <= 100.0) {
                this.reactorState.value = ReactorState.COLD;
            }
            else {
                this.reactorState.value = ReactorState.COOLING;
            }
        }
        LogHelper.dev((Object)"Reactor: Structure Successfully Initialized!\n");
    }
    
    public boolean findComponents() {
        LogHelper.dev((Object)"Reactor: Find Components");
        int stabilizersFound = 0;
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            this.componentPositions[facing.func_176745_a()].vec.set(0, 0, 0);
            int i = 4;
            while (i < 8) {
                final BlockPos searchPos = this.field_174879_c.func_177967_a(facing, i);
                if (!this.field_145850_b.func_175623_d(searchPos)) {
                    final TileEntity searchTile = this.field_145850_b.func_175625_s(searchPos);
                    LogHelper.dev((Object)("Reactor: -Found: " + searchTile));
                    if (!(searchTile instanceof TileReactorComponent) || ((TileReactorComponent)searchTile).facing.value != facing.func_176734_d() || i < 2) {
                        break;
                    }
                    LogHelper.dev((Object)("Set " + facing.func_176745_a() + " " + this.getOffsetVec(searchPos)));
                    this.componentPositions[facing.func_176745_a()].vec = this.getOffsetVec(searchPos);
                    if (searchTile instanceof TileReactorStabilizer) {
                        ++stabilizersFound;
                        break;
                    }
                    break;
                }
                else {
                    ++i;
                }
            }
        }
        LogHelper.dev((Object)("Reactor: Find Components | found " + stabilizersFound + " Stabilizers"));
        return stabilizersFound == 4;
    }
    
    public boolean checkStabilizerAxis() {
        LogHelper.dev((Object)"Reactor: Check Stabilizer Axis");
        for (final EnumFacing.Axis axis : EnumFacing.Axis.values()) {
            boolean axisValid = true;
            for (final EnumFacing facing : FacingUtils.getFacingsAroundAxis(axis)) {
                final TileEntity tile = this.field_145850_b.func_175625_s(this.getOffsetPos(this.componentPositions[facing.func_176745_a()].vec));
                if (!(tile instanceof TileReactorStabilizer) || ((TileReactorStabilizer)tile).facing.value != facing.func_176734_d()) {
                    axisValid = false;
                    break;
                }
            }
            if (axisValid) {
                this.stabilizerAxis.value = (Enum)axis;
                LogHelper.dev((Object)("Reactor: -Found Valid Axis: " + axis));
                return true;
            }
        }
        return false;
    }
    
    public boolean bindComponents() {
        LogHelper.dev((Object)"Reactor: Binding Components");
        int stabilizersBound = 0;
        for (int i = 0; i < 6; ++i) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.getOffsetPos(this.componentPositions[i].vec));
            if (tile instanceof TileReactorComponent) {
                ((TileReactorComponent)tile).bindToCore(this);
                if (tile instanceof TileReactorStabilizer) {
                    ++stabilizersBound;
                }
            }
        }
        return stabilizersBound == 4;
    }
    
    public boolean validateStructure() {
        LogHelper.dev((Object)"Reactor: Validate Structure");
        for (final EnumFacing facing : FacingUtils.getFacingsAroundAxis((EnumFacing.Axis)this.stabilizerAxis.value)) {
            BlockPos pos = this.getOffsetPos(this.componentPositions[facing.func_176745_a()].vec);
            if (!this.field_145850_b.func_175726_f(pos).func_177410_o()) {
                return true;
            }
            TileEntity tile = this.field_145850_b.func_175625_s(pos);
            LogHelper.dev((Object)("Reactor: Validate Stabilizer: " + tile));
            if (!(tile instanceof TileReactorStabilizer) || !((TileReactorStabilizer)tile).getCorePos().equals((Object)this.field_174879_c)) {
                LogHelper.dev((Object)"Reactor: Structure Validation Failed!!!");
                return false;
            }
            for (final ManagedVec3I vec : this.componentPositions) {
                pos = this.getOffsetPos(vec.vec);
                tile = this.field_145850_b.func_175625_s(pos);
                if (tile instanceof TileReactorEnergyInjector && !((TileReactorEnergyInjector)tile).isBound.value) {
                    ((TileReactorEnergyInjector)tile).bindToCore(this);
                }
                if (tile instanceof TileReactorComponent && ((TileReactorComponent)tile).getCorePos().equals((Object)this.field_174879_c) && !((TileReactorComponent)tile).isBound.value) {
                    LogHelper.warn((Object)"Detected a reactor component in an invalid state. This is likely due to a recent bug that has since been fixed. The state of this component will now be corrected.");
                    ((TileReactorComponent)tile).bindToCore(this);
                }
            }
        }
        LogHelper.dev((Object)"Reactor: Structure Validated!");
        return true;
    }
    
    private void minimalBoom() {
        IBlockState lava = Blocks.field_150356_k.func_176223_P();
        LogHelper.dev(FluidRegistry.isFluidRegistered("pyrotheum"));
        if (FluidRegistry.isFluidRegistered("pyrotheum")) {
            final Fluid pyro = FluidRegistry.getFluid("pyrotheum");
            if (pyro.canBePlacedInWorld()) {
                lava = pyro.getBlock().func_176223_P();
            }
        }
        final Vec3D vec = Vec3D.getCenter(this.field_174879_c);
        this.field_145850_b.func_175698_g(this.field_174879_c);
        this.field_145850_b.func_72876_a((Entity)null, vec.x, vec.y, vec.z, 8.0f, true);
        for (int c = 25 + this.field_145850_b.field_73012_v.nextInt(25), i = 0; i < c; ++i) {
            final EntityFallingBlock entity = new EntityFallingBlock(this.field_145850_b, vec.x, vec.y, vec.z, lava);
            entity.field_145812_b = 1;
            entity.field_145813_c = false;
            final double vMod = 0.5 + 2.0 * this.field_145850_b.field_73012_v.nextDouble();
            entity.func_70024_g((this.field_145850_b.field_73012_v.nextDouble() - 0.5) * vMod, this.field_145850_b.field_73012_v.nextDouble() / 1.5 * vMod, (this.field_145850_b.field_73012_v.nextDouble() - 0.5) * vMod);
            this.field_145850_b.func_72838_d((Entity)entity);
        }
    }
    
    private BlockPos getOffsetPos(final Vec3I vec) {
        return this.field_174879_c.func_177973_b((Vec3i)vec.getPos());
    }
    
    private Vec3I getOffsetVec(final BlockPos offsetPos) {
        return new Vec3I(this.field_174879_c.func_177973_b((Vec3i)offsetPos));
    }
    
    public TileReactorComponent getComponent(final EnumFacing facing) {
        final TileEntity tile = this.field_145850_b.func_175625_s(this.getOffsetPos(this.componentPositions[facing.func_176745_a()].vec));
        if (tile instanceof TileReactorComponent && ((TileReactorComponent)tile).facing.value == facing.func_176734_d()) {
            return (TileReactorComponent)tile;
        }
        return null;
    }
    
    public int injectEnergy(final int rf) {
        int received = 0;
        if (this.reactorState.value == ReactorState.WARMING_UP) {
            if (!this.startupInitialized.value) {
                return 0;
            }
            if (this.shieldCharge.value < this.maxShieldCharge.value / 2.0) {
                received = Math.min(rf, (int)(this.maxShieldCharge.value / 2.0) - (int)this.shieldCharge.value + 1);
                final ManagedDouble shieldCharge = this.shieldCharge;
                shieldCharge.value += received;
                if (this.shieldCharge.value > this.maxShieldCharge.value / 2.0) {
                    this.shieldCharge.value = this.maxShieldCharge.value / 2.0;
                }
            }
            else if (this.saturation.value < this.maxSaturation.value / 2) {
                received = Math.min(rf, this.maxSaturation.value / 2 - this.saturation.value);
                final ManagedInt saturation = this.saturation;
                saturation.value += received;
            }
            else if (this.temperature.value < 2000.0) {
                received = rf;
                final ManagedDouble temperature = this.temperature;
                temperature.value += received / (1000.0 + this.reactableFuel.value * 10.0);
                if (this.temperature.value > 2500.0) {
                    this.temperature.value = 2500.0;
                }
            }
        }
        else if (this.reactorState.value == ReactorState.RUNNING || this.reactorState.value == ReactorState.STOPPING) {
            double tempFactor = 1.0;
            if (this.temperature.value > 15000.0) {
                tempFactor = 1.0 - Math.min(1.0, (this.temperature.value - 15000.0) / 10000.0);
            }
            final ManagedDouble shieldCharge2 = this.shieldCharge;
            shieldCharge2.value += Math.min(rf * (1.0 - this.shieldCharge.value / this.maxShieldCharge.value), this.maxShieldCharge.value - this.shieldCharge.value) * tempFactor;
            if (this.shieldCharge.value > this.maxShieldCharge.value) {
                this.shieldCharge.value = this.maxShieldCharge.value;
            }
            return rf;
        }
        return received;
    }
    
    public boolean canRenderBreaking() {
        return true;
    }
    
    public boolean shouldRenderInPass(final int pass) {
        return true;
    }
    
    public AxisAlignedBB getRenderBoundingBox() {
        return TileReactorCore.INFINITE_EXTENT_AABB;
    }
    
    public double func_145833_n() {
        return 40960.0;
    }
    
    public double getCoreDiameter() {
        double volume = (this.reactableFuel.value + this.convertedFuel.value) / 1296.0;
        volume *= 1.0 + this.temperature.value / 10000.0 * 10.0;
        final double diameter = Math.cbrt(volume / 3.141592653589793) * 2.0;
        return Math.max(0.5, diameter);
    }
    
    public static class Roller
    {
        public Vec3D pos;
        public Vec3D lastPos;
        public double direction;
        private World world;
        private double diameter;
        public double fallVelocity;
        public double speed;
        public int age;
        
        public Roller(final Vec3D pos, final World world, final double diameter) {
            this.fallVelocity = 0.0;
            this.speed = 0.0;
            this.age = 0;
            this.pos = pos;
            this.lastPos = pos.copy();
            this.direction = world.field_73012_v.nextDouble() * 3.141592653589793 * 2.0;
            this.world = world;
            this.diameter = diameter / 2.0 + 1.0;
            this.speed = -0.3;
        }
        
        public void update() {
            this.lastPos = this.pos.copy();
            final double x = Math.cos(this.direction);
            final double z = Math.sin(this.direction);
            BlockPos p = this.pos.getPos();
            if (this.world.func_175623_d(p) || this.world.func_180495_p(p).func_177230_c() == DEFeatures.reactorCore) {
                while ((this.world.func_175623_d(p) || this.world.func_180495_p(p).func_177230_c() == DEFeatures.reactorCore) && p.func_177956_o() > 0) {
                    p = p.func_177977_b();
                }
            }
            else {
                while (!this.world.func_175623_d(p)) {
                    p = p.func_177984_a();
                }
            }
            final int y = p.func_177956_o();
            if (this.pos.y > y + this.diameter) {
                this.fallVelocity += 0.1;
            }
            else {
                this.fallVelocity = 0.0;
            }
            final Vec3D pos = this.pos;
            pos.y -= this.fallVelocity;
            if (this.pos.y < y + this.diameter && this.fallVelocity > 0.0) {
                this.pos.y = y + this.diameter;
            }
            if (y + this.diameter > this.pos.y) {
                final Vec3D pos2 = this.pos;
                pos2.y += (y + this.diameter - this.pos.y) * Math.max(this.speed, 0.1);
            }
            if (this.speed < 0.5 && this.fallVelocity == 0.0) {
                this.speed += 0.01;
            }
            if (this.speed > 0.0) {
                this.pos.add(x * this.speed, 0.0, z * this.speed);
            }
            ++this.age;
        }
    }
    
    public enum ReactorState
    {
        INVALID(false), 
        COLD(false), 
        WARMING_UP(true), 
        RUNNING(true), 
        STOPPING(true), 
        COOLING(true), 
        BEYOND_HOPE(true);
        
        private final boolean shieldActive;
        
        private ReactorState(final boolean shieldActive) {
            this.shieldActive = shieldActive;
        }
        
        public boolean isShieldActive() {
            return this.shieldActive;
        }
        
        @SideOnly(Side.CLIENT)
        public String localize() {
            final TextFormatting[] colours = { TextFormatting.RED, TextFormatting.DARK_AQUA, TextFormatting.LIGHT_PURPLE, TextFormatting.GREEN, TextFormatting.LIGHT_PURPLE, TextFormatting.LIGHT_PURPLE, TextFormatting.DARK_RED };
            return colours[this.ordinal()] + I18n.func_135052_a("gui.reactor.status." + this.name().toLowerCase(Locale.ENGLISH) + ".info", new Object[0]);
        }
    }
}
