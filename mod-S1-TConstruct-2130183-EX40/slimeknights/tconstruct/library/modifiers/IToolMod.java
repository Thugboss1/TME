// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.modifiers;

import net.minecraft.enchantment.Enchantment;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;

public interface IToolMod
{
    @Nonnull
    String getIdentifier();
    
    String getLocalizedName();
    
    String getLocalizedDesc();
    
    List<String> getExtraInfo(final ItemStack p0, final NBTTagCompound p1);
    
    boolean isHidden();
    
    boolean canApplyTogether(final IToolMod p0);
    
    boolean canApplyTogether(final Enchantment p0);
}
