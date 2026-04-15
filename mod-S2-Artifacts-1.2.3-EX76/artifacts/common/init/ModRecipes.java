// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.init;

import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ModRecipes
{
    public static void init() {
        GameRegistry.addSmelting((Item)ModItems.EVERLASTING_PORKCHOP, new ItemStack((Item)ModItems.EVERLASTING_COOKED_PORKCHOP), 0.35f);
        GameRegistry.addSmelting((Item)ModItems.EVERLASTING_BEEF, new ItemStack((Item)ModItems.EVERLASTING_COOKED_BEEF), 0.35f);
        GameRegistry.addSmelting((Item)ModItems.EVERLASTING_CHICKEN, new ItemStack((Item)ModItems.EVERLASTING_COOKED_CHICKEN), 0.35f);
        GameRegistry.addSmelting((Item)ModItems.EVERLASTING_RABBIT, new ItemStack((Item)ModItems.EVERLASTING_COOKED_RABBIT), 0.35f);
        GameRegistry.addSmelting((Item)ModItems.EVERLASTING_MUTTON, new ItemStack((Item)ModItems.EVERLASTING_COOKED_MUTTON), 0.35f);
        GameRegistry.addSmelting((Item)ModItems.EVERLASTING_COD, new ItemStack((Item)ModItems.EVERLASTING_COOKED_COD), 0.35f);
        GameRegistry.addSmelting((Item)ModItems.EVERLASTING_SALMON, new ItemStack((Item)ModItems.EVERLASTING_COOKED_SALMON), 0.35f);
    }
}
