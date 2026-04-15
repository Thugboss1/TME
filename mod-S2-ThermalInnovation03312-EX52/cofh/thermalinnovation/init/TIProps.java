// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalinnovation.init;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import cofh.core.gui.CreativeTabCore;
import cofh.thermalinnovation.ThermalInnovation;
import cofh.thermalfoundation.ThermalFoundation;
import cofh.thermalfoundation.init.TFProps;

public class TIProps
{
    private TIProps() {
    }
    
    public static void preInit() {
        configCommon();
        configClient();
    }
    
    private static void configCommon() {
    }
    
    private static void configClient() {
        if (TFProps.useUnifiedTabs) {
            ThermalInnovation.tabCommon = ThermalFoundation.tabCommon;
            ThermalInnovation.tabItems = ThermalFoundation.tabItems;
            ThermalInnovation.tabUtils = ThermalFoundation.tabUtils;
            TFProps.initToolTab();
            ThermalInnovation.tabTools = ThermalFoundation.tabTools;
        }
        else {
            ThermalInnovation.tabCommon = (CreativeTabs)new CreativeTabCore("thermalinnovation") {
                @SideOnly(Side.CLIENT)
                public ItemStack func_78016_d() {
                    return new ItemStack((Item)TIItems.itemDrill, 1, 1);
                }
            };
            ThermalInnovation.tabItems = ThermalInnovation.tabCommon;
            ThermalInnovation.tabUtils = ThermalInnovation.tabCommon;
            ThermalInnovation.tabTools = ThermalInnovation.tabCommon;
        }
    }
}
