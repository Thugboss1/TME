// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import codechicken.lib.data.MCDataOutput;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.machines.EntityDetector;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.server.MinecraftServer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import com.brandon3055.brandonscore.BrandonsCore;
import net.minecraftforge.fml.common.network.internal.FMLNetworkHandler;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.data.MCDataInput;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import com.brandon3055.brandonscore.client.particle.BCParticle;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import com.brandon3055.draconicevolution.client.render.particle.ParticleStarSpark;
import net.minecraft.util.math.MathHelper;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.entity.Entity;
import java.util.ArrayList;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import com.brandon3055.brandonscore.lib.TileEntityFilter;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.datamanager.ManagedByte;
import com.brandon3055.brandonscore.lib.datamanager.ManagedShort;
import cofh.redstoneflux.api.IEnergyReceiver;
import net.minecraft.util.ITickable;
import com.brandon3055.brandonscore.lib.IRedstoneEmitter;
import com.brandon3055.brandonscore.lib.IActivatableTile;
import com.brandon3055.brandonscore.blocks.TileEnergyBase;

public class TileEntityDetector extends TileEnergyBase implements IActivatableTile, IRedstoneEmitter, ITickable, IEnergyReceiver
{
    public float hRot;
    public float yRot;
    public float lthRot;
    public float ltyRot;
    public final ManagedShort PULSE_RATE;
    public final ManagedShort RANGE;
    public final ManagedByte RS_MIN_DETECTION;
    public final ManagedByte RS_MAX_DETECTION;
    public final ManagedBool PULSE_RS_MODE;
    public final ManagedByte OUTPUT_STRENGTH;
    private int pulseTimer;
    private int pulseDuration;
    public TileEntityFilter entityFilter;
    public List<String> playerNames;
    private boolean hasCheckedAdvanced;
    private boolean advanced;
    private AxisAlignedBB AABB;
    
    public TileEntityDetector() {
        this.hRot = 0.0f;
        this.yRot = 1.5707964f;
        this.lthRot = 0.0f;
        this.ltyRot = 0.0f;
        this.PULSE_RATE = (ManagedShort)this.register("PULSE_RATE", (IManagedData)new ManagedShort(30)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANGE = (ManagedShort)this.register("RANGE", (IManagedData)new ManagedShort(10)).saveToTile().saveToItem().syncViaTile().finish();
        this.RS_MIN_DETECTION = (ManagedByte)this.register("RS_MIN_DETECTION", (IManagedData)new ManagedByte(1)).saveToTile().saveToItem().syncViaTile().finish();
        this.RS_MAX_DETECTION = (ManagedByte)this.register("RS_MAX_DETECTION", (IManagedData)new ManagedByte(1)).saveToTile().saveToItem().syncViaTile().finish();
        this.PULSE_RS_MODE = (ManagedBool)this.register("PULSE_RS_MODE", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
        this.OUTPUT_STRENGTH = (ManagedByte)this.register("OUTPUT_STRENGTH", (IManagedData)new ManagedByte(0)).saveToTile().finish();
        this.pulseTimer = -1;
        this.pulseDuration = 0;
        this.entityFilter = new TileEntityFilter((TileBCBase)this, (byte)32) {
            public boolean isListEnabled() {
                return TileEntityDetector.this.isAdvanced();
            }
            
            public boolean isOtherSelectorEnabled() {
                return TileEntityDetector.this.isAdvanced();
            }
            
            public boolean isTypeSelectionEnabled() {
                return true;
            }
        };
        this.playerNames = new ArrayList<String>();
        this.hasCheckedAdvanced = false;
        this.advanced = false;
        this.AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
        this.setEnergySyncMode().syncViaContainer();
        this.setCapacityAndTransfer(512000, 32000, 0);
    }
    
    public void func_73660_a() {
        super.update();
        if (this.field_145850_b.field_72995_K) {
            this.updateAnimation();
            return;
        }
        if (this.pulseTimer == -1) {
            this.pulseTimer = this.PULSE_RATE.value;
        }
        else if (this.pulseTimer > 0) {
            --this.pulseTimer;
        }
        else if (this.pulseTimer <= 0) {
            if (this.energyStorage.getEnergyStored() >= this.getPulseCost()) {
                this.pulseTimer = this.PULSE_RATE.value;
                this.doScanPulse();
            }
            else {
                this.pulseTimer = 10;
            }
        }
        if (this.OUTPUT_STRENGTH.value > 0 && this.PULSE_RS_MODE.value && this.pulseDuration <= 0) {
            this.OUTPUT_STRENGTH.value = 0;
            this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), true);
        }
        else {
            --this.pulseDuration;
        }
    }
    
