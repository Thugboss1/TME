// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import java.util.Iterator;
import com.brandon3055.draconicevolution.DEConfig;
import com.brandon3055.brandonscore.client.particle.BCParticle;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import net.minecraft.util.SoundCategory;
import net.minecraft.client.audio.ISound;
import net.minecraftforge.fml.client.FMLClientHandler;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import com.brandon3055.brandonscore.lib.Vec3D;
import java.util.LinkedList;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.data.MCDataInput;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.draconicevolution.client.render.effect.EffectTrackerCelestialManipulator;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.client.sound.CelestialModifierSound;
import com.brandon3055.brandonscore.lib.datamanager.ManagedByte;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.IChangeListener;
import cofh.redstoneflux.api.IEnergyReceiver;
import net.minecraft.util.ITickable;
import com.brandon3055.brandonscore.blocks.TileEnergyBase;

public class TileCelestialManipulator extends TileEnergyBase implements ITickable, IEnergyReceiver, IChangeListener
{
    public final ManagedBool WEATHER_MODE;
    public final ManagedBool ACTIVE;
    public final ManagedBool weatherToggleRunning;
    public final ManagedBool timeWarpRunning;
    public final ManagedBool timeWarpStopping;
    public final ManagedBool redstoneSignal;
    public final ManagedByte rsMode;
    public int timer;
    public boolean storm;
    public boolean rain;
    public long targetTime;
    @SideOnly(Side.CLIENT)
    private CelestialModifierSound sound;
    @SideOnly(Side.CLIENT)
    private List<EffectTrackerCelestialManipulator> effects;
    private String[] ACTIONS;
    
