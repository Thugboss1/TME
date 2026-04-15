// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.types;

import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import java.util.Locale;
import WayofTime.bloodmagic.item.types.ISubItem;

public enum EnumGemTypes implements ISubItem
{
    SELF_SACRIFICE, 
    SACRIFICE, 
    TARTARIC;
    
    @Nonnull
    public String getInternalName() {
        return this.name().toLowerCase(Locale.ROOT);
    }
    
    @Nonnull
    public ItemStack getStack(final int count) {
        return new ItemStack(RegistrarBloodArsenalItems.GEM, count, this.ordinal());
    }
}