    @SideOnly(Side.CLIENT)
    private void updateAnimation() {
        final List<Entity> entities = this.entityFilter.filterEntities(this.field_145850_b.func_72872_a((Class)Entity.class, new AxisAlignedBB(this.field_174879_c, this.field_174879_c.func_177982_a(1, 1, 1)).func_72314_b((double)this.RANGE.value, (double)this.RANGE.value, (double)this.RANGE.value)));
        Entity closest = null;
        double closestDist = -1.0;
        for (final Entity entity : entities) {
            if (closest == null) {
                closest = entity;
                closestDist = entity.func_174831_c(this.field_174879_c);
            }
            else {
                if (entity.func_174831_c(this.field_174879_c) >= closestDist) {
                    continue;
                }
                closest = entity;
                closestDist = entity.func_174831_c(this.field_174879_c);
            }
        }
        this.lthRot = this.hRot;
        this.ltyRot = this.yRot;
        if (closest != null) {
            final double xDist = closest.field_70165_t - (this.func_174877_v().func_177958_n() + 0.5f);
            final double zDist = closest.field_70161_v - (this.func_174877_v().func_177952_p() + 0.5f);
            final double yDist = closest.field_70163_u + closest.func_70047_e() - (this.field_174879_c.func_177956_o() + 0.5f);
            final double dist = Utils.getDistanceAtoB(Vec3D.getCenter(this.field_174879_c), new Vec3D(closest));
            final float thRot = (float)MathHelper.func_181159_b(zDist, xDist);
            final float tyRot = (float)MathHelper.func_181159_b(dist, yDist);
            this.hRot = thRot;
            if (this.hRot < 0.0f && this.lthRot > 0.5) {
                this.hRot += (float)6.283185307179586;
            }
            this.yRot = tyRot;
            if (this.hRot - this.lthRot > 0.5) {
                this.hRot = this.lthRot + 0.5f;
            }
            else if (this.hRot - this.lthRot < -0.5) {
                this.hRot = this.lthRot - 0.5f;
            }
            if (this.yRot - this.ltyRot > 0.1) {
                this.yRot = this.ltyRot + 0.1f;
            }
            else if (this.yRot - this.ltyRot < -0.1) {
                this.yRot = this.ltyRot - 0.1f;
            }
        }
        else {
            this.hRot += (float)0.02;
            this.hRot %= 6.2831855f;
            if (this.hRot < 0.0f && this.lthRot > 0.5) {
                this.hRot += (float)6.283185307179586;
            }
            if (this.yRot % 3.141592653589793 > 1.5707963267948966) {
                this.yRot -= (float)0.02;
            }
            if (this.yRot % 3.141592653589793 < 1.5707963267948966) {
                this.yRot += (float)0.02;
            }
        }
        ParticleStarSpark spark = new ParticleStarSpark(this.field_145850_b, Vec3D.getCenter(this.field_174879_c).add((-0.5 + this.field_145850_b.field_73012_v.nextDouble()) * 0.1, 0.005, (-0.5 + this.field_145850_b.field_73012_v.nextDouble()) * 0.1));
        spark.setSizeAndRandMotion(0.4000000059604645 * (this.field_145850_b.field_73012_v.nextFloat() + 0.1), 0.02, 0.0, 0.02);
        spark.setMaxAge(30, 10);
        spark.setGravity(2.0E-4);
        spark.setAirResistance(0.02f);
        spark.setColour(0.0f, 1.0f, 1.0f);
        BCEffectHandler.spawnFXDirect(DEParticles.DE_SHEET, (BCParticle)spark);
        final int i = this.field_145850_b.field_73012_v.nextInt(4);
        final double x = i / 2;
        final double z = i % 2;
        spark = new ParticleStarSpark(this.field_145850_b, new Vec3D(this.field_174879_c).add(0.14 + x * 0.72, 0.17, 0.14 + z * 0.72));
        spark.setSizeAndRandMotion(0.30000001192092896 * (this.field_145850_b.field_73012_v.nextFloat() + 0.2), 0.002, 0.0, 0.002);
        spark.setGravity(2.0E-4);
        spark.sparkSize = 0.15f;
        if (this.isAdvanced()) {
            spark.setColour(1.0f, 0.7f, 0.0f);
        }
        else {
            spark.setColour(0.3f, 0.0f, 1.0f);
        }
        BCEffectHandler.spawnFXDirect(DEParticles.DE_SHEET, (BCParticle)spark);
    }
    
