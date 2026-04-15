// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.alleles;

import forestry.api.genetics.EnumTolerance;
import net.minecraft.util.math.Vec3i;
import java.util.Locale;
import forestry.apiculture.flowers.FlowerProvider;

public class EnumAllele
{
    public enum Fertility implements IAlleleValue<Integer>
    {
        LOW(Integer.valueOf(1), true), 
        NORMAL(Integer.valueOf(2), true), 
        HIGH(Integer.valueOf(3)), 
        MAXIMUM(Integer.valueOf(4));
        
        private final Integer value;
        private final boolean dominant;
        
        private Fertility(final Integer value) {
            this(value, false);
        }
        
        private Fertility(final Integer value, final boolean dominant) {
            this.value = value;
            this.dominant = dominant;
        }
        
        @Override
        public Integer getValue() {
            return this.value;
        }
        
        @Override
        public boolean isDominant() {
            return this.dominant;
        }
    }
    
    public enum Fireproof implements IAlleleValue<Boolean>
    {
        TRUE(true), 
        FALSE(false);
        
        private final boolean value;
        private final boolean dominant;
        
        private Fireproof(final boolean value) {
            this(value, false);
        }
        
        private Fireproof(final boolean value, final boolean dominant) {
            this.value = value;
            this.dominant = dominant;
        }
        
        @Override
        public boolean isDominant() {
            return this.dominant;
        }
        
        @Override
        public Boolean getValue() {
            return this.value;
        }
    }
    
    public enum Flowering implements IAlleleValue<Integer>
    {
        SLOWEST(Integer.valueOf(5), true), 
        SLOWER(Integer.valueOf(10)), 
        SLOW(Integer.valueOf(15)), 
        AVERAGE(Integer.valueOf(20)), 
        FAST(Integer.valueOf(25)), 
        FASTER(Integer.valueOf(30)), 
        FASTEST(Integer.valueOf(35)), 
        MAXIMUM(Integer.valueOf(99), true);
        
        private final Integer value;
        private final boolean dominant;
        
        private Flowering(final Integer value) {
            this(value, false);
        }
        
        private Flowering(final Integer value, final boolean dominant) {
            this.value = value;
            this.dominant = dominant;
        }
        
        @Override
        public Integer getValue() {
            return this.value;
        }
        
        @Override
        public boolean isDominant() {
            return this.dominant;
        }
    }
    
    public enum Flowers implements IAlleleValue<FlowerProvider>
    {
        VANILLA("flowersVanilla", true), 
        NETHER("flowersNether"), 
        CACTI("flowersCacti"), 
        MUSHROOMS("flowersMushrooms"), 
        END("flowersEnd"), 
        JUNGLE("flowersJungle"), 
        SNOW("flowersSnow", true), 
        WHEAT("flowersWheat", true), 
        GOURD("flowersGourd", true);
        
        private final FlowerProvider value;
        private final boolean dominant;
        
        private Flowers(final String flowerType) {
            this(flowerType, false);
        }
        
        private Flowers(final String flowerType, final boolean dominant) {
            final String lowercaseName = this.toString().toLowerCase(Locale.ENGLISH);
            this.value = new FlowerProvider(flowerType, "for.flowers." + lowercaseName);
            this.dominant = dominant;
        }
        
        @Override
        public FlowerProvider getValue() {
            return this.value;
        }
        
        @Override
        public boolean isDominant() {
            return this.dominant;
        }
    }
    
    public enum Height implements IAlleleValue<Float>
    {
        SMALLEST(0.25f), 
        SMALLER(0.5f), 
        SMALL(0.75f), 
        AVERAGE(1.0f), 
        LARGE(1.25f), 
        LARGER(1.5f), 
        LARGEST(1.75f), 
        GIGANTIC(2.0f);
        
        private final float value;
        private final boolean dominant;
        
        private Height(final float value) {
            this(value, false);
        }
        
        private Height(final float value, final boolean dominant) {
            this.value = value;
            this.dominant = dominant;
        }
        
        @Override
        public Float getValue() {
            return this.value;
        }
        
        @Override
        public boolean isDominant() {
            return this.dominant;
        }
    }
    
    public enum Lifespan implements IAlleleValue<Integer>
    {
        SHORTEST(Integer.valueOf(10)), 
        SHORTER(Integer.valueOf(20), true), 
        SHORT(Integer.valueOf(30), true), 
        SHORTENED(Integer.valueOf(35), true), 
        NORMAL(Integer.valueOf(40)), 
        ELONGATED(Integer.valueOf(45), true), 
        LONG(Integer.valueOf(50)), 
        LONGER(Integer.valueOf(60)), 
        LONGEST(Integer.valueOf(70));
        
        private final Integer value;
        private final boolean dominant;
        
        private Lifespan(final Integer value) {
            this(value, false);
        }
        
        private Lifespan(final Integer value, final boolean dominant) {
            this.value = value;
            this.dominant = dominant;
        }
        
        @Override
        public Integer getValue() {
            return this.value;
        }
        
        @Override
        public boolean isDominant() {
            return this.dominant;
        }
    }
    
    public enum Maturation implements IAlleleValue<Integer>
    {
        SLOWEST(Integer.valueOf(10), true), 
        SLOWER(Integer.valueOf(7)), 
        SLOW(Integer.valueOf(5), true), 
        AVERAGE(Integer.valueOf(4)), 
        FAST(Integer.valueOf(3)), 
        FASTER(Integer.valueOf(2)), 
        FASTEST(Integer.valueOf(1));
        
        private final Integer value;
        private final boolean dominant;
        
        private Maturation(final Integer value) {
            this(value, false);
        }
        
