// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.materials;

import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import slimeknights.tconstruct.library.tools.IToolPart;

public class ArmorMaterialType
{
    public static String CORE;
    public static String PLATES;
    public static String TRIM;
    
    public static PartMaterialType core(final IToolPart part) {
        return new PartMaterialType(part, new String[] { ArmorMaterialType.CORE });
    }
    
    public static PartMaterialType trim(final IToolPart part) {
        return new PartMaterialType(part, new String[] { ArmorMaterialType.TRIM });
    }
    
    public static PartMaterialType plating(final IToolPart part) {
        return new PartMaterialType(part, new String[] { ArmorMaterialType.PLATES });
    }
    
    static {
        ArmorMaterialType.CORE = "core";
        ArmorMaterialType.PLATES = "plates";
        ArmorMaterialType.TRIM = "trim";
    }
}
