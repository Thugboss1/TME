// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.crafttweaker.materials;

import slimeknights.tconstruct.library.materials.Material;

public class ConArmMatDefinition implements IConArmMatDefinition
{
    private final Material material;
    
    public ConArmMatDefinition(final Material material) {
        this.material = material;
    }
    
    @Override
    public IConArmMaterial asMaterial() {
        return new ConArmMaterial(this.material);
    }
    
    @Override
    public String getName() {
        return this.material.getLocalizedName();
    }
    
    @Override
    public String getDisplayName() {
        return this.material.getLocalizedName();
    }
}
