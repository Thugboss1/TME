// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import java.util.Locale;
import net.minecraft.util.text.TextFormatting;
import WayofTime.bloodmagic.item.types.ISubItem;
import net.minecraft.util.IStringSerializable;

public enum EnumRuneType implements IStringSerializable, ISubItem
{
    BLANK(TextFormatting.GRAY), 
    WATER(TextFormatting.AQUA), 
    FIRE(TextFormatting.RED), 
    EARTH(TextFormatting.GREEN), 
    AIR(TextFormatting.WHITE), 
    DUSK(TextFormatting.DARK_GRAY), 
    DAWN(TextFormatting.GOLD);
    
    public final TextFormatting colorCode;
    
    private EnumRuneType(final TextFormatting colorCode) {
        this.colorCode = colorCode;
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
        return this.name().toLowerCase(Locale.ROOT);
    }
    
    @Nonnull
    public ItemStack getStack(final int count) {
        final ItemStack ret = new ItemStack(RegistrarBloodMagicItems.INSCRIPTION_TOOL, count, this.ordinal());
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("uses", 10);
        ret.func_77982_d(tag);
        return ret;
    }
    
    public static EnumRuneType byMetadata(int meta) {
        if (meta < 0 || meta >= values().length) {
            meta = 0;
        }
        return values()[meta];
    }
}
