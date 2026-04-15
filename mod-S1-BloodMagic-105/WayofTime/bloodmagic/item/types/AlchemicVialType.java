// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.types;

import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import java.util.Locale;

public enum AlchemicVialType implements ISubItem
{
    BASE(3028479);
    
    final int potionColour;
    
    private AlchemicVialType(final int colour1) {
        this.potionColour = colour1;
    }
    
    @Nonnull
    @Override
    public String getInternalName() {
        return this.name().toLowerCase(Locale.ROOT);
    }
    
    @Nonnull
    @Override
    public ItemStack getStack(final int count) {
        return new ItemStack(RegistrarBloodMagicItems.ALCHEMIC_VIAL, count, this.ordinal());
    }
    
    public int getColourForLayer(final int layer) {
        if (layer == 0) {
            return this.potionColour;
        }
        return -1;
    }
    
    public static int getColourForLayer(final int variant, final int layer) {
        if (variant >= values().length) {
            return -1;
        }
        return values()[variant].getColourForLayer(layer);
    }
}
