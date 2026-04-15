// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.crafting;

import net.minecraftforge.oredict.RecipeSorter;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class BiomeEssenceRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    private ItemStack recipeOutput;
    
    public BiomeEssenceRecipe() {
        this.recipeOutput = ItemStack.field_190927_a;
    }
    
    public boolean func_77569_a(final InventoryCrafting inventoryCrafting, final World world) {
        ItemStack biomeRadar = ItemStack.field_190927_a;
        ItemStack biomeEssence = ItemStack.field_190927_a;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                final ItemStack itemstack = inventoryCrafting.func_70463_b(j, i);
                if (itemstack != null) {
                    if (itemstack.func_77973_b() == BOPItems.biome_finder) {
                        biomeRadar = itemstack.func_77946_l();
                    }
                    else if (itemstack.func_77973_b() == BOPItems.biome_essence) {
                        biomeEssence = itemstack.func_77946_l();
                    }
                }
            }
        }
        if (biomeRadar.func_190926_b() || biomeEssence.func_190926_b()) {
            return false;
        }
        if (!biomeEssence.func_77942_o() || !biomeEssence.func_77978_p().func_74764_b("biomeID")) {
            return false;
        }
        final int biomeID = biomeEssence.func_77978_p().func_74762_e("biomeID");
        if (!biomeRadar.func_77942_o()) {
            biomeRadar.func_77982_d(new NBTTagCompound());
        }
        biomeRadar.func_77978_p().func_74768_a("biomeIDToFind", biomeID);
        biomeRadar.func_77978_p().func_74757_a("found", false);
        this.recipeOutput = biomeRadar;
        return true;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting var1) {
        return this.recipeOutput.func_77946_l();
    }
    
    public ItemStack func_77571_b() {
        return this.recipeOutput;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final NonNullList<ItemStack> itemList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack itemstack = inv.func_70301_a(i);
            itemList.add(i, (Object)ForgeHooks.getContainerItem(itemstack));
        }
        return itemList;
    }
    
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 1;
    }
    
    static {
        RecipeSorter.register("biomesoplenty:biome_essence", (Class)BiomeEssenceRecipe.class, RecipeSorter.Category.SHAPELESS, "after:minecraft:shapeless");
    }
}
