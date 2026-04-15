// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2;

import com.rwtema.extrautils2.blocks.TreeIronWoods;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.items.ItemIngredients;
import java.util.Locale;
import com.rwtema.extrautils2.blocks.LuxColors;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import com.rwtema.extrautils2.blocks.XUTree;
import com.rwtema.extrautils2.items.ItemLuxSaber;
import com.rwtema.extrautils2.backend.entries.ItemClassEntry;

public class XU2Entries112
{
    public static final ItemClassEntry<ItemLuxSaber> itemLuxSaber;
    public static final XUTree tree;
    
    public static void init() {
    }
    
    static {
        itemLuxSaber = new ItemClassEntry<ItemLuxSaber>(ItemLuxSaber.class) {
            @Override
            public void addRecipes() {
                final ItemStack crystal = XU2Entries.sunCrystal.newStack(1, 0);
                for (int i = 0; i < LuxColors.values().length; ++i) {
                    final LuxColors luxColors = LuxColors.values()[i];
                    final String glass = "blockGlass" + luxColors.name().substring(0, 1).toUpperCase(Locale.ENGLISH) + luxColors.name().substring(1).toLowerCase(Locale.ENGLISH);
                    this.addShaped("lux_saber_" + luxColors.name().toLowerCase(Locale.ENGLISH), this.newStack(1, i), "igi", "ici", "ibi", 'i', ItemIngredients.Type.EVIL_INFUSED_INGOT, 'g', glass, 'c', crystal, 'b', XU2Entries.redstoneCrystal);
                }
            }
        };
        tree = new TreeIronWoods();
    }
}
