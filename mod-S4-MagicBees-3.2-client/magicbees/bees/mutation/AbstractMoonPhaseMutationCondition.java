// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.bees.mutation;

import javax.annotation.Nonnull;
import net.minecraft.util.text.translation.I18n;
import forestry.api.climate.IClimateProvider;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IAllele;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import magicbees.elec332.corerepack.util.MoonPhase;
import forestry.api.genetics.IMutationCondition;

public abstract class AbstractMoonPhaseMutationCondition implements IMutationCondition
{
    protected final MoonPhase moonPhaseStart;
    protected final MoonPhase moonPhaseEnd;
    private final boolean two;
    
    public AbstractMoonPhaseMutationCondition(final MoonPhase moonPhaseStart, final MoonPhase moonPhaseEnd) {
        this.moonPhaseStart = moonPhaseStart;
        this.moonPhaseEnd = moonPhaseEnd;
        this.two = (moonPhaseStart != moonPhaseEnd);
    }
    
    protected boolean isBetweenPhases(final World world) {
        return MoonPhase.getMoonPhase(world).isBetween(this.moonPhaseStart, this.moonPhaseEnd);
    }
    
    public abstract float getChance(final World p0, final BlockPos p1, final IAllele p2, final IAllele p3, final IGenome p4, final IGenome p5, final IClimateProvider p6);
    
    @Nonnull
    public String getDescription() {
        if (this.two) {
            return String.format(I18n.func_74838_a("research.bonusPhase"), this.moonPhaseStart.getLocalizedName(), this.moonPhaseEnd.getLocalizedName());
        }
        return String.format(I18n.func_74838_a("research.bonusPhaseSingle"), this.moonPhaseStart.getLocalizedName());
    }
}
