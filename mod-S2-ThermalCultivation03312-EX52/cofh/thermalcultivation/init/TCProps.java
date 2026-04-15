// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalcultivation.init;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import cofh.core.gui.CreativeTabCore;
import cofh.thermalcultivation.ThermalCultivation;
import cofh.thermalfoundation.ThermalFoundation;
import cofh.thermalfoundation.init.TFProps;

public class TCProps
{
    private TCProps() {
    }
    
    public static void preInit() {
        configCommon();
        configClient();
    }
    
    private static void configCommon() {
    }
    
    private static void configClient() {
        if (TFProps.useUnifiedTabs) {
            ThermalCultivation.tabCommon = ThermalFoundation.tabCommon;
            ThermalCultivation.tabItems = ThermalFoundation.tabItems;
            ThermalCultivation.tabUtils = ThermalFoundation.tabUtils;
            TFProps.initToolTab();
            ThermalCultivation.tabTools = ThermalFoundation.tabTools;
        }
        else {
            ThermalCultivation.tabCommon = (CreativeTabs)new CreativeTabCore("thermalcultivation") {
                @SideOnly(Side.CLIENT)
                public ItemStack func_78016_d() {
                    return new ItemStack((Item)TCItems.itemWateringCan, 1, 1);
                }
            };
            ThermalCultivation.tabItems = ThermalCultivation.tabCommon;
            ThermalCultivation.tabUtils = ThermalCultivation.tabCommon;
            ThermalCultivation.tabTools = ThermalCultivation.tabCommon;
        }
    }
}
