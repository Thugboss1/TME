// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.genetics.IEffectData;
import forestry.api.genetics.IAlleleEffect;

public interface IAlleleBeeEffect extends IAlleleEffect
{
    IEffectData doEffect(final IBeeGenome p0, final IEffectData p1, final IBeeHousing p2);
    
    @SideOnly(Side.CLIENT)
    IEffectData doFX(final IBeeGenome p0, final IEffectData p1, final IBeeHousing p2);
}
