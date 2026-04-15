// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ModItems;
import net.minecraft.tileentity.BannerPattern;

public final class ModBanners
{
    public static void init() {
        final Class<? extends Enum<?>> clazz = (Class<? extends Enum<?>>)BannerPattern.class;
        addPattern(clazz, "flower", "flr", new ItemStack(ModItems.manaResource, 1, 3));
        addPattern(clazz, "lexicon", "lex", new ItemStack(ModItems.lexicon));
        addPattern(clazz, "logo", "lgo", new ItemStack(ModItems.manaResource, 1, 4));
        addPattern(clazz, "sapling", "spl", new ItemStack(ModItems.manaResource, 1, 13));
        addPattern(clazz, "tiny_potato", "tpt", new ItemStack(ModBlocks.tinyPotato));
        addPattern(clazz, "spark_dispersive", "sds", new ItemStack(ModItems.sparkUpgrade, 1, 0));
        addPattern(clazz, "spark_dominant", "sdm", new ItemStack(ModItems.sparkUpgrade, 1, 1));
        addPattern(clazz, "spark_recessive", "src", new ItemStack(ModItems.sparkUpgrade, 1, 2));
        addPattern(clazz, "spark_isolated", "sis", new ItemStack(ModItems.sparkUpgrade, 1, 3));
        addPattern(clazz, "fish", "fis", new ItemStack(Items.field_151115_aP));
        addPattern(clazz, "axe", "axe", new ItemStack(Items.field_151036_c));
        addPattern(clazz, "hoe", "hoe", new ItemStack(Items.field_151019_K));
        addPattern(clazz, "pickaxe", "pik", new ItemStack(Items.field_151035_b));
        addPattern(clazz, "shovel", "shv", new ItemStack(Items.field_151037_a));
        addPattern(clazz, "sword", "srd", new ItemStack(Items.field_151040_l));
    }
    
    public static void addPattern(final Class<? extends Enum<?>> clazz, String name, String id, final ItemStack craftingItem) {
        name = "botania_" + name;
        id = "bt_" + id;
        EnumHelper.addEnum((Class)clazz, name.toUpperCase(), new Class[] { String.class, String.class, ItemStack.class }, new Object[] { name, id, craftingItem });
    }
}
