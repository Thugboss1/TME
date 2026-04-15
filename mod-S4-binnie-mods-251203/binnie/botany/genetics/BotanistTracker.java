// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics;

import binnie.botany.api.BotanyAPI;
import forestry.api.genetics.IBreedingTracker;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.genetics.IIndividual;
import binnie.botany.api.genetics.IBotanistTracker;
import forestry.core.genetics.BreedingTracker;

public class BotanistTracker extends BreedingTracker implements IBotanistTracker
{
    public BotanistTracker(final String s) {
        super(s, "NORMAL");
    }
    
    public void registerPickup(final IIndividual individual) {
    }
    
    protected IBreedingTracker getBreedingTracker(final EntityPlayer player) {
        return (IBreedingTracker)BotanyAPI.flowerRoot.getBreedingTracker(player.field_70170_p, player.func_146103_bH());
    }
    
    protected String speciesRootUID() {
        return "rootFlowers";
    }
}
