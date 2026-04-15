// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item.foci;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import thaumcraft.client.fx.ParticleEngine;
import thaumcraft.client.fx.particles.FXGeneric;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import thaumcraft.api.casters.NodeSetting;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.ILightSourceBlock;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nullable;
import thaumcraft.api.casters.Trajectory;
import net.minecraft.util.math.RayTraceResult;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.casters.FocusEffect;

public class FocusEffectLight extends FocusEffect
{
    public Aspect getAspect() {
        return Aspect.LIGHT;
    }
    
    public int getComplexity() {
        return this.getSettingValue("intensity");
    }
    
    public String getKey() {
        return "focus.thaumicaugmentation.light";
    }
    
    public String getResearch() {
        return "FOCUS_LIGHT";
    }
    
    public boolean execute(final RayTraceResult result, @Nullable final Trajectory trajectory, final float finalPower, final int something) {
        if (result.field_72313_a == RayTraceResult.Type.BLOCK) {
            IBlockState state = this.getPackage().world.func_180495_p(result.func_178782_a());
            if (state.func_177230_c().isAir(state, (IBlockAccess)this.getPackage().world, result.func_178782_a()) || state.func_177230_c().func_176200_f((IBlockAccess)this.getPackage().world, result.func_178782_a())) {
                return this.placeLightSource(result.func_178782_a(), result.field_178784_b, this.getSettingValue("intensity"));
            }
            final BlockPos pos = result.func_178782_a().func_177972_a(result.field_178784_b);
            state = this.getPackage().world.func_180495_p(pos);
            if (state.func_177230_c().isAir(state, (IBlockAccess)this.getPackage().world, pos) || state.func_177230_c().func_176200_f((IBlockAccess)this.getPackage().world, pos)) {
                return this.placeLightSource(pos, result.field_178784_b, this.getSettingValue("intensity"));
            }
        }
        else {
            if (result.field_72313_a == RayTraceResult.Type.MISS) {
                return this.placeLightSource(result.func_178782_a(), result.field_178784_b, this.getSettingValue("intensity"));
            }
            if (result.field_72308_g instanceof EntityLivingBase) {
                ((EntityLivingBase)result.field_72308_g).func_70690_d(new PotionEffect(MobEffects.field_188423_x, this.getSettingValue("intensity") * 10, 0, true, false));
                return true;
            }
        }
        return false;
    }
    
    protected boolean placeLightSource(final BlockPos pos, final EnumFacing side, final int intensity) {
        final World world = this.getPackage().world;
        return world.func_175707_a(pos, pos) && world.func_180495_p(pos).func_177230_c() != TABlocks.TEMPORARY_LIGHT && world.func_190527_a(TABlocks.TEMPORARY_LIGHT, pos, true, side, (Entity)this.getPackage().getCaster()) && world.func_175656_a(pos, TABlocks.TEMPORARY_LIGHT.func_176223_P().func_177226_a((IProperty)ILightSourceBlock.LIGHT_LEVEL, (Comparable)intensity));
    }
    
    public NodeSetting[] createSettings() {
        return new NodeSetting[] { new NodeSetting("intensity", "focus.thaumicaugmentation.light.intensity", (NodeSetting.INodeSettingType)new NodeSettingLightIntensity()) };
    }
    
    public void onCast(final Entity caster) {
        caster.field_70170_p.func_184133_a((EntityPlayer)null, caster.func_180425_c().func_177984_a(), SoundEvents.field_190021_aL, SoundCategory.PLAYERS, 0.2f, 1.2f);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderParticleFX(final World world, final double posX, final double posY, final double posZ, final double velX, final double velY, final double velZ) {
        final FXGeneric fb = new FXGeneric(world, posX, posY, posZ, velX, velY, velZ);
        fb.func_187114_a(40 + world.field_73012_v.nextInt(40));
        fb.setParticles(16, 1, 1);
        fb.setSlowDown(0.5);
        fb.setAlphaF(new float[] { 1.0f, 0.0f });
        fb.setScale(new float[] { (float)(0.699999988079071 + world.field_73012_v.nextGaussian() * 0.30000001192092896) });
        final int color = this.getAspect().getColor();
        fb.func_70538_b((color >> 16 & 0xFF) / 255.0f, (color >> 8 & 0xFF) / 255.0f, (color & 0xFF) / 255.0f);
        fb.setRotationSpeed(world.field_73012_v.nextFloat(), 0.0f);
        ParticleEngine.addEffectWithDelay(world, (Particle)fb, 0);
    }
    
    protected class NodeSettingLightIntensity extends NodeSetting.NodeSettingIntRange
    {
        public NodeSettingLightIntensity() {
            super(1, 15);
        }
        
        public int getDefault() {
            return 8;
        }
    }
}
