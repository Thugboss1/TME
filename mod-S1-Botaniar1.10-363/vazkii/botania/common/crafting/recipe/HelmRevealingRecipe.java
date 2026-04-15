// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import net.minecraft.nbt.NBTTagList;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import vazkii.botania.common.item.ModItems;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.crafting.ShapelessRecipes;

public class HelmRevealingRecipe extends ShapelessRecipes
{
    @GameRegistry.ObjectHolder("thaumcraft:goggles")
    private static Item goggles;
    private final Item botaniaHelm;
    private static final String TAG_RUNIC = "TC.RUNIC";
    private static final String TAG_WARP = "TC.WARP";
    private static final String TAG_INFUSION_ENCH = "infench";
    
    public HelmRevealingRecipe(final Item output, final Item botaniaHelm) {
        super("botania:helm_revealing", new ItemStack(output), NonNullList.func_193580_a((Object)Ingredient.field_193370_a, (Object[])new Ingredient[] { Ingredient.func_193367_a(botaniaHelm), Ingredient.func_193367_a(HelmRevealingRecipe.goggles) }));
        this.botaniaHelm = botaniaHelm;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        ItemStack helm = ItemStack.field_190927_a;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77973_b() == this.botaniaHelm) {
                helm = stack;
            }
        }
        if (helm.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack helmCopy = helm.func_77946_l();
        final Item helmItem = helmCopy.func_77973_b();
        ItemStack newHelm;
        if (helmItem == ModItems.manasteelHelm) {
            newHelm = new ItemStack(ModItems.manasteelHelmRevealing);
        }
        else if (helmItem == ModItems.terrasteelHelm) {
            newHelm = new ItemStack(ModItems.terrasteelHelmRevealing);
        }
        else {
            if (helmItem != ModItems.elementiumHelm) {
                return ItemStack.field_190927_a;
            }
            newHelm = new ItemStack(ModItems.elementiumHelmRevealing);
        }
        for (int j = 0; j < 6; ++j) {
            if (ItemNBTHelper.getBoolean(helmCopy, "AncientWill" + j, false)) {
                ItemNBTHelper.setBoolean(newHelm, "AncientWill" + j, true);
            }
        }
        final NBTTagList enchList = ItemNBTHelper.getList(helmCopy, "ench", 10, true);
        if (enchList != null) {
            ItemNBTHelper.setList(newHelm, "ench", enchList);
        }
        copyTCData(helmCopy, newHelm);
        return newHelm;
    }
    
    public boolean func_192399_d() {
        return true;
    }
    
    public static void copyTCData(final ItemStack source, final ItemStack destination) {
        final byte runicShielding = ItemNBTHelper.getByte(source, "TC.RUNIC", (byte)0);
        if (runicShielding != 0) {
            ItemNBTHelper.setByte(destination, "TC.RUNIC", runicShielding);
        }
        final byte warp = ItemNBTHelper.getByte(source, "TC.WARP", (byte)0);
        if (warp != 0) {
            ItemNBTHelper.setByte(destination, "TC.WARP", warp);
        }
        final NBTTagList infEnchList = ItemNBTHelper.getList(source, "infench", 10, true);
        if (infEnchList != null) {
            ItemNBTHelper.setList(destination, "infench", infEnchList);
        }
    }
    
    static {
        HelmRevealingRecipe.goggles = null;
    }
}
