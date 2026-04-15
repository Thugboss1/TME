// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;

public class DamageSourceForestry extends DamageSource
{
    public DamageSourceForestry(final String ident) {
        super(ident);
        this.func_76348_h();
    }
    
    public ITextComponent func_151519_b(final EntityLivingBase living) {
        final EntityLivingBase other = living.func_94060_bK();
        final String ssp = "death." + this.field_76373_n;
        final String smp = ssp + ".player";
        if (other != null) {
            return (ITextComponent)new TextComponentTranslation(smp, new Object[] { living.func_145748_c_(), other.func_145748_c_() });
        }
        return (ITextComponent)new TextComponentTranslation(ssp, new Object[] { living.func_145748_c_() });
    }
}
