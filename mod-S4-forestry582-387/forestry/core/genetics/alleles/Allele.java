// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.alleles;

import forestry.core.utils.Translator;
import forestry.api.genetics.IAllele;

public abstract class Allele implements IAllele
{
    private final String modId;
    private final String uid;
    private final boolean isDominant;
    private final String unlocalizedName;
    
    protected Allele(final String modId, final String uid, final String unlocalizedName, final boolean isDominant) {
        this.modId = modId;
        this.uid = uid;
        this.isDominant = isDominant;
        this.unlocalizedName = unlocalizedName;
    }
    
    @Override
    public String getUID() {
        return this.uid;
    }
    
    @Override
    public String getModID() {
        return this.modId;
    }
    
    @Override
    public boolean isDominant() {
        return this.isDominant;
    }
    
    @Deprecated
    @Override
    public String getName() {
        return Translator.translateToLocal(this.getUnlocalizedName());
    }
    
    @Override
    public String getAlleleName() {
        return Translator.translateToLocal(this.getUnlocalizedName());
    }
    
    @Override
    public String getUnlocalizedName() {
        return this.unlocalizedName;
    }
    
    @Override
    public String toString() {
        return this.uid;
    }
}
