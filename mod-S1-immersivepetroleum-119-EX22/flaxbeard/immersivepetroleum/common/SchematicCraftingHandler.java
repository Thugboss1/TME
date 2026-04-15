// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common;

import blusunrize.immersiveengineering.common.IEContent;
import flaxbeard.immersivepetroleum.common.items.ItemProjector;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraftforge.oredict.RecipeSorter;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class SchematicCraftingHandler extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        return new SchematicResult(inv).canCraft;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        return new SchematicResult(inv).output;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return new SchematicResult(inv).remaining;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 2 && height >= 2;
    }
    
    static {
        RecipeSorter.register("immersivepetroleum:schematicCrafting", (Class)SchematicCraftingHandler.class, RecipeSorter.Category.SHAPELESS, "after:minecraft:shapeless");
    }
    
    private class SchematicResult
    {
        private final boolean canCraft;
        private final NonNullList<ItemStack> remaining;
        private final ItemStack output;
        private ItemStack manual;
        int manualStack;
        
        public SchematicResult(final InventoryCrafting inv) {
            this.manualStack = 0;
            this.manual = ItemStack.field_190927_a;
            this.canCraft = this.process(inv);
            if (this.canCraft) {
                (this.remaining = (NonNullList<ItemStack>)NonNullList.func_191197_a(9, (Object)ItemStack.field_190927_a)).set(this.manualStack, (Object)this.manual.func_77946_l());
                String last = "";
                last = ItemNBTHelper.getString(this.manual, "lastMultiblock");
                final ItemStack op = new ItemStack(IPContent.itemProjector, 1, 0);
                ItemNBTHelper.setString(op, "multiblock", last);
                ItemProjector.setFlipped(op, true);
                this.output = op;
            }
            else {
                this.remaining = (NonNullList<ItemStack>)NonNullList.func_191197_a(9, (Object)ItemStack.field_190927_a);
                this.output = ItemStack.field_190927_a;
            }
        }
        
        private boolean process(final InventoryCrafting inv) {
            boolean hasPaper = false;
            for (int i = 0; i < inv.func_70302_i_(); ++i) {
                final ItemStack stack = inv.func_70301_a(i);
                if (!stack.func_190926_b()) {
                    if (stack.func_77973_b() == IEContent.itemTool && stack.func_77952_i() == 3) {
                        if (!this.manual.func_190926_b() || !ItemNBTHelper.hasKey(stack, "lastMultiblock")) {
                            return false;
                        }
                        this.manual = stack;
                        this.manualStack = i;
                    }
                    else {
                        if (stack.func_77973_b() != IPContent.itemProjector) {
                            return false;
                        }
                        if (hasPaper) {
                            return false;
                        }
                        hasPaper = true;
                    }
                }
            }
            return !this.manual.func_190926_b() && hasPaper;
        }
    }
}
