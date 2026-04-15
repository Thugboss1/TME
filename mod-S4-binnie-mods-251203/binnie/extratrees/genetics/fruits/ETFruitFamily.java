// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics.fruits;

import forestry.api.genetics.IFruitFamily;

public enum ETFruitFamily implements IFruitFamily
{
    BERRY("Berries", "berry", "berri"), 
    CITRUS("Citrus", "citrus", "citrus");
    
    private final String name;
    private final String uid;
    private final String scientific;
    
    private ETFruitFamily(final String name, final String uid, final String scientific) {
        this.name = name;
        this.uid = uid;
        this.scientific = scientific;
    }
    
    public String getUID() {
        return "binnie.family." + this.uid;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getScientific() {
        return this.scientific;
    }
    
    public String getDescription() {
        return this.name;
    }
}
