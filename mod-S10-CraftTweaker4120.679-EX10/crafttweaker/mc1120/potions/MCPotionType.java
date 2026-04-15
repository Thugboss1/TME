// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.potions;

import java.util.Objects;
import net.minecraft.potion.PotionEffect;
import java.util.List;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.potions.IPotionEffect;
import net.minecraft.potion.PotionType;
import crafttweaker.api.potions.IPotionType;

public class MCPotionType implements IPotionType
{
    public final PotionType potionType;
    
    public MCPotionType(final PotionType potionType) {
        this.potionType = potionType;
    }
    
    @Override
    public PotionType getInternal() {
        return this.potionType;
    }
    
    @Override
    public IPotionEffect[] getPotionEffects() {
        return CraftTweakerMC.getIPotionEffects(this.potionType.func_185170_a());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCPotionType that = (MCPotionType)o;
        return Objects.equals(this.potionType, that.potionType);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.potionType);
    }
}
