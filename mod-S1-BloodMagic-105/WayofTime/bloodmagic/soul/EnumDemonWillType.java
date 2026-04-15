// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.soul;

import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import java.util.Locale;
import WayofTime.bloodmagic.item.types.ISubItem;
import net.minecraft.util.IStringSerializable;

public enum EnumDemonWillType implements IStringSerializable, ISubItem
{
    DEFAULT("default"), 
    CORROSIVE("corrosive"), 
    DESTRUCTIVE("destructive"), 
    VENGEFUL("vengeful"), 
    STEADFAST("steadfast");
    
    public final String name;
    
    private EnumDemonWillType(final String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public String func_176610_l() {
        return this.toString();
    }
    
    @Nonnull
    public String getInternalName() {
        return this.func_176610_l();
    }
    
    @Nonnull
    public ItemStack getStack(final int count) {
        return new ItemStack(RegistrarBloodMagicItems.ITEM_DEMON_CRYSTAL, count, this.ordinal());
    }
}
