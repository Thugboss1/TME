// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.init;

import thaumicenergistics.api.ThEApi;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class ModGlobals
{
    public static final String MOD_ID = "thaumicenergistics";
    public static final String MOD_NAME = "Thaumic Energistics";
    public static final String MOD_VERSION = "2.2.3";
    public static final String MOD_DEPENDENCIES = "required-after:appliedenergistics2@[rv6-stable-6,);required-after:thaumcraft@[6.1.BETA26,);after:thaumicjei";
    public static CreativeTabs CREATIVE_TAB;
    public static final String RESEARCH_CATEGORY;
    public static final String MOD_ID_AE2 = "appliedenergistics2";
    
    static {
        ModGlobals.CREATIVE_TAB = new CreativeTabs("ThaumicEnergistics") {
            public ItemStack func_78016_d() {
                final ItemStack icon = ThEApi.instance().items().essentiaCell1k().maybeStack(1).orElse(ItemStack.field_190927_a);
                if (icon.func_190926_b()) {
                    throw new NullPointerException("Unable to use essentiaCell1k for creative tab!");
                }
                return icon;
            }
        };
        RESEARCH_CATEGORY = "thaumicenergistics".toUpperCase();
    }
}
