// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.types;

import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import java.util.Locale;
import WayofTime.bloodmagic.item.types.ISubItem;

public enum EnumDiamondTypes implements ISubItem
{
    NORMAL, 
    INERT, 
    INFUSED, 
    BOUND;
    
    @Nonnull
    public String getInternalName() {
        return this.name().toLowerCase(Locale.ROOT);
    }
    
    @Nonnull
    public ItemStack getStack() {
        return this.getStack(1);
    }
    
    @Nonnull
    public ItemStack getStack(final int count) {
        return new ItemStack(RegistrarBloodArsenalItems.BLOOD_DIAMOND, count, this.ordinal());
    }
}
