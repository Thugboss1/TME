// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.genetics;

import net.minecraft.tileentity.TileEntity;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.climate.IClimateProvider;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IAllele;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.genetics.IMutationCondition;

public class ConditionPerson implements IMutationCondition
{
    private final String name;
    
    public ConditionPerson(final String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return "Can only be bred by " + this.name;
    }
    
    public float getChance(final World world, final BlockPos pos, final IAllele allele0, final IAllele allele1, final IGenome genome0, final IGenome genome1, final IClimateProvider climate) {
        final TileEntity tileEnity = world.func_175625_s(pos);
        if (tileEnity instanceof IBeeHousing) {
            final IBeeHousing housing = (IBeeHousing)tileEnity;
            if (housing.getOwner() != null && housing.getOwner().getName() != null && housing.getOwner().getName().equals(this.name)) {
                return 1.0f;
            }
        }
        return 0.0f;
    }
}