        private Maturation(final Integer value, final boolean dominant) {
            this.value = value;
            this.dominant = dominant;
        }
        
        @Override
        public Integer getValue() {
            return this.value;
        }
        
        @Override
        public boolean isDominant() {
            return this.dominant;
        }
    }
    
    public enum Saplings implements IAlleleValue<Float>
    {
        LOWEST(0.01f, true), 
        LOWER(0.025f, true), 
        LOW(0.035f, true), 
        AVERAGE(0.05f, true), 
        HIGH(0.1f, true), 
        HIGHER(0.2f, true), 
        HIGHEST(0.3f, true);
        
        private final float value;
        private final boolean dominant;
        
        private Saplings(final float value) {
            this(value, false);
        }
        
        private Saplings(final float value, final boolean dominant) {
            this.value = value;
            this.dominant = dominant;
        }
        
        @Override
        public Float getValue() {
            return this.value;
        }
        
        @Override
        public boolean isDominant() {
            return this.dominant;
        }
    }
    
    public enum Sappiness implements IAlleleValue<Float>
    {
        LOWEST(Float.valueOf(0.1f), true), 
        LOWER(Float.valueOf(0.2f), true), 
        LOW(Float.valueOf(0.3f), true), 
        AVERAGE(Float.valueOf(0.4f), true), 
        HIGH(Float.valueOf(0.6f), true), 
        HIGHER(Float.valueOf(0.8f)), 
        HIGHEST(Float.valueOf(1.0f));
        
        private final Float value;
        private final boolean dominant;
        
        private Sappiness(final Float value) {
            this(value, false);
        }
        
        private Sappiness(final Float value, final boolean dominant) {
            this.value = value;
            this.dominant = dominant;
        }
        
        @Override
        public Float getValue() {
            return this.value;
        }
        
        @Override
        public boolean isDominant() {
            return this.dominant;
        }
    }
    
    public enum Size implements IAlleleValue<Float>
    {
        SMALLEST(0.3f), 
        SMALLER(0.4f), 
        SMALL(0.5f), 
        AVERAGE(0.6f), 
        LARGE(0.75f), 
        LARGER(0.9f), 
        LARGEST(1.0f);
        
        private final float value;
        private final boolean dominant;
        
        private Size(final float value) {
            this(value, false);
        }
        
        private Size(final float value, final boolean dominant) {
            this.value = value;
            this.dominant = dominant;
        }
        
        @Override
        public Float getValue() {
            return this.value;
        }
        
        @Override
        public boolean isDominant() {
            return this.dominant;
        }
    }
    
    public enum Speed implements IAlleleValue<Float>
    {
        SLOWEST(0.3f, true), 
        SLOWER(0.6f, true), 
        SLOW(0.8f, true), 
        NORMAL(1.0f), 
        FAST(1.2f, true), 
        FASTER(1.4f), 
        FASTEST(1.7f);
        
        private final float value;
        private final boolean dominant;
        
        private Speed(final float value) {
            this(value, false);
        }
        
        private Speed(final float value, final boolean dominant) {
            this.value = value;
            this.dominant = dominant;
        }
        
        @Override
        public Float getValue() {
            return this.value;
        }
        
        @Override
        public boolean isDominant() {
            return this.dominant;
        }
    }
    
    public enum Territory implements IAlleleValue<Vec3i>
    {
        AVERAGE(9, 6, 9), 
        LARGE(11, 8, 11), 
        LARGER(13, 12, 13), 
        LARGEST(15, 13, 15);
        
        private final Vec3i area;
        private final boolean dominant;
        
        private Territory(final int x, final int y, final int z) {
            this(x, y, z, false);
        }
        
        private Territory(final int x, final int y, final int z, final boolean dominant) {
            this.area = new Vec3i(x, y, z);
            this.dominant = dominant;
        }
        
        @Override
        public Vec3i getValue() {
            return this.area;
        }
        
        @Override
        public boolean isDominant() {
            return this.dominant;
        }
    }
    
    public enum Tolerance implements IAlleleValue<EnumTolerance>
    {
        NONE, 
        BOTH_1(true), 
        BOTH_2, 
        BOTH_3, 
        BOTH_4, 
        BOTH_5, 
        UP_1(true), 
        UP_2, 
        UP_3, 
        UP_4, 
        UP_5, 
        DOWN_1(true), 
        DOWN_2, 
        DOWN_3, 
        DOWN_4, 
        DOWN_5;
        
        private final EnumTolerance value;
        private final boolean dominant;
        
        private Tolerance() {
            this(false);
        }
        
        private Tolerance(final boolean dominant) {
            this.value = EnumTolerance.values()[this.ordinal()];
            this.dominant = dominant;
        }
        
        @Override
        public String toString() {
            return super.toString().replace("_", "");
        }
        
        @Override
        public EnumTolerance getValue() {
            return this.value;
        }
        
        @Override
        public boolean isDominant() {
            return this.dominant;
        }
    }
    
    public enum Yield implements IAlleleValue<Float>
    {
        LOWEST(0.025f, true), 
        LOWER(0.05f, true), 
        LOW(0.1f, true), 
        AVERAGE(0.2f, true), 
        HIGH(0.3f), 
        HIGHER(0.35f), 
        HIGHEST(0.4f);
        
        private final float value;
        private final boolean dominant;
        
        private Yield(final float value) {
            this(value, false);
        }
        
        private Yield(final float value, final boolean dominant) {
            this.value = value;
            this.dominant = dominant;
        }
        
        @Override
        public Float getValue() {
            return this.value;
        }
        
        @Override
        public boolean isDominant() {
            return this.dominant;
        }
    }
}
