// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.imperfect;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import java.util.function.Predicate;

public abstract class ImperfectRitual
{
    private final String name;
    private final Predicate<IBlockState> blockRequirement;
    private final int activationCost;
    private final boolean lightShow;
    private final String unlocalizedName;
    
    public ImperfectRitual(final String name, final Predicate<IBlockState> blockRequirement, final int activationCost, final boolean lightShow, final String unlocalizedName) {
        this.name = name;
        this.blockRequirement = blockRequirement;
        this.activationCost = activationCost;
        this.lightShow = lightShow;
        this.unlocalizedName = unlocalizedName;
    }
    
    public ImperfectRitual(final String name, final Predicate<IBlockState> blockRequirement, final int activationCost, final String unlocalizedName) {
        this(name, blockRequirement, activationCost, false, unlocalizedName);
    }
    
    public abstract boolean onActivate(final IImperfectRitualStone p0, final EntityPlayer p1);
    
    public String getName() {
        return this.name;
    }
    
    public Predicate<IBlockState> getBlockRequirement() {
        return this.blockRequirement;
    }
    
    public int getActivationCost() {
        return this.activationCost;
    }
    
    public boolean isLightShow() {
        return this.lightShow;
    }
    
    public String getTranslationKey() {
        return this.unlocalizedName;
    }
    
    @Override
    public String toString() {
        return this.getName() + "@" + this.getActivationCost();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ImperfectRitual)) {
            return false;
        }
        final ImperfectRitual that = (ImperfectRitual)o;
        if (this.activationCost != that.activationCost) {
            return false;
        }
        if (this.name != null) {
            if (this.name.equals(that.name)) {
                return (this.unlocalizedName != null) ? this.unlocalizedName.equals(that.unlocalizedName) : (that.unlocalizedName == null);
            }
        }
        else if (that.name == null) {
            return (this.unlocalizedName != null) ? this.unlocalizedName.equals(that.unlocalizedName) : (that.unlocalizedName == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.name != null) ? this.name.hashCode() : 0;
        result = 31 * result + this.activationCost;
        result = 31 * result + ((this.unlocalizedName != null) ? this.unlocalizedName.hashCode() : 0);
        return result;
    }
}