    public void doScanPulse() {
        final List<Entity> entities = this.entityFilter.filterEntities(this.field_145850_b.func_72872_a((Class)Entity.class, new AxisAlignedBB(this.field_174879_c, this.field_174879_c.func_177982_a(1, 1, 1)).func_72314_b((double)this.RANGE.value, (double)this.RANGE.value, (double)this.RANGE.value)));
        final double min = this.RS_MIN_DETECTION.value - 1;
        final double max = this.RS_MAX_DETECTION.value;
        final int eCount = entities.size();
        int output;
        if (min == max) {
            output = ((eCount > min) ? 15 : 0);
        }
        else if (max - min == 15.0) {
            output = (int)Math.max(0.0, Math.min(15.0, eCount - min));
        }
        else {
            output = (int)Math.max(0.0, Math.min(15.0, Utils.map((double)eCount, min, max, 0.0, 15.0)));
        }
        if (this.OUTPUT_STRENGTH.value != output) {
            this.OUTPUT_STRENGTH.value = (byte)output;
            this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), true);
        }
        if (this.PULSE_RS_MODE.value) {
            this.pulseDuration = 2;
        }
        this.energyStorage.modifyEnergyStored(-this.getPulseCost());
    }
    
    public void adjustPulseRate(final boolean decrement, final boolean shift) {
        this.sendPacketToServer(output -> output.writeBoolean(decrement), (int)(shift ? 1 : 0));
    }
    
    public void adjustRange(final boolean decrement, final boolean shift) {
        this.sendPacketToServer(output -> output.writeBoolean(decrement), shift ? 3 : 2);
    }
    
    public void adjustRSMin(final boolean decrement, final boolean shift) {
        this.sendPacketToServer(output -> output.writeBoolean(decrement), shift ? 5 : 4);
    }
    
    public void adjustRSMax(final boolean decrement, final boolean shift) {
        this.sendPacketToServer(output -> output.writeBoolean(decrement), shift ? 7 : 6);
    }
    
    public void togglePulsemode() {
        this.sendPacketToServer(output -> output.writeBoolean(false), 8);
    }
    
    public void receivePacketFromClient(final MCDataInput data, final EntityPlayerMP client, final int id) {
        if (id <= 8) {
            final boolean decrement = data.readBoolean();
            final boolean shift = id % 2 == 1;
            switch (id) {
                case 0:
                case 1: {
                    final int min = this.isAdvanced() ? 5 : 30;
                    final int max = 1200;
                    final int change = shift ? 100 : 5;
                    final ManagedShort pulse_RATE = this.PULSE_RATE;
                    pulse_RATE.value += (short)(decrement ? (-change) : change);
                    if (this.PULSE_RATE.value < min) {
                        this.PULSE_RATE.value = (short)min;
                    }
                    else if (this.PULSE_RATE.value > max) {
                        this.PULSE_RATE.value = (short)max;
                    }
                    this.pulseTimer = this.PULSE_RATE.value;
                    break;
                }
                case 2:
                case 3: {
                    final int min = 1;
                    final int max = this.isAdvanced() ? 64 : 16;
                    final int change = shift ? 5 : 1;
                    final ManagedShort range = this.RANGE;
                    range.value += (short)(decrement ? (-change) : change);
                    if (this.RANGE.value < min) {
                        this.RANGE.value = (short)min;
                        break;
                    }
                    if (this.RANGE.value > max) {
                        this.RANGE.value = (short)max;
                        break;
                    }
                    break;
                }
                case 4:
                case 5: {
                    final int change = shift ? 5 : 1;
                    int value = this.RS_MIN_DETECTION.value + (decrement ? (-change) : change);
                    final int max = this.RS_MAX_DETECTION.value;
                    if (value < 0) {
                        value = 0;
                    }
                    else if (value > max) {
                        value = max;
                    }
                    this.RS_MIN_DETECTION.value = (byte)value;
                    break;
                }
                case 6:
                case 7: {
                    final int change = shift ? 5 : 1;
                    int value = this.RS_MAX_DETECTION.value + (decrement ? (-change) : change);
                    final int min = this.RS_MIN_DETECTION.value;
                    if (value < min) {
                        value = min;
                    }
                    else if (value > 127) {
                        value = 127;
                    }
                    this.RS_MAX_DETECTION.value = (byte)value;
                    break;
                }
                case 8: {
                    this.PULSE_RS_MODE.value = !this.PULSE_RS_MODE.value;
                    break;
                }
            }
        }
        if (id == this.entityFilter.packetID) {
            this.entityFilter.receiveConfigFromClient(data.readNBTTagCompound());
        }
    }
    
    public boolean onBlockActivated(final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!this.field_145850_b.field_72995_K) {
            FMLNetworkHandler.openGui(player, (Object)DraconicEvolution.instance, 6, this.field_145850_b, this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p());
            final MinecraftServer server = BrandonsCore.proxy.getMCServer();
            if (server != null) {
                final NBTTagList list = new NBTTagList();
                for (final String name : server.func_184103_al().func_72369_d()) {
                    list.func_74742_a((NBTBase)new NBTTagString(name));
                }
                final NBTTagCompound compound = new NBTTagCompound();
                compound.func_74782_a("List", (NBTBase)list);
                this.sendPacketToClient((EntityPlayerMP)player, output -> output.writeNBTTagCompound(compound), 16);
            }
        }
        return true;
    }
    
    public int getWeakPower(final IBlockState blockState, final EnumFacing side) {
        return this.OUTPUT_STRENGTH.value;
    }
    
    public int getStrongPower(final IBlockState blockState, final EnumFacing side) {
        return this.OUTPUT_STRENGTH.value;
    }
    
    public void receivePacketFromServer(final MCDataInput data, final int id) {
        if (id == 16) {
            final NBTTagList list = data.readNBTTagCompound().func_150295_c("List", 8);
            this.playerNames.clear();
            for (int i = 0; i < list.func_74745_c(); ++i) {
                this.playerNames.add(list.func_150307_f(i));
            }
        }
    }
    
    public int getPulseCost() {
        return (int)(125.0 * Math.pow(this.RANGE.value, 1.5) * DEConfig.entityDetectorPowerModifier);
    }
    
    public boolean hasFastRenderer() {
        return false;
    }
    
    public boolean isAdvanced() {
        if (!this.hasCheckedAdvanced && this.field_145850_b != null) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.advanced = (boolean)state.func_177229_b((IProperty)EntityDetector.ADVANCED);
            this.hasCheckedAdvanced = true;
        }
        return this.advanced;
    }
    
    public void writeExtraNBT(final NBTTagCompound compound) {
        super.writeExtraNBT(compound);
        this.entityFilter.writeToNBT(compound);
    }
    
    public void readExtraNBT(final NBTTagCompound compound) {
        super.readExtraNBT(compound);
        this.entityFilter.readFromNBT(compound);
    }
    
    public void writeToItemStack(final NBTTagCompound tileCompound, final boolean willHarvest) {
        super.writeToItemStack(tileCompound, willHarvest);
        this.entityFilter.writeToNBT(tileCompound);
    }
    
    public void readFromItemStack(final NBTTagCompound tileCompound) {
        super.readFromItemStack(tileCompound);
        this.entityFilter.readFromNBT(tileCompound);
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB(this.field_174879_c, this.field_174879_c.func_177982_a(1, 1, 1));
    }
}
