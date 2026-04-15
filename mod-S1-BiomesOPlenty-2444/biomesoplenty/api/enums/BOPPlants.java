// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum BOPPlants implements IStringSerializable, IPagedVariants
{
    SHORTGRASS, 
    MEDIUMGRASS, 
    BUSH, 
    SPROUT, 
    POISONIVY, 
    BERRYBUSH, 
    SHRUB, 
    WHEATGRASS, 
    DAMPGRASS, 
    KORU, 
    CLOVERPATCH, 
    LEAFPILE, 
    DEADLEAFPILE, 
    DEADGRASS, 
    DESERTGRASS, 
    DESERTSPROUTS, 
    DUNEGRASS, 
    SPECTRALFERN, 
    THORN, 
    WILDRICE, 
    CATTAIL, 
    RIVERCANE, 
    TINYCACTUS, 
    DEVILWEED, 
    REED, 
    ROOT, 
    RAFFLESIA, 
    BARLEY;
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    @Override
    public String toString() {
        return this.func_176610_l();
    }
}
