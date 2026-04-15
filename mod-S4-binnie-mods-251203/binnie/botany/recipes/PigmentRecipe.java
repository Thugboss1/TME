// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.recipes;

import binnie.botany.api.genetics.IFlower;
import net.minecraft.item.Item;
import binnie.botany.modules.ModuleCeramic;
import binnie.botany.api.BotanyAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class PigmentRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public PigmentRecipe() {
        this.setRegistryName(new ResourceLocation("botany", "pigment"));
    }
    
    public boolean func_77569_a(final InventoryCrafting crafting, final World world) {
        return !this.func_77572_b(crafting).func_190926_b();
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting crafting) {
        int n = 0;
        ItemStack stack = ItemStack.field_190927_a;
        for (int i = 0; i < crafting.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = crafting.func_70301_a(i);
            if (!stackInSlot.func_190926_b()) {
                if (++n > 1) {
                    return ItemStack.field_190927_a;
                }
                if (BotanyAPI.flowerRoot.isMember(stackInSlot)) {
                    final IFlower flower = BotanyAPI.flowerRoot.getMember(stackInSlot);
                    if (flower != null && flower.getAge() >= 1) {
                        stack = new ItemStack((Item)ModuleCeramic.pigment, 1, flower.getGenome().getPrimaryColor().getID());
                    }
                }
            }
        }
        return stack;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 1 && height >= 1;
    }
}
