// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.entity;

import net.minecraft.util.DamageSource;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IEntityLivingData;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.util.math.AxisAlignedBB;
import thaumcraft.common.entities.EntityFluxRift;
import thaumcraft.common.config.ModConfig;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityItem;

public class EntityItemBlockRiftJar extends EntityItem
{
    protected boolean ignoreDamage;
    
    public EntityItemBlockRiftJar(final World world) {
        super(world);
    }
    
    public EntityItemBlockRiftJar(final World world, final double x, final double y, final double z) {
        super(world, x, y, z);
    }
    
    public EntityItemBlockRiftJar(final World world, final double x, final double y, final double z, final ItemStack stack) {
        super(world, x, y, z, stack);
    }
    
    protected void breakAndDoBadThings(final int size, final int seed) {
        if (!ModConfig.CONFIG_MISC.wussMode) {
            final List<EntityFluxRift> rifts = this.field_70170_p.func_72872_a((Class)EntityFluxRift.class, new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70165_t, this.field_70163_u, this.field_70161_v).func_186662_g(32.0));
            if (!rifts.isEmpty()) {
                for (final EntityFluxRift rift : rifts) {
                    AuraHelper.polluteAura(this.field_70170_p, rift.func_180425_c(), (float)Math.sqrt(rift.getRiftSize()), true);
                    rift.func_70106_y();
                }
                final EntityPrimalWisp wisp = new EntityPrimalWisp(this.field_70170_p);
                wisp.func_70080_a(this.field_70165_t + 0.5, this.field_70163_u + 0.5, this.field_70161_v + 0.5, (float)(this.field_70170_p.field_73012_v.nextInt(360) - 180), 0.0f);
                wisp.field_70759_as = wisp.field_70177_z;
                wisp.field_70761_aq = wisp.field_70177_z;
                wisp.func_180482_a(this.field_70170_p.func_175649_E(wisp.func_180425_c()), null);
                if (this.field_70170_p.func_72838_d((Entity)wisp)) {
                    wisp.func_184185_a(SoundEvents.field_187561_bM, 0.75f, 1.0f);
                    wisp.func_184185_a(SoundEvents.field_187539_bB, 1.0f, 0.75f);
                    TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.EXPLOSION, new double[] { wisp.field_70165_t, wisp.field_70163_u, wisp.field_70161_v }), (Entity)wisp);
                }
            }
            else {
                final EntityFluxRift rift2 = new EntityFluxRift(this.field_70170_p);
                rift2.func_70080_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70177_z, this.field_70125_A);
                rift2.setRiftSeed(seed);
                rift2.setRiftSize(size);
                rift2.setRiftStability(-50.0f);
                if (this.field_70170_p.func_72838_d((Entity)rift2)) {
                    AuraHelper.polluteAura(this.field_70170_p, rift2.func_180425_c(), (float)Math.sqrt(size), true);
                    rift2.func_184185_a(SoundEvents.field_187561_bM, 0.75f, 1.0f);
                    rift2.func_184185_a(SoundEvents.field_187539_bB, 1.0f, 0.75f);
                    TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.EXPLOSION, new double[] { rift2.field_70165_t, rift2.field_70163_u, rift2.field_70161_v }), (Entity)rift2);
                }
            }
        }
        else {
            this.func_184185_a(SoundEvents.field_187561_bM, 0.75f, 1.0f);
            this.func_184185_a(SoundEvents.field_187539_bB, 1.0f, 0.75f);
            TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.EXPLOSION, new double[] { this.field_70165_t, this.field_70163_u, this.field_70161_v }), (Entity)this);
        }
    }
    
    public boolean func_70097_a(final DamageSource source, final float amount) {
        super.func_70097_a(source, amount);
        if (this.field_70128_L && !this.ignoreDamage) {
            final ItemStack stack = this.func_92059_d();
            final int size = stack.func_77978_p().func_74762_e("size");
            if (stack.func_77942_o() && stack.func_77978_p().func_150297_b("seed", 3) && size > 0) {
                this.ignoreDamage = true;
                this.breakAndDoBadThings(size, stack.func_77978_p().func_74762_e("seed"));
            }
        }
        return false;
    }
    
    protected void func_70076_C() {
        final ItemStack stack = this.func_92059_d();
        final int size = stack.func_77978_p().func_74762_e("size");
        if (!ModConfig.CONFIG_MISC.wussMode && stack.func_77942_o() && stack.func_77978_p().func_150297_b("seed", 3) && size > 0) {
            AuraHelper.polluteAura(this.field_70170_p, this.func_180425_c(), (float)size, true);
        }
        super.func_70076_C();
    }
    
    public void func_70106_y() {
        if (!this.field_70128_L) {
            final StackTraceElement[] trace = new Throwable().getStackTrace();
            if (trace.length >= 2 && trace[1].getClassName().equals("thaumcraft.common.entities.EntityFluxRift")) {
                final ItemStack stack = this.func_92059_d();
                if (stack.func_77942_o() && stack.func_77978_p().func_150297_b("seed", 3) && stack.func_77978_p().func_74762_e("size") > 0) {
                    for (final EntityFluxRift rift : this.field_70170_p.func_72872_a((Class)EntityFluxRift.class, this.func_174813_aQ().func_186662_g(1.0))) {
                        rift.func_70106_y();
                    }
                    this.ignoreDamage = true;
                    this.field_70170_p.func_72876_a((Entity)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, 3.0f, false);
                    final EntityPrimalWisp wisp = new EntityPrimalWisp(this.field_70170_p);
                    wisp.func_70080_a(this.field_70165_t, this.field_70163_u + this.field_70131_O / 2.0f, this.field_70161_v, (float)(this.field_70170_p.field_73012_v.nextInt(360) - 180), 0.0f);
                    wisp.field_70759_as = wisp.field_70177_z;
                    wisp.field_70761_aq = wisp.field_70177_z;
                    wisp.func_180482_a(this.field_70170_p.func_175649_E(this.func_180425_c()), null);
                    this.field_70170_p.func_72838_d((Entity)wisp);
                }
            }
        }
        super.func_70106_y();
    }
}
