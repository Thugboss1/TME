// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import javax.annotation.Nullable;
import forestry.api.genetics.IAlleleProperty;

public interface IAlleleFruit extends IAlleleProperty<IAlleleFruit>
{
    IFruitProvider getProvider();
    
    @Nullable
    String getModelName();
}
