// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.commands;

import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IBreedingTracker;
import java.util.Collection;

public interface IStatsSaveHelper
{
    String getUnlocalizedSaveStatsString();
    
    void addExtraInfo(final Collection<String> p0, final IBreedingTracker p1);
    
    Collection<IAlleleSpecies> getSpecies();
    
    String getFileSuffix();
    
    IBreedingTracker getBreedingTracker(final World p0, final GameProfile p1);
}
