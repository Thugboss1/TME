// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.lib;

import net.minecraft.entity.Entity;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.DamageSource;

public class DEDamageSources
{
    public static final DamageSource CHAOS_ISLAND_IMPLOSION;
    
    static {
        CHAOS_ISLAND_IMPLOSION = new DamageSource("de.islandImplode").func_76348_h().func_151518_m();
    }
    
    public static class DamageSourceChaos extends EntityDamageSource
    {
        public DamageSourceChaos(final Entity entity) {
            super("chaos", entity);
            this.func_76348_h();
        }
        
        public boolean func_76363_c() {
            return true;
        }
    }
}
