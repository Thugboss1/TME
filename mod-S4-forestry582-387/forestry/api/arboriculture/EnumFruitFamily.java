// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraft.util.text.translation.I18n;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IFruitFamily;

public enum EnumFruitFamily implements IFruitFamily
{
    PRUNES("prunes", "Prunus domestica"), 
    POMES("pomes", "Pomum"), 
    JUNGLE("jungle", "Tropicus"), 
    NUX("nuts", "Nux"), 
    NONE("none", "None");
    
    private final String uid;
    private final String scientific;
    
    private EnumFruitFamily(final String uid, final String scientific) {
        this.uid = uid;
        this.scientific = scientific;
        AlleleManager.alleleRegistry.registerFruitFamily(this);
    }
    
    @Override
    public String getUID() {
        return "forestry." + this.uid;
    }
    
    @Override
    public String getScientific() {
        return this.scientific;
    }
    
    @Override
    public String getName() {
        return I18n.func_74838_a("for.family." + this.uid);
    }
    
    @Override
    public String getDescription() {
        return I18n.func_74838_a("for.family." + this.uid + ".description");
    }
}
