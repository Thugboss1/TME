// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.entity;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;

public class DamageSourceImpetus extends DamageSource
{
    protected Entity source;
    protected Vec3d pos;
    
    public DamageSourceImpetus(@Nullable final Vec3d sourcePos) {
        super("impetus");
        this.pos = sourcePos;
    }
    
    public DamageSourceImpetus(final Entity damageSource, @Nullable final Vec3d sourcePos) {
        super("impetus");
        this.source = damageSource;
        this.pos = sourcePos;
    }
    
    @Nullable
    public Entity func_76346_g() {
        return this.source;
    }
    
    @Nullable
    public Vec3d func_188404_v() {
        return this.pos;
    }
    
    public ITextComponent func_151519_b(final EntityLivingBase entity) {
        if (this.source != null) {
            return (ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.damage.impetus_attack", new Object[] { (entity != null) ? entity.func_145748_c_() : "Something", this.source.func_145748_c_() });
        }
        return (ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.damage.impetus", new Object[] { (entity != null) ? entity.func_145748_c_() : "Something" });
    }
}
