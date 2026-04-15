// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.circuit;

import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import forestry.api.apiculture.IBeeGenome;
import binnie.extrabees.utils.EnumBeeBooleanModifier;
import binnie.core.util.I18N;
import binnie.core.ModId;
import binnie.extrabees.utils.EnumBeeModifier;
import forestry.api.circuits.ICircuitLayout;
import binnie.extrabees.utils.BeeModifierLogic;
import forestry.api.apiculture.IBeeModifier;

public enum AlvearySimulatorCircuitType implements IBeeModifier
{
    LOW_VOLTAGE(3, 10), 
    HIGH_VOLTAGE(5, 20), 
    PLANT(10, 10), 
    DEATH(6, 10), 
    LIFE(11, 10), 
    NETHER(7, 15), 
    MUTATION(4, 15), 
    INHIBITOR(1, 10), 
    TERRITORY(2, 10);
    
    private final int recipe;
    private final int power;
    private final BeeModifierLogic logic;
    private static final String CIRCUIT_TYPE_KEY = "alvearycircuittype";
    
    private AlvearySimulatorCircuitType(final int recipe, final int power) {
        this.logic = new BeeModifierLogic();
        this.recipe = recipe;
        this.power = power;
    }
    
    public void createCircuit(final ICircuitLayout layout) {
        final StimulatorCircuit circuit = new StimulatorCircuit(this, layout);
        for (final EnumBeeModifier modifier : EnumBeeModifier.values()) {
            final float mod = this.logic.getModifier(modifier, 1.0f);
            if (mod != 1.0f) {
                String localizedString;
                if (mod > 1.0f) {
                    final int value = (int)((mod - 1.0f) * 100.0f);
                    localizedString = I18N.localise(ModId.EXTRA_BEES, "alvearycircuittype.inc", modifier.getName(), value);
                }
                else {
                    final int value = (int)((1.0f - mod) * 100.0f);
                    localizedString = I18N.localise(ModId.EXTRA_BEES, "alvearycircuittype.dec", modifier.getName(), value);
                }
                circuit.addTooltip(localizedString);
            }
        }
        for (final EnumBeeBooleanModifier modifier2 : EnumBeeBooleanModifier.values()) {
            if (this.logic.getModifier(modifier2)) {
                circuit.addTooltip(modifier2.getName());
            }
        }
    }
    
    public float getTerritoryModifier(@Nonnull final IBeeGenome genome, final float currentModifier) {
        return this.logic.getModifier(EnumBeeModifier.TERRITORY, currentModifier);
    }
    
    public float getMutationModifier(@Nonnull final IBeeGenome genome, @Nonnull final IBeeGenome mate, final float currentModifier) {
        return this.logic.getModifier(EnumBeeModifier.MUTATION, currentModifier);
    }
    
    public float getLifespanModifier(@Nonnull final IBeeGenome genome, @Nullable final IBeeGenome mate, final float currentModifier) {
        return this.logic.getModifier(EnumBeeModifier.LIFESPAN, currentModifier);
    }
    
    public float getProductionModifier(@Nonnull final IBeeGenome genome, final float currentModifier) {
        return this.logic.getModifier(EnumBeeModifier.PRODUCTION, currentModifier);
    }
    
    public float getFloweringModifier(@Nonnull final IBeeGenome genome, final float currentModifier) {
        return this.logic.getModifier(EnumBeeModifier.FLOWERING, currentModifier);
    }
    
    public float getGeneticDecay(@Nonnull final IBeeGenome genome, final float currentModifier) {
        return this.logic.getModifier(EnumBeeModifier.GENETIC_DECAY, currentModifier);
    }
    
    public boolean isSealed() {
        return this.logic.getModifier(EnumBeeBooleanModifier.SEALED);
    }
    
    public boolean isSelfLighted() {
        return this.logic.getModifier(EnumBeeBooleanModifier.SELF_LIGHTED);
    }
    
    public boolean isSunlightSimulated() {
        return this.logic.getModifier(EnumBeeBooleanModifier.SUNLIGHT_STIMULATED);
    }
    
    public boolean isHellish() {
        return this.logic.getModifier(EnumBeeBooleanModifier.HELLISH);
    }
    
    public int getRecipe() {
        return this.recipe;
    }
    
    public int getPower() {
        return this.power;
    }
    
    static {
        AlvearySimulatorCircuitType.LOW_VOLTAGE.logic.setModifier(EnumBeeModifier.PRODUCTION, 1.5f, 5.0f);
        AlvearySimulatorCircuitType.HIGH_VOLTAGE.logic.setModifier(EnumBeeModifier.PRODUCTION, 2.5f, 10.0f);
        AlvearySimulatorCircuitType.PLANT.logic.setModifier(EnumBeeModifier.FLOWERING, 1.5f, 5.0f);
        AlvearySimulatorCircuitType.DEATH.logic.setModifier(EnumBeeModifier.LIFESPAN, 0.8f, 0.2f);
        AlvearySimulatorCircuitType.LIFE.logic.setModifier(EnumBeeModifier.LIFESPAN, 1.5f, 5.0f);
        AlvearySimulatorCircuitType.NETHER.logic.setModifier(EnumBeeBooleanModifier.HELLISH);
        AlvearySimulatorCircuitType.MUTATION.logic.setModifier(EnumBeeModifier.MUTATION, 1.5f, 5.0f);
        AlvearySimulatorCircuitType.INHIBITOR.logic.setModifier(EnumBeeModifier.TERRITORY, 0.4f, 0.1f);
        AlvearySimulatorCircuitType.INHIBITOR.logic.setModifier(EnumBeeModifier.PRODUCTION, 0.9f, 0.5f);
        AlvearySimulatorCircuitType.TERRITORY.logic.setModifier(EnumBeeModifier.TERRITORY, 1.5f, 5.0f);
        for (final AlvearySimulatorCircuitType type : values()) {
            type.logic.setModifier(EnumBeeModifier.GENETIC_DECAY, 1.5f, 10.0f);
        }
    }
}
