// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.util;

import net.minecraft.util.text.TextComponentString;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;

public class DamageSourceBleeding extends DamageSource
{
    public static final DamageSourceBleeding INSTANCE;
    
    public DamageSourceBleeding() {
        super("bleeding");
        this.func_76348_h();
        this.func_151518_m();
    }
    
    public ITextComponent func_151519_b(final EntityLivingBase livingBase) {
        return (ITextComponent)new TextComponentString(TextHelper.localizeEffect("chat.bloodarsenal.damage_source_bleeding", new Object[] { livingBase.func_70005_c_() }));
    }
    
    static {
        INSTANCE = new DamageSourceBleeding();
    }
}
