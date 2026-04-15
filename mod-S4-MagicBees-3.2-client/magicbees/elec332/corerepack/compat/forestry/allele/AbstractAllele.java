// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.elec332.corerepack.compat.forestry.allele;

import net.minecraft.util.text.translation.I18n;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IChromosomeType;
import net.minecraft.util.ResourceLocation;
import forestry.api.genetics.IAllele;

public abstract class AbstractAllele implements IAllele
{
    private final String uid;
    private final String unlocalizedName;
    private boolean dominant;
    
    public AbstractAllele(final ResourceLocation rl, final IChromosomeType... types) {
        this(rl.toString(), rl.toString().replace(":", ".allele."), types);
    }
    
    public AbstractAllele(final String s, final IChromosomeType... types) {
        this(s, s, types);
    }
    
    public AbstractAllele(final String uid, final String unlocalizedName, final IChromosomeType... types) {
        this.uid = uid;
        this.unlocalizedName = unlocalizedName;
        AlleleManager.alleleRegistry.registerAllele((IAllele)this, types);
    }
    
    public AbstractAllele setDominant() {
        this.dominant = true;
        return this;
    }
    
    public String getUID() {
        return this.uid;
    }
    
    public String getModID() {
        return "magicbees";
    }
    
    public boolean isDominant() {
        return false;
    }
    
    public String getName() {
        return I18n.func_74838_a(this.getUnlocalizedName());
    }
    
    public String getUnlocalizedName() {
        return this.unlocalizedName;
    }
}
