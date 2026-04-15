// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.modifiers;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.mantle.util.RecipeMatch;
import java.util.Optional;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public interface IModifier extends IToolMod
{
    Optional<RecipeMatch.Match> matches(final NonNullList<ItemStack> p0);
    
    boolean canApply(final ItemStack p0, final ItemStack p1) throws TinkerGuiException;
    
    void apply(final ItemStack p0);
    
    void apply(final NBTTagCompound p0);
    
    void updateNBT(final NBTTagCompound p0);
    
    void applyEffect(final NBTTagCompound p0, final NBTTagCompound p1);
    
    String getTooltip(final NBTTagCompound p0, final boolean p1);
    
    @SideOnly(Side.CLIENT)
    boolean hasTexturePerMaterial();
    
    boolean equalModifier(final NBTTagCompound p0, final NBTTagCompound p1);
    
    default boolean hasItemsToApplyWith() {
        return true;
    }
}
