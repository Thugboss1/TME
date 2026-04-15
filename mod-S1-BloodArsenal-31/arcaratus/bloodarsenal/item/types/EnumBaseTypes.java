// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.types;

import net.minecraft.item.Item;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import java.util.Locale;
import WayofTime.bloodmagic.item.types.ISubItem;

public enum EnumBaseTypes implements ISubItem
{
    GLASS_SHARD, 
    BLOOD_INFUSED_STICK, 
    BLOOD_INFUSED_GLOWSTONE_DUST, 
    INERT_BLOOD_INFUSED_IRON_INGOT, 
    BLOOD_INFUSED_IRON_INGOT, 
    STASIS_PLATE, 
    REAGENT_SWIMMING, 
    REAGENT_ENDER, 
    REAGENT_LIGHTNING, 
    REAGENT_DIVINITY;
    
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
        return new ItemStack(RegistrarBloodArsenalItems.BASE_ITEM, count, this.ordinal());
    }
    
    public Item getItem() {
        return this.getStack().func_77973_b();
    }
}
