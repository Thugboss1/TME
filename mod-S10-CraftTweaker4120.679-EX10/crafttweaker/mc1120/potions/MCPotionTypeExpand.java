// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.potions;

import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.potion.PotionType;
import crafttweaker.api.potions.IPotionType;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.potions.IPotionType")
@ZenRegister
public class MCPotionTypeExpand
{
    @ZenMethodStatic
    public static IPotionType fromString(final String id) {
        return CraftTweakerMC.getIPotionType(PotionType.func_185168_a(id));
    }
}
