// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import net.minecraft.util.EntityDamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;

public class DamageHelper
{
    public static final DamageSourcePyrotheum PYROTHEUM;
    public static final DamageSourceCryotheum CRYOTHEUM;
    public static final DamageSourcePetrotheum PETROTHEUM;
    public static final DamageSourceMana MANA;
    public static final DamageSourceFlux FLUX;
    
    private DamageHelper() {
    }
    
    public static DamageSource causeEntityPyrotheumDamage(final String type, final Entity entity) {
        return (DamageSource)new EntityDamageSourcePyrotheum(type, entity);
    }
    
    public static DamageSource causePlayerPyrotheumDamage(final EntityPlayer entityPlayer) {
        return (DamageSource)new EntityDamageSourcePyrotheum("player", (Entity)entityPlayer);
    }
    
    public static DamageSource causeEntityFluxDamage(final String type, final Entity entity) {
        return (DamageSource)new EntityDamageSourceFlux(type, entity);
    }
    
    public static DamageSource causePlayerFluxDamage(final EntityPlayer entityPlayer) {
        return (DamageSource)new EntityDamageSourceFlux("player", (Entity)entityPlayer);
    }
    
    static {
        PYROTHEUM = new DamageSourcePyrotheum();
        CRYOTHEUM = new DamageSourceCryotheum();
        PETROTHEUM = new DamageSourcePetrotheum();
        MANA = new DamageSourceMana();
        FLUX = new DamageSourceFlux();
    }
    
    public static class DamageSourcePyrotheum extends DamageSource
    {
        protected DamageSourcePyrotheum() {
            super("pyrotheum");
            this.func_76348_h();
            this.func_76361_j();
        }
    }
    
    public static class DamageSourceCryotheum extends DamageSource
    {
        protected DamageSourceCryotheum() {
            super("cryotheum");
            this.func_76348_h();
        }
    }
    
    public static class DamageSourcePetrotheum extends DamageSource
    {
        protected DamageSourcePetrotheum() {
            super("petrotheum");
            this.func_76348_h();
        }
    }
    
    public static class DamageSourceMana extends DamageSource
    {
        protected DamageSourceMana() {
            super("mana");
            this.func_76348_h();
            this.func_82726_p();
        }
    }
    
    public static class DamageSourceFlux extends DamageSource
    {
        protected DamageSourceFlux() {
            super("flux");
            this.func_76348_h();
        }
    }
    
    public static class EntityDamageSourcePyrotheum extends EntityDamageSource
    {
        public EntityDamageSourcePyrotheum(final String type, final Entity entity) {
            super(type, entity);
            this.func_76348_h();
            this.func_76361_j();
        }
    }
    
    public static class EntityDamageSourceFlux extends EntityDamageSource
    {
        public EntityDamageSourceFlux(final String type, final Entity entity) {
            super(type, entity);
            this.func_76348_h();
        }
    }
}
