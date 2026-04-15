// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.api;

import java.util.Set;
import forestry.api.genetics.IAlleleSpecies;
import java.util.Collection;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import binnie.core.api.genetics.IBreedingSystem;

public interface ITreeBreedingSystem extends IBreedingSystem
{
    Collection<IAlleleSpecies> getTreesThatBearFruit(final ItemStack p0, final boolean p1, final World p2, final GameProfile p3);
    
    Collection<IAlleleSpecies> getTreesThatCanBearFruit(final ItemStack p0, final boolean p1, final World p2, final GameProfile p3);
    
    Collection<IAlleleSpecies> getTreesThatHaveWood(final ItemStack p0, final boolean p1, final World p2, final GameProfile p3);
    
    Set<ItemStack> getAllFruits();
    
    Set<ItemStack> getAllWoods();
}
