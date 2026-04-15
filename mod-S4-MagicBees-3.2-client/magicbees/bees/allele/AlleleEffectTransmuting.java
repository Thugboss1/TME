// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.bees.allele;

import magicbees.elec332.corerepack.compat.forestry.EffectData;
import javax.annotation.Nullable;
import forestry.api.apiculture.IBeeModifier;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeGenome;
import net.minecraft.util.ResourceLocation;
import magicbees.api.ITransmutationController;
import magicbees.elec332.corerepack.compat.forestry.allele.AlleleEffectThrottled;

public class AlleleEffectTransmuting extends AlleleEffectThrottled
{
    private final ITransmutationController transmutationController;
    
    public AlleleEffectTransmuting(final ResourceLocation rl, final ITransmutationController transmutationController) {
        super(rl);
        this.setDominant();
        this.setThrottle(200);
        this.transmutationController = transmutationController;
    }
    
    @Override
    public IEffectData doEffectThrottled(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final World world = housing.getWorldObj();
        final BlockPos coords = housing.getCoordinates();
        final IBeeModifier beeModifier = BeeManager.beeRoot.createBeeHousingModifier(housing);
        final int xRange = (int)(beeModifier.getTerritoryModifier(genome, 1.0f) * genome.getTerritory().func_177958_n());
        final int yRange = (int)(beeModifier.getTerritoryModifier(genome, 1.0f) * genome.getTerritory().func_177956_o());
        final int zRange = (int)(beeModifier.getTerritoryModifier(genome, 1.0f) * genome.getTerritory().func_177952_p());
        final int xCoord = coords.func_177958_n() + world.field_73012_v.nextInt(xRange) - xRange / 2;
        final int yCoord = coords.func_177956_o() + world.field_73012_v.nextInt(yRange) - yRange / 2;
        final int zCoord = coords.func_177952_p() + world.field_73012_v.nextInt(zRange) - zRange / 2;
        final BlockPos pos = new BlockPos(xCoord, yCoord, zCoord);
        this.transmutationController.transmute(world, pos);
        storedData.setInteger(0, 0);
        return storedData;
    }
    
    @Override
    public IEffectData validateStorage(@Nullable IEffectData storedData) {
        if (storedData == null || !(storedData instanceof EffectData)) {
            storedData = (IEffectData)new EffectData(1, 0, 0);
        }
        return storedData;
    }
}
