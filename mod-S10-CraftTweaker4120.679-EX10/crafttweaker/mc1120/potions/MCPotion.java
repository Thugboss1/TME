// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.potions;

import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.mc1120.item.MCItemStack;
import crafttweaker.api.item.IItemStack;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import crafttweaker.api.potions.IPotionEffect;
import net.minecraft.potion.Potion;
import crafttweaker.api.potions.IPotion;

public class MCPotion implements IPotion
{
    private final Potion potion;
    
    public MCPotion(final Potion potion) {
        this.potion = potion;
    }
    
    @Override
    public String name() {
        return this.potion.func_76393_a();
    }
    
    @Override
    public boolean isBadEffect() {
        return this.potion.func_76398_f();
    }
    
    @Override
    public int getLiquidColor() {
        return this.potion.func_76401_j();
    }
    
    @Override
    public int getLiquidColour() {
        return this.potion.func_76401_j();
    }
    
    @Override
    public IPotionEffect makePotionEffect(final int duration, final int amplifier) {
        return new MCPotionEffect(new PotionEffect(this.potion, duration, amplifier));
    }
    
    @Override
    public IPotionEffect makePotionEffect(final int duration, final int amplifier, final boolean ambient, final boolean showParticles) {
        return new MCPotionEffect(new PotionEffect(this.potion, duration, amplifier, ambient, showParticles));
    }
    
    @Override
    public List<IItemStack> getCurativeItems() {
        return (List)this.potion.getCurativeItems().stream().map(MCItemStack::new).collect(Collectors.toList());
    }
    
    @Override
    public boolean hasStatusIcon() {
        return this.potion.func_76400_d();
    }
    
    @Override
    public boolean isBeneficial() {
        return this.potion.func_188408_i();
    }
    
    @Override
    public void setBeneficial() {
        this.potion.func_188413_j();
    }
    
    @Override
    public boolean isInstant() {
        return this.potion.func_76403_b();
    }
    
    @Override
    public Potion getInternal() {
        return this.potion;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCPotion mcPotion = (MCPotion)o;
        return Objects.equals(this.potion, mcPotion.potion);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.potion);
    }
}
