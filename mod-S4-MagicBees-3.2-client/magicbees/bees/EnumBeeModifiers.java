// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.bees;

import javax.annotation.Nonnull;
import forestry.api.apiculture.IBeeGenome;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.IBeeModifier;

public enum EnumBeeModifiers implements IBeeModifier
{
    MAGIC("Magic", 240, 1.0f, 1.0f, 1.0f, 2.5f, 0.8f), 
    RESILIENT("Resilient", 800, 1.0f, 1.0f, 1.0f, 3.0f, 1.1f), 
    GENTLE("Gentle", 200, 1.0f, 0.7f, 1.5f, 1.4f, 0.01f), 
    METABOLIC("Metabolic", 80, 1.0f, 1.5f, 1.0f, 1.2f, 1.0f), 
    NECROTIC("Necrotic", 280, 1.0f, 1.0f, 0.5f, 0.75f, 1.2f), 
    TEMPORAL("Temporal", 300, 1.0f, 1.0f, 2.5f, 1.0f, 0.8f), 
    OBLIVION("Oblivion", 50, 1.0f, 1.0f, 1.0E-4f, 0.0f, 1.0f);
    
    private final String frameName;
    private final int maxDamage;
    private final float territoryMod;
    private final float mutationMod;
    private final float lifespanMod;
    private final float productionMod;
    private final float floweringMod;
    private final float geneticDecayMod;
    private final boolean isSealed;
    private final boolean isLit;
    private final boolean isSunlit;
    private final boolean isHellish;
    
    private EnumBeeModifiers(final String name, final int damage, final float territory, final float mutation, final float lifespan, final float production, final float geneticDecay) {
        this(name, damage, territory, mutation, lifespan, production, 1.0f, geneticDecay, false, false, false, false);
    }
    
    private EnumBeeModifiers(final String name, final int damage, final float territory, final float mutation, final float lifespan, final float production, final float flowering, final float geneticDecay, final boolean sealed, final boolean lit, final boolean sunlit, final boolean hellish) {
        this.frameName = name;
        this.maxDamage = damage;
        this.territoryMod = territory;
        this.mutationMod = mutation;
        this.lifespanMod = lifespan;
        this.productionMod = production;
        this.floweringMod = flowering;
        this.geneticDecayMod = geneticDecay;
        this.isSealed = sealed;
        this.isLit = lit;
        this.isSunlit = sunlit;
        this.isHellish = hellish;
    }
    
    public String getName() {
        return this.frameName;
    }
    
    public int getMaxDamage() {
        return this.maxDamage;
    }
    
    @SideOnly(Side.CLIENT)
    public void addInformation(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final boolean advanced) {
        this.getTooltip(tooltip, "territory", this.territoryMod, 1);
        this.getTooltip(tooltip, "mutation", this.mutationMod, 1);
        this.getTooltip(tooltip, "lifespan", this.lifespanMod, (this == EnumBeeModifiers.OBLIVION) ? 4 : 1);
        this.getTooltip(tooltip, "production", this.productionMod, 1);
        this.getTooltip(tooltip, "flowering", this.floweringMod, 1);
        this.getTooltip(tooltip, "genetic_decay", this.geneticDecayMod, (this == EnumBeeModifiers.GENTLE) ? 2 : 1);
    }
    
    @SideOnly(Side.CLIENT)
    private void getTooltip(final List<String> tooltip, final String type, final float value, final int decimals) {
        if (value == 1.0f) {
            return;
        }
        final String translated = I18n.func_74838_a("magicbees.frame.modifier." + type);
        tooltip.add(String.format(translated + ": %." + decimals + "fx", value));
    }
    
    public float getTerritoryModifier(@Nonnull final IBeeGenome genome, final float currentModifier) {
        return this.territoryMod;
    }
    
    public float getMutationModifier(@Nonnull final IBeeGenome genome, @Nonnull final IBeeGenome mate, final float currentModifier) {
        return this.mutationMod;
    }
    
    public float getLifespanModifier(@Nonnull final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
        return this.lifespanMod;
    }
    
    public float getProductionModifier(@Nonnull final IBeeGenome genome, final float currentModifier) {
        return this.productionMod;
    }
    
    public float getFloweringModifier(@Nonnull final IBeeGenome genome, final float currentModifier) {
        return this.floweringMod;
    }
    
    public float getGeneticDecay(@Nonnull final IBeeGenome genome, final float currentModifier) {
        return this.geneticDecayMod;
    }
    
    public boolean isSealed() {
        return this.isSealed;
    }
    
    public boolean isSelfLighted() {
        return this.isLit;
    }
    
    public boolean isSunlightSimulated() {
        return this.isSunlit;
    }
    
    public boolean isHellish() {
        return this.isHellish;
    }
}
