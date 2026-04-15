// 
// Decompiled by Procyon v0.6.0
// 

package workbench.botanianeedsit;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import workbench.botanianeedsit.common.item.ManaCapacitorItem;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;

public class ModObjects
{
    public static CreativeTabs creativeTab;
    public static final String MANA_CHARGER_BLOCK_NAME = "mana_charger";
    public static final String MANA_CAPACITOR_MANASTEEL_NAME = "mana_capacitor_manasteel";
    public static final String MANA_CAPACITOR_ELEMENTIUM_NAME = "mana_capacitor_elementium";
    public static final String MANA_CAPACITOR_TERRASTEEL_NAME = "mana_capacitor_terrasteel";
    @GameRegistry.ObjectHolder("botanianeedsit:mana_charger")
    public static final Block MANA_CHARGER_BLOCK;
    @GameRegistry.ObjectHolder("botanianeedsit:mana_capacitor_manasteel")
    public static final ManaCapacitorItem MANA_CAPACITOR_MANASTEEL;
    @GameRegistry.ObjectHolder("botanianeedsit:mana_capacitor_elementium")
    public static final ManaCapacitorItem MANA_CAPACITOR_ELEMENTIUM;
    @GameRegistry.ObjectHolder("botanianeedsit:mana_capacitor_terrasteel")
    public static final ManaCapacitorItem MANA_CAPACITOR_TERRASTEEL;
    
    static {
        ModObjects.creativeTab = new CreativeTabs("botanianeedsit") {
            public ItemStack func_78016_d() {
                return new ItemStack((Item)ModObjects.MANA_CAPACITOR_TERRASTEEL);
            }
        };
        MANA_CHARGER_BLOCK = null;
        MANA_CAPACITOR_MANASTEEL = null;
        MANA_CAPACITOR_ELEMENTIUM = null;
        MANA_CAPACITOR_TERRASTEEL = null;
    }
}
