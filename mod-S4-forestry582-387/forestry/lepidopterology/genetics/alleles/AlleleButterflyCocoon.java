// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics.alleles;

import forestry.api.genetics.IAlleleProperty;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import java.util.Map;
import net.minecraft.block.properties.PropertyInteger;
import forestry.lepidopterology.blocks.PropertyCocoon;
import forestry.api.lepidopterology.IAlleleButterflyCocoon;
import forestry.core.genetics.alleles.AlleleCategorized;

public class AlleleButterflyCocoon extends AlleleCategorized implements IAlleleButterflyCocoon
{
    public static final PropertyCocoon COCOON;
    public static final PropertyInteger AGE;
    private final Map<ItemStack, Float> loot;
    private final String name;
    
    public AlleleButterflyCocoon(final String name, final boolean isDominant) {
        super("forestry", "cocoon", name, isDominant);
        this.loot = new HashMap<ItemStack, Float>();
        this.name = name;
    }
    
    private static String getAgeKey(final int age) {
        if (age == 0) {
            return "early";
        }
        if (age == 1) {
            return "middle";
        }
        return "late";
    }
    
    @Override
    public String getCocoonName() {
        return this.name;
    }
    
    @Override
    public ModelResourceLocation getCocoonItemModel(final int age) {
        return new ModelResourceLocation("forestry:lepidopterology/cocoons/cocoon_" + this.name + "_" + getAgeKey(age), "inventory");
    }
    
    @Override
    public void clearLoot() {
        this.loot.clear();
    }
    
    @Override
    public void addLoot(final ItemStack loot, final float chance) {
        this.loot.put(loot, chance);
    }
    
    @Override
    public Map<ItemStack, Float> getCocoonLoot() {
        return Collections.unmodifiableMap((Map<? extends ItemStack, ? extends Float>)this.loot);
    }
    
    @Override
    public int compareTo(final IAlleleButterflyCocoon o) {
        return 0;
    }
    
    static {
        COCOON = new PropertyCocoon("cocoon");
        AGE = PropertyInteger.func_177719_a("age", 0, 2);
    }
}
