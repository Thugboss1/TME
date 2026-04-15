// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.mutations;

import forestry.core.utils.Translator;
import java.util.Calendar;
import forestry.api.climate.IClimateProvider;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IAllele;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.core.utils.DayMonth;
import forestry.api.genetics.IMutationCondition;

public class MutationConditionTimeLimited implements IMutationCondition
{
    private final DayMonth start;
    private final DayMonth end;
    
    public MutationConditionTimeLimited(final int startMonth, final int startDay, final int endMonth, final int endDay) {
        this.start = new DayMonth(startDay, startMonth);
        this.end = new DayMonth(endDay, endMonth);
    }
    
    @Override
    public float getChance(final World world, final BlockPos pos, final IAllele allele0, final IAllele allele1, final IGenome genome0, final IGenome genome1, final IClimateProvider climate) {
        final DayMonth now = new DayMonth();
        if (Calendar.getInstance().get(5) == this.start.day && Calendar.getInstance().get(2) + 1 == this.start.month) {
            return 1.0f;
        }
        if (Calendar.getInstance().get(5) == this.end.day && Calendar.getInstance().get(2) + 1 == this.end.month) {
            return 1.0f;
        }
        if (now.between(this.start, this.end)) {
            return 1.0f;
        }
        return 0.0f;
    }
    
    @Override
    public String getDescription() {
        return Translator.translateToLocal("for.mutation.condition.date").replace("%START", this.start.toString()).replace("%END", this.end.toString());
    }
}
