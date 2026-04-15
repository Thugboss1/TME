// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import javax.annotation.Nullable;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.DefaultBeeModifier;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IBeeHousing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.apiculture.IBee;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import forestry.api.apiculture.IBeeModifier;
import java.util.Random;
import forestry.api.apiculture.IBeekeepingMode;

public class BeekeepingMode implements IBeekeepingMode
{
    public static final IBeekeepingMode easy;
    public static final IBeekeepingMode normal;
    public static final IBeekeepingMode hard;
    public static final IBeekeepingMode hardcore;
    public static final IBeekeepingMode insane;
    private final Random rand;
    private final String name;
    private final boolean reducesFertility;
    private final boolean canFatigue;
    private final IBeeModifier beeModifier;
    
    public BeekeepingMode(final String name, final float mutationModifier, final float lifespanModifier, final float speedModifier, final boolean reducesFertility, final boolean canFatigue) {
        this.rand = new Random();
        this.name = name;
        this.reducesFertility = reducesFertility;
        this.canFatigue = canFatigue;
        this.beeModifier = new BeekeepingModeBeeModifier(mutationModifier, lifespanModifier, speedModifier);
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public List<String> getDescription() {
        final List<String> ret = new ArrayList<String>();
        ret.add("beemode." + this.name.toLowerCase(Locale.ENGLISH) + ".desc");
        return ret;
    }
    
    @Override
    public float getWearModifier() {
        return 1.0f;
    }
    
    @Override
    public int getFinalFertility(final IBee queen, final World world, final BlockPos pos) {
        int toCreate = queen.getGenome().getFertility();
        if (this.reducesFertility) {
            toCreate = new Random().nextInt(toCreate);
        }
        return toCreate;
    }
    
    @Override
    public boolean isFatigued(final IBee queen, final IBeeHousing housing) {
        if (!this.canFatigue) {
            return false;
        }
        if (queen.isNatural()) {
            return false;
        }
        final IBeeModifier beeModifier = BeeManager.beeRoot.createBeeHousingModifier(housing);
        return queen.getGeneration() > 96 + this.rand.nextInt(6) + this.rand.nextInt(6) && this.rand.nextFloat() < 0.02f * beeModifier.getGeneticDecay(queen.getGenome(), 1.0f);
    }
    
    @Override
    public boolean isDegenerating(final IBee queen, final IBee offspring, final IBeeHousing housing) {
        final IBeeModifier beeModifier = BeeManager.beeRoot.createBeeHousingModifier(housing);
        final float mutationModifier = beeModifier.getMutationModifier(queen.getGenome(), queen.getMate(), 1.0f);
        return mutationModifier > 10.0f && housing.getWorldObj().field_73012_v.nextFloat() * 100.0f < 0.4 * (mutationModifier * mutationModifier - 100.0f);
    }
    
    @Override
    public boolean isNaturalOffspring(final IBee queen) {
        return queen.isNatural();
    }
    
    @Override
    public boolean mayMultiplyPrincess(final IBee queen) {
        return true;
    }
    
    @Override
    public IBeeModifier getBeeModifier() {
        return this.beeModifier;
    }
    
    static {
        easy = new BeekeepingMode("EASY", 2.0f, 1.0f, 1.0f, false, false);
        normal = new BeekeepingMode("NORMAL", 1.0f, 1.0f, 1.0f, false, true);
        hard = new BeekeepingMode("HARD", 0.75f, 1.5f, 1.0f, false, true);
        hardcore = new BeekeepingMode("HARDCORE", 0.5f, 5.0f, 0.8f, true, true);
        insane = new BeekeepingMode("INSANE", 0.2f, 10.0f, 0.6f, true, true);
    }
    
    private static class BeekeepingModeBeeModifier extends DefaultBeeModifier
    {
        private final float mutationModifier;
        private final float lifespanModifier;
        private final float speedModifier;
        
        public BeekeepingModeBeeModifier(final float mutationModifier, final float lifespanModifier, final float speedModifier) {
            this.mutationModifier = mutationModifier;
            this.lifespanModifier = lifespanModifier;
            this.speedModifier = speedModifier;
        }
        
        @Override
        public float getMutationModifier(final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
            return this.mutationModifier;
        }
        
        @Override
        public float getLifespanModifier(final IBeeGenome genome, @Nullable final IBeeGenome mate, final float currentModifier) {
            return this.lifespanModifier;
        }
        
        @Override
        public float getProductionModifier(final IBeeGenome genome, final float currentModifier) {
            if (this.speedModifier > 16.0f) {
                return 16.0f;
            }
            return this.speedModifier;
        }
    }
}
