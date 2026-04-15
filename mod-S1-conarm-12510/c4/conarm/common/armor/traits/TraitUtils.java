// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;

public class TraitUtils
{
    public static final Predicate<Entity> IS_LIVING;
    
    static {
        IS_LIVING = (apply -> apply instanceof EntityLivingBase);
    }
}
