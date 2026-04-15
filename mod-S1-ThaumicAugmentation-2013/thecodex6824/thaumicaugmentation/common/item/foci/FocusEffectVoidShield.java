// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item.foci;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import thaumcraft.client.fx.ParticleEngine;
import thaumcraft.client.fx.particles.FXGeneric;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusAPI;
import thecodex6824.thaumicaugmentation.common.entity.EntityFocusShield;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import thecodex6824.thaumicaugmentation.api.impetus.IImpetusStorage;
import net.minecraft.util.EnumHand;
import javax.annotation.Nullable;
import thaumcraft.api.casters.Trajectory;
import net.minecraft.util.math.RayTraceResult;
import thaumcraft.api.casters.NodeSetting;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.casters.FocusEffect;

public class FocusEffectVoidShield extends FocusEffect
{
    public Aspect getAspect() {
        return Aspect.MAGIC;
    }
    
    public int getComplexity() {
        return (int)(this.getSettingValue("health") / 1.5) - 2 + this.getSettingValue("reflect") * 15;
    }
    
    public NodeSetting[] createSettings() {
        return new NodeSetting[] { new NodeSetting("health", "focus.thaumicaugmentation.shield.health", (NodeSetting.INodeSettingType)new NodeSettingShieldHealth(), "FIRSTSTEPS"), new NodeSettingReflectProjectiles() };
    }
    
    public String getKey() {
        return "focus.thaumicaugmentation.shield";
    }
    
    public String getResearch() {
        return "FOCUS_SHIELD";
    }
    
    public boolean execute(final RayTraceResult result, @Nullable final Trajectory trajectory, final float finalPower, final int whatever) {
        final World world = this.getPackage().world;
        final EntityLivingBase caster = this.getPackage().getCaster();
        IImpetusStorage storage = null;
        for (final EnumHand hand : EnumHand.values()) {
            final ItemStack active = caster.func_184586_b(hand);
            IImpetusStorage temp = (IImpetusStorage)active.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
            if (temp == null) {
                final IAugmentableItem item = (IAugmentableItem)active.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                if (item != null) {
                    for (final ItemStack stack : item.getAllAugments()) {
                        final IImpetusStorage test = (IImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                        if (test != null && test.canExtract() && test.getEnergyStored() >= TAConfig.shieldFocusImpetusCost.getValue()) {
                            temp = test;
                            break;
                        }
                    }
                }
            }
            if (temp != null) {
                storage = temp;
                break;
            }
        }
        if (storage == null) {
            storage = (IImpetusStorage)caster.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
        }
        if (storage != null && !world.field_72995_K && result.field_72313_a == RayTraceResult.Type.ENTITY) {
            EntityFocusShield shield = null;
            if (result.field_72308_g instanceof EntityFocusShield) {
                shield = (EntityFocusShield)result.field_72308_g;
            }
            else {
                final List<EntityFocusShield> shields = world.func_175647_a((Class)EntityFocusShield.class, result.field_72308_g.func_174813_aQ().func_186662_g(1.5), e -> e != null && result.field_72308_g.equals((Object)e.func_70902_q()));
                if (!shields.isEmpty()) {
                    shield = shields.get(0);
                }
            }
            if (shield != null) {
                if (!caster.func_70093_af() && storage != null) {
                    final double prop = Math.max(shield.func_110143_aJ() / shield.func_110138_aP(), shield.getTimeAlive() / (double)shield.getTotalLifespan());
                    if (ImpetusAPI.tryExtractFully(storage, (long)(prop * TAConfig.shieldFocusImpetusCost.getValue()), (Entity)caster)) {
                        shield.func_70606_j(shield.func_110138_aP());
                        shield.resetTimeAlive();
                        caster.field_70170_p.func_184133_a((EntityPlayer)null, caster.func_180425_c().func_177984_a(), SoundEvents.field_191244_bn, SoundCategory.PLAYERS, 0.2f, 1.2f);
                        return true;
                    }
                    caster.field_70170_p.func_184133_a((EntityPlayer)null, caster.func_180425_c().func_177984_a(), SoundsTC.jacobs, SoundCategory.PLAYERS, 0.2f, 0.6f);
                    return false;
                }
                else if ((caster.func_70093_af() && caster.func_110124_au().equals(shield.getCasterID())) || caster.func_110124_au().equals(shield.func_184753_b())) {
                    shield.func_70106_y();
                    caster.field_70170_p.func_184133_a((EntityPlayer)null, caster.func_180425_c().func_177984_a(), SoundEvents.field_191244_bn, SoundCategory.PLAYERS, 0.2f, 0.75f);
                    return true;
                }
            }
            else if (storage != null && ImpetusAPI.tryExtractFully(storage, TAConfig.shieldFocusImpetusCost.getValue(), (Entity)caster)) {
                shield = new EntityFocusShield(world);
                shield.setOwner(result.field_72308_g);
                shield.setCasterID(caster.func_110124_au());
                shield.setMaxHealth((float)this.getSettingValue("health"));
                shield.func_70606_j(shield.func_110138_aP());
                shield.setReflect(this.getSettingValue("reflect") != 0);
                caster.field_70170_p.func_184133_a((EntityPlayer)null, caster.func_180425_c().func_177984_a(), SoundEvents.field_191244_bn, SoundCategory.PLAYERS, 0.2f, 1.2f);
                return world.func_72838_d((Entity)shield);
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void renderParticleFX(final World world, final double posX, final double posY, final double posZ, final double velX, final double velY, final double velZ) {
        final FXGeneric fb = new FXGeneric(world, posX, posY, posZ, velX, velY, velZ);
        fb.func_187114_a(40 + world.field_73012_v.nextInt(40));
        fb.setParticles(16, 1, 1);
        fb.setSlowDown(0.5);
        fb.setAlphaF(new float[] { 1.0f, 0.0f });
        fb.setScale(new float[] { (float)(0.699999988079071 + world.field_73012_v.nextGaussian() * 0.30000001192092896) });
        final int color = 5243080;
        fb.func_70538_b((color >> 16 & 0xFF) / 255.0f, (color >> 8 & 0xFF) / 255.0f, (color & 0xFF) / 255.0f);
        fb.setRotationSpeed(world.field_73012_v.nextFloat(), 0.0f);
        ParticleEngine.addEffectWithDelay(world, (Particle)fb, 0);
    }
    
    protected class NodeSettingShieldHealth extends NodeSetting.NodeSettingIntRange
    {
        public NodeSettingShieldHealth() {
            super(5, 75);
        }
        
        public int getDefault() {
            return 5;
        }
    }
    
    protected class NodeSettingReflectProjectiles extends NodeSetting
    {
        public NodeSettingReflectProjectiles() {
            super("reflect", "focus.thaumicaugmentation.shield.reflect", (NodeSetting.INodeSettingType)new NodeSetting.NodeSettingIntList(new int[] { 0, 1 }, new String[] { "focus.thaumicaugmentation.shield.reflect_no", "focus.thaumicaugmentation.shield.reflect_yes" }), "FIRSTSTEPS");
        }
    }
}
