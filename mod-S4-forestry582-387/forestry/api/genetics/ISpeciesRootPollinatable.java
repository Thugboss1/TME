// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;

public interface ISpeciesRootPollinatable extends ISpeciesRoot
{
    ICheckPollinatable createPollinatable(final IIndividual p0);
    
    @Nullable
    IPollinatable tryConvertToPollinatable(@Nullable final GameProfile p0, final World p1, final BlockPos p2, final IIndividual p3);
}
