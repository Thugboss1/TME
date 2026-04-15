// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.genetics;

import forestry.api.genetics.ISpeciesType;

public enum EnumFlowerStage implements ISpeciesType
{
    FLOWER("Flower"), 
    SEED("Seed"), 
    POLLEN("Pollen");
    
    public static final EnumFlowerStage[] VALUES;
    private final String name;
    
    private EnumFlowerStage(final String name) {
        this.name = name;
    }
    
    public static EnumFlowerStage getStage(final IFlower flower) {
        return getStage(flower.getAge());
    }
    
    public static EnumFlowerStage getStage(final int age) {
        return (age == 0) ? EnumFlowerStage.SEED : EnumFlowerStage.FLOWER;
    }
    
    public String getName() {
        return this.name;
    }
    
    static {
        VALUES = values();
    }
}
