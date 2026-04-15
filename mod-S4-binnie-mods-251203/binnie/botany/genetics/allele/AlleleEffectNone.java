// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics.allele;

import net.minecraft.world.World;
import binnie.botany.api.genetics.IFlowerGenome;
import forestry.api.genetics.IEffectData;
import binnie.botany.api.genetics.IAlleleFlowerEffect;

public class AlleleEffectNone implements IAlleleFlowerEffect
{
    public boolean isCombinable() {
        return true;
    }
    
    public IEffectData validateStorage(final IEffectData storedData) {
        return storedData;
    }
    
    public String getUID() {
        return String.format("%s.flowers.effect.%s.name", "botany", this.getName().toLowerCase());
    }
    
    public boolean isDominant() {
        return false;
    }
    
    public String getName() {
        return "None";
    }
    
    @Override
    public IEffectData doEffect(final IFlowerGenome genome, final IEffectData effect, final World world, final int x, final int y, final int z) {
        return effect;
    }
    
    public String getUnlocalizedName() {
        return this.getUID();
    }
}
