// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.capabilities;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.core.IArmorNaturalist;

public class ArmorNaturalist implements IArmorNaturalist
{
    public static final ArmorNaturalist INSTANCE;
    
    protected ArmorNaturalist() {
    }
    
    @Override
    public boolean canSeePollination(final EntityPlayer player, final ItemStack armor, final boolean doSee) {
        return true;
    }
    
    static {
        INSTANCE = new ArmorNaturalist();
    }
}
