// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.capabilities;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import forestry.api.apiculture.IArmorApiarist;

public class ArmorApiarist implements IArmorApiarist
{
    public static final ArmorApiarist INSTANCE;
    
    protected ArmorApiarist() {
    }
    
    @Override
    public boolean protectEntity(final EntityLivingBase entity, final ItemStack armor, @Nullable final String cause, final boolean doProtect) {
        return true;
    }
    
    static {
        INSTANCE = new ArmorApiarist();
    }
}
