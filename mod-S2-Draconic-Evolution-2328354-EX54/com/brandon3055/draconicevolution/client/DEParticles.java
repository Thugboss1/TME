// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client;

import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import com.brandon3055.draconicevolution.client.render.particle.ParticleCustom;
import com.brandon3055.draconicevolution.client.render.particle.ParticleArrowShockwave;
import com.brandon3055.draconicevolution.client.render.particle.ParticleSoulExtraction;
import com.brandon3055.draconicevolution.client.render.particle.ParticleAxeSelection;
import com.brandon3055.draconicevolution.client.render.particle.ParticleDragonHeart;
import com.brandon3055.draconicevolution.client.render.particle.ParticlePortal;
import com.brandon3055.draconicevolution.client.render.particle.ParticleChaosImplosion;
import com.brandon3055.draconicevolution.client.render.particle.ParticleGuardianProjectile;
import com.brandon3055.draconicevolution.client.render.particle.ParticleInfuser;
import com.brandon3055.draconicevolution.client.render.particle.ParticleLineIndicator;
import com.brandon3055.draconicevolution.client.render.particle.ParticleEnergyCoreFX;
import com.brandon3055.brandonscore.client.particle.IBCParticleFactory;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.render.particle.ParticleEnergy;
import net.minecraft.util.ResourceLocation;

public class DEParticles
{
    public static final ResourceLocation DE_SHEET;
    public static final ResourceLocation CUSTOM_SHEET;
    public static int ENERGY_PARTICLE;
    public static int ENERGY_CORE_FX;
    public static int LINE_INDICATOR;
    public static int INFUSER;
    public static int GUARDIAN_PROJECTILE;
    public static int CHAOS_IMPLOSION;
    public static int PORTAL;
    public static int DRAGON_HEART;
    public static int AXE_SELECTION;
    public static int SOUL_EXTRACTION;
    public static int ARROW_SHOCKWAVE;
    public static int CUSTOM;
    
    public static void registerClient() {
        DEParticles.ENERGY_PARTICLE = BCEffectHandler.registerFX(DEParticles.DE_SHEET, (IBCParticleFactory)new ParticleEnergy.Factory());
        DEParticles.ENERGY_CORE_FX = BCEffectHandler.registerFX(DEParticles.DE_SHEET, (IBCParticleFactory)new ParticleEnergyCoreFX.Factory());
        DEParticles.LINE_INDICATOR = BCEffectHandler.registerFX(DEParticles.DE_SHEET, (IBCParticleFactory)new ParticleLineIndicator.Factory());
        DEParticles.INFUSER = BCEffectHandler.registerFX(DEParticles.DE_SHEET, (IBCParticleFactory)new ParticleInfuser.Factory());
        DEParticles.GUARDIAN_PROJECTILE = BCEffectHandler.registerFX(DEParticles.DE_SHEET, (IBCParticleFactory)new ParticleGuardianProjectile.Factory());
        DEParticles.CHAOS_IMPLOSION = BCEffectHandler.registerFX(DEParticles.DE_SHEET, (IBCParticleFactory)new ParticleChaosImplosion.Factory());
        DEParticles.PORTAL = BCEffectHandler.registerFX(DEParticles.DE_SHEET, (IBCParticleFactory)new ParticlePortal.Factory());
        DEParticles.DRAGON_HEART = BCEffectHandler.registerFX(DEParticles.DE_SHEET, (IBCParticleFactory)new ParticleDragonHeart.Factory());
        DEParticles.AXE_SELECTION = BCEffectHandler.registerFX(new ResourceLocation("textures/items/diamond_axe.png"), (IBCParticleFactory)new ParticleAxeSelection.Factory());
        DEParticles.SOUL_EXTRACTION = BCEffectHandler.registerFX(DEParticles.DE_SHEET, (IBCParticleFactory)new ParticleSoulExtraction.Factory());
        DEParticles.ARROW_SHOCKWAVE = BCEffectHandler.registerFX(DEParticles.DE_SHEET, (IBCParticleFactory)new ParticleArrowShockwave.Factory());
        DEParticles.CUSTOM = BCEffectHandler.registerFX(DEParticles.CUSTOM_SHEET, (IBCParticleFactory)new ParticleCustom.Factory());
    }
    
    public static void registerServer() {
        DEParticles.ENERGY_PARTICLE = BCEffectHandler.registerFXServer();
        DEParticles.ENERGY_CORE_FX = BCEffectHandler.registerFXServer();
        DEParticles.LINE_INDICATOR = BCEffectHandler.registerFXServer();
        DEParticles.INFUSER = BCEffectHandler.registerFXServer();
        DEParticles.GUARDIAN_PROJECTILE = BCEffectHandler.registerFXServer();
        DEParticles.CHAOS_IMPLOSION = BCEffectHandler.registerFXServer();
        DEParticles.PORTAL = BCEffectHandler.registerFXServer();
        DEParticles.DRAGON_HEART = BCEffectHandler.registerFXServer();
        DEParticles.AXE_SELECTION = BCEffectHandler.registerFXServer();
        DEParticles.SOUL_EXTRACTION = BCEffectHandler.registerFXServer();
        DEParticles.ARROW_SHOCKWAVE = BCEffectHandler.registerFXServer();
        DEParticles.CUSTOM = BCEffectHandler.registerFXServer();
    }
    
    static {
        DE_SHEET = ResourceHelperDE.getResource("textures/particle/particles.png");
        CUSTOM_SHEET = ResourceHelperDE.getResource("textures/particle/particle_generator.png");
    }
}