    public TileCelestialManipulator() {
        this.WEATHER_MODE = (ManagedBool)this.register("WEATHER_MODE", (IManagedData)new ManagedBool(true)).syncViaTile().saveToTile().finish();
        this.ACTIVE = (ManagedBool)this.register("ACTIVE", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().finish();
        this.weatherToggleRunning = (ManagedBool)this.register("weatherToggleRunning", (IManagedData)new ManagedBool(false)).syncViaTile().finish();
        this.timeWarpRunning = (ManagedBool)this.register("timeWarpRunning", (IManagedData)new ManagedBool(false)).syncViaTile().finish();
        this.timeWarpStopping = (ManagedBool)this.register("timeWarpStopping", (IManagedData)new ManagedBool(false)).syncViaTile().finish();
        this.redstoneSignal = (ManagedBool)this.register("redstoneSignal", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().finish();
        this.rsMode = (ManagedByte)this.register("rsMode", (IManagedData)new ManagedByte(0)).syncViaContainer().saveToTile().finish();
        this.timer = 0;
        this.storm = false;
        this.rain = false;
        this.ACTIONS = new String[] { "STOP_RAIN", "START_RAIN", "START_STORM", "SUN_RISE", "MID_DAY", "SUN_SET", "MOON_RISE", "MIDNIGHT", "MOON_SET", "SKIP_24" };
        this.setCapacityAndTransfer(4000000, 4000000, 4000000);
        this.setEnergySyncMode().syncViaContainer();
    }
    
    public void func_73660_a() {
        super.update();
        if (this.weatherToggleRunning.value) {
            ++this.timer;
            if (this.field_145850_b.field_72995_K) {
                this.updateWeatherEffects();
            }
            else if (this.timer >= 230) {
                this.timer = 0;
                this.weatherToggleRunning.value = false;
                this.field_145850_b.func_72912_H().func_76084_b(this.rain);
                this.field_145850_b.func_72912_H().func_76069_a(this.storm);
                final int time = 12000 + this.field_145850_b.field_73012_v.nextInt(24000);
                this.field_145850_b.func_72912_H().func_76080_g(this.rain ? time : 0);
                this.field_145850_b.func_72912_H().func_176142_i(this.rain ? 0 : time);
            }
        }
        else if (this.timeWarpRunning.value) {
            ++this.timer;
            if (this.field_145850_b.field_72995_K) {
                this.updateSunEffect();
            }
            if (this.timer > 100) {
                if (this.getEnergyStored() > 320) {
                    final int extracted = this.energyStorage.extractEnergy(16000, true);
                    final int ticks = extracted / 320;
                    this.energyStorage.extractEnergy(ticks * 320, false);
                    this.field_145850_b.func_72877_b(this.field_145850_b.func_72820_D() + ticks);
                }
                if (!this.field_145850_b.field_72995_K && this.field_145850_b.func_72820_D() >= this.targetTime) {
                    this.stopTimeWarp();
                }
            }
        }
        else if (this.timeWarpStopping.value) {
            if (this.timer > 100) {
                this.timer = 100;
            }
            --this.timer;
            if (this.timer <= 0 && !this.field_145850_b.field_72995_K) {
                this.timeWarpStopping.value = false;
            }
            if (this.field_145850_b.field_72995_K && this.timer >= 0) {
                this.updateSunEffect();
            }
            else if (this.field_145850_b.field_72995_K) {
                if (this.effects != null) {
                    this.effects.clear();
                }
                if (this.sound != null) {
                    this.sound.kill();
                    this.sound = null;
                }
            }
        }
        else if (this.ACTIVE.value) {
            this.ACTIVE.value = false;
        }
        else if (this.field_145850_b.field_72995_K) {
            this.standbyParticleEffect();
        }
    }
    
    public void toggleWeather(final boolean rain, final boolean storm) {
        if (this.field_145850_b.field_72995_K || this.ACTIVE.value) {
            return;
        }
        this.storm = storm;
        this.rain = rain;
        this.timer = 0;
        this.weatherToggleRunning.value = true;
        this.ACTIVE.value = true;
    }
    
    public void startTimeWarp(final long targetTime) {
        this.ACTIVE.value = true;
        this.targetTime = targetTime;
        this.timer = 0;
        this.timeWarpRunning.value = true;
    }
    
    public void stopTimeWarp() {
        this.timeWarpRunning.value = false;
        this.timeWarpStopping.value = true;
    }
    
    public void receivePacketFromClient(final MCDataInput data, final EntityPlayerMP client, final int id) {
        if (id == 0) {
            this.handleInteract(data.readString(), (EntityPlayer)client);
        }
        else if (id == 1) {
            final int intValue = data.readInt();
            if (intValue >= 0 && intValue <= 9) {
                this.rsMode.value = (byte)intValue;
            }
        }
    }
    
    public void handleInteract(final String action, final EntityPlayer player) {
        if (action.endsWith("STOP") && this.ACTIVE.value && this.timeWarpRunning.value) {
            this.stopTimeWarp();
            return;
        }
        if (this.ACTIVE.value) {
            this.sendMessage((ITextComponent)new TextComponentTranslation("msg.de.alreadyRunning.txt", new Object[0]), player);
            return;
        }
        switch (action) {
            case "WEATHER_MODE": {
                this.WEATHER_MODE.value = true;
                return;
            }
            case "SUN_MODE": {
                this.WEATHER_MODE.value = false;
                return;
            }
            case "STOP_RAIN": {
                if (!this.field_145850_b.func_72896_J()) {
                    this.sendMessage((ITextComponent)new TextComponentTranslation("msg.de.notRaining.txt", new Object[0]), player);
                    return;
                }
                if (this.getEnergyStored() < 256000) {
                    this.sendMessage(new TextComponentTranslation("msg.de.insufficientPower.txt", new Object[0]).func_150258_a(" (256000RF)"), player);
                    return;
                }
                this.energyStorage.modifyEnergyStored(-256000);
                this.toggleWeather(false, false);
                LogHelper.info((Object)("Stopped rain! Cause: " + this.field_174879_c));
                return;
            }
            case "START_RAIN": {
                if (this.field_145850_b.func_72896_J()) {
                    this.sendMessage((ITextComponent)new TextComponentTranslation("msg.de.alreadyRaining.txt", new Object[0]), player);
                    return;
                }
                if (this.getEnergyStored() < 256000) {
                    this.sendMessage(new TextComponentTranslation("msg.de.insufficientPower.txt", new Object[0]).func_150258_a(" (256000RF)"), player);
                    return;
                }
                this.energyStorage.modifyEnergyStored(-256000);
                this.toggleWeather(true, false);
                LogHelper.info((Object)("Started rain! Cause: " + this.field_174879_c));
                return;
            }
            case "START_STORM": {
                if (this.field_145850_b.func_72896_J() && this.field_145850_b.func_72911_I()) {
                    this.sendMessage((ITextComponent)new TextComponentTranslation("msg.de.alreadyStorm.txt", new Object[0]), player);
                    return;
                }
                if (this.getEnergyStored() < 384000) {
                    this.sendMessage(new TextComponentTranslation("msg.de.insufficientPower.txt", new Object[0]).func_150258_a(" (384000RF)"), player);
                    return;
                }
                this.energyStorage.modifyEnergyStored(-384000);
                this.toggleWeather(true, true);
                LogHelper.info((Object)("Started storm! Cause: " + this.field_174879_c));
                return;
            }
            case "SUN_RISE": {
                this.startTimeWarp(this.field_145850_b.func_72820_D() + this.calculateTimeTill(0));
                LogHelper.info((Object)("Set time to sunrise! Cause: " + this.field_174879_c));
                break;
            }
            case "MID_DAY": {
                this.startTimeWarp(this.field_145850_b.func_72820_D() + this.calculateTimeTill(5900));
                LogHelper.info((Object)("Set time to midday! Cause: " + this.field_174879_c));
                break;
            }
            case "SUN_SET": {
                this.startTimeWarp(this.field_145850_b.func_72820_D() + this.calculateTimeTill(12000));
                LogHelper.info((Object)("Set time to sunset! Cause: " + this.field_174879_c));
                break;
            }
            case "MOON_RISE": {
                this.startTimeWarp(this.field_145850_b.func_72820_D() + this.calculateTimeTill(13000));
                LogHelper.info((Object)("Set time to moonrise! Cause: " + this.field_174879_c));
                break;
            }
            case "MIDNIGHT": {
                this.startTimeWarp(this.field_145850_b.func_72820_D() + this.calculateTimeTill(17900));
                LogHelper.info((Object)("Set time to midnight! Cause: " + this.field_174879_c));
                break;
            }
            case "MOON_SET": {
                this.startTimeWarp(this.field_145850_b.func_72820_D() + this.calculateTimeTill(22500));
                LogHelper.info((Object)("Set time to moonset! Cause: " + this.field_174879_c));
                break;
            }
            case "SKIP_24": {
                this.startTimeWarp(this.field_145850_b.func_72820_D() + 24000L);
                LogHelper.info((Object)("Skipped one day! Cause: " + this.field_174879_c));
                break;
            }
        }
    }
    
    private void sendMessage(final ITextComponent message, final EntityPlayer player) {
        if (player != null) {
            player.func_145747_a(message);
        }
    }
    
    private int calculateTimeTill(final int time) {
        final int currentTime = (int)(this.field_145850_b.func_72820_D() % 24000L);
        return (currentTime > time) ? (24000 - (currentTime - time)) : (time - currentTime);
    }
    
    @SideOnly(Side.CLIENT)
    public void startWeatherEffect() {
        this.timer = 0;
        this.effects = new LinkedList<EffectTrackerCelestialManipulator>();
        for (int i = 0; i < 8; ++i) {
            this.effects.add(new EffectTrackerCelestialManipulator(this.field_145850_b, Vec3D.getCenter(this.field_174879_c).add(0.0, 1.5, 0.0), Vec3D.getCenter(this.field_174879_c).add(0.0, 1.5, 0.0)));
        }
        final Vec3D vec = Vec3D.getCenter(this.field_174879_c.func_177982_a(0, 1, 0));
        (this.sound = new CelestialModifierSound(DESoundHandler.electricBuzz)).updateSound(vec, 0.01f, 0.5f);
        FMLClientHandler.instance().getClient().func_147118_V().func_147682_a((ISound)this.sound);
        this.field_145850_b.func_184134_a(vec.x, vec.y, vec.z, DESoundHandler.fusionComplete, SoundCategory.BLOCKS, this.getSoundVolume(), 0.5f, false);
    }
    
    @SideOnly(Side.CLIENT)
    public void updateWeatherEffects() {
        if (this.effects == null || this.effects.size() < 8 || this.sound == null) {
            this.startWeatherEffect();
            return;
        }
        final double riseEnd = 20.0;
        final double expandStart = 60.0;
        final double expandEnd = 100.0;
        final double ascendStart = 140.0;
        final double ascendStop = 200.0;
        final double ascendHeight = 500.0;
        double height = Math.min(riseEnd, this.timer) / riseEnd * 3.0;
        final double expansion = (this.timer > expandStart) ? ((Math.min(expandEnd, this.timer) - expandStart) / (expandEnd - expandStart)) : 0.0;
        double secondaryExpand = 0.0;
        double ascPos = 0.0;
        if (this.timer > ascendStart) {
            ascPos = (this.timer - ascendStart) / (ascendStop - ascendStart);
            height += ascPos * (ascendHeight * ascPos);
            secondaryExpand = ascPos * ascPos * 100.0;
        }
        final Vec3D effectFocus = Vec3D.getCenter(this.field_174879_c).add(0.0, height, 0.0);
        if (this.timer == riseEnd) {
            this.field_145850_b.func_184134_a(effectFocus.x, effectFocus.y, effectFocus.z, DESoundHandler.fusionComplete, SoundCategory.BLOCKS, 1.0f, 1.0f, false);
        }
        else if (this.timer == ascendStart) {
            this.field_145850_b.func_184134_a(effectFocus.x, effectFocus.y, effectFocus.z, DESoundHandler.fusionComplete, SoundCategory.BLOCKS, 1.0f, 2.0f, false);
            for (int i = 0; i < 100; ++i) {
                try {
                    final EffectTrackerCelestialManipulator.SubParticle particle = new EffectTrackerCelestialManipulator.SubParticle(this.field_145850_b, this.effects.get(this.field_145850_b.field_73012_v.nextInt(this.effects.size())).pos);
                    particle.setScale(2.0f);
                    BCEffectHandler.spawnFXDirect(DEParticles.DE_SHEET, (BCParticle)particle, 128.0, true);
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
        }
        this.sound.updateSound(effectFocus.copy().add(0.0, -(height * 0.8), 0.0), (float)expansion, (float)expansion + 0.5f);
        for (final EffectTrackerCelestialManipulator effect : this.effects) {
            effect.onUpdate();
        }
        final double rotation = this.timer * (expansion * 0.05);
        for (final EffectTrackerCelestialManipulator effect2 : this.effects) {
            effect2.effectFocus = effectFocus;
            effect2.scale = (float)expansion * (1.0f + (float)(ascPos * 5.0));
            final double indexPos = this.effects.indexOf(effect2) / (double)this.effects.size();
            double offset = indexPos * 6.283185307179586;
            double offsetX = Math.sin(rotation + offset) * expansion * (3.0 + secondaryExpand);
            double offsetZ = Math.cos(rotation + offset) * expansion * (3.0 + secondaryExpand);
            effect2.pos = effectFocus.copy().add(offsetX, 0.0, offsetZ);
            offset = (indexPos + 1.0 / this.effects.size()) * 6.283185307179586;
            offsetX = Math.sin(rotation + offset) * expansion * (3.0 + secondaryExpand);
            offsetZ = Math.cos(rotation + offset) * expansion * (3.0 + secondaryExpand);
            effect2.linkPos = effectFocus.copy().add(offsetX, 0.0, offsetZ);
        }
        if (this.timer >= 220) {
            this.field_145850_b.func_184134_a(effectFocus.x, effectFocus.y, effectFocus.z, DESoundHandler.boom, SoundCategory.BLOCKS, DEConfig.disableLoudCelestialManipulator ? 1.0f : 100.0f, 1.0f, false);
            this.timer = 0;
            this.weatherToggleRunning.value = false;
            this.effects.clear();
            this.sound.kill();
            this.sound = null;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void startSunEffect() {
        this.timeWarpRunning.value = true;
        this.timeWarpStopping.value = false;
        this.timer = 0;
        this.effects = new LinkedList<EffectTrackerCelestialManipulator>();
        for (int i = 0; i < 12; ++i) {
            this.effects.add(new EffectTrackerCelestialManipulator(this.field_145850_b, Vec3D.getCenter(this.field_174879_c).add(0.0, 1.5, 0.0), Vec3D.getCenter(this.field_174879_c).add(0.0, 1.5, 0.0)));
        }
        this.effects.get(0).red = 1.0f;
        this.effects.get(0).green = 0.821f;
        this.effects.get(0).blue = 0.174f;
        this.effects.get(0).renderBolts = false;
        this.effects.get(1).red = 1.0f;
        this.effects.get(1).green = 1.0f;
        this.effects.get(1).blue = 1.0f;
        this.effects.get(1).renderBolts = false;
        (this.sound = new CelestialModifierSound(DESoundHandler.sunDialEffect)).updateSound(Vec3D.getCenter(this.field_174879_c), this.getSoundVolume(), 0.5f);
        FMLClientHandler.instance().getClient().func_147118_V().func_147682_a((ISound)this.sound);
    }
    
    @SideOnly(Side.CLIENT)
    public void stopSunEffect() {
    }
    
    @SideOnly(Side.CLIENT)
    public void updateSunEffect() {
        if (this.effects == null || this.effects.size() < 2 || this.sound == null) {
            this.startSunEffect();
        }
        final double depProg = Math.min(this.timer / 100.0f, 1.0);
        final Vec3D focus = Vec3D.getCenter(this.field_174879_c).add(0.0, 5.5 * depProg, 0.0);
        this.sound.updateSound(focus, (float)depProg, 0.5f + (float)depProg);
        if (this.timer % 4 == 0) {
            for (int i = 0; i < ((this.timer % 20 <= 10) ? 10 : 2); ++i) {
                BCEffectHandler.spawnFXDirect(DEParticles.DE_SHEET, (BCParticle)new EffectTrackerCelestialManipulator.SubParticle2(this.field_145850_b, focus, this.effects.get(i % 2)), 128.0, true);
            }
        }
        double rotation = this.field_145850_b.func_72820_D() % 24000L / 24000.0;
        for (int j = 0; j < 2; ++j) {
            final EffectTrackerCelestialManipulator effect = this.effects.get(j);
            effect.scale = (float)depProg;
            effect.onUpdate();
            final double offset = rotation * 6.283185307179586;
            final double offsetX = Math.cos(offset) * 2.5 * depProg;
            final double offsetY = Math.sin(offset) * 2.5 * depProg;
            effect.pos = focus.copy().add(offsetX, offsetY, 0.0);
            rotation += 0.5;
            effect.effectFocus = focus;
        }
        rotation = this.timer / 50.0;
        final double inc = 1.0 / (this.effects.size() - 2);
        for (int k = 2; k < this.effects.size(); ++k) {
            final EffectTrackerCelestialManipulator effect = this.effects.get(k);
            final double offset = rotation * 6.283185307179586;
            final double x = Math.cos(offset) * 1.0 * depProg;
            final double z = Math.sin(offset) * 1.0 * depProg;
            effect.scale = (float)depProg;
            effect.onUpdate();
            effect.pos = focus.copy().add(x, ((k % 2 == 0) ? x : (-x)) * 0.8, z);
            if (k % 2 == 0) {
                effect.red = 0.9f;
                effect.green = 0.5f;
                effect.blue = 0.1f;
            }
            else {
                effect.red = 0.3f;
                effect.green = 0.2f;
                effect.blue = 1.0f;
            }
            effect.effectFocus = focus;
            effect.renderBolts = false;
            rotation += inc;
        }
    }
    
    @SideOnly(Side.CLIENT)
    private void standbyParticleEffect() {
        final EffectTrackerCelestialManipulator.SubParticle particle = new EffectTrackerCelestialManipulator.SubParticle(this.field_145850_b, Vec3D.getCenter(this.field_174879_c));
        particle.setScale(0.2f);
        BCEffectHandler.spawnFXDirect(DEParticles.DE_SHEET, (BCParticle)particle);
        if (this.effects != null) {
            this.effects = null;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void renderEffects(final float partialTicks) {
        if (this.effects != null) {
            if (this.weatherToggleRunning.value) {
                ResourceHelperDE.bindTexture("textures/blocks/fusion_crafting/fusion_particle.png");
            }
            else {
                ResourceHelperDE.bindTexture("textures/particle/celestial_manipulator.png");
            }
            final Tessellator tessellator = Tessellator.func_178181_a();
            GlStateManager.func_179147_l();
            GlStateManager.func_179140_f();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179092_a(516, 0.0f);
            for (final EffectTrackerCelestialManipulator effect : this.effects) {
                effect.renderEffect(tessellator, partialTicks);
            }
            GlStateManager.func_179084_k();
            GlStateManager.func_179145_e();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179092_a(516, 0.1f);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return TileCelestialManipulator.INFINITE_EXTENT_AABB;
    }
    
    public void onNeighborChange(final BlockPos blockChanged) {
        if (this.field_145850_b.func_175640_z(this.field_174879_c)) {
            if (!this.redstoneSignal.value) {
                this.redstoneSignal.value = true;
                this.handleInteract(this.ACTIONS[this.rsMode.value], null);
            }
        }
        else if (this.redstoneSignal.value) {
            this.redstoneSignal.value = false;
            if (this.timeWarpRunning.value && this.rsMode.value == 9) {
                this.stopTimeWarp();
            }
        }
    }
    
    private float getSoundVolume() {
        return DEConfig.disableLoudCelestialManipulator ? 1.0f : 10.0f;
    }
}
