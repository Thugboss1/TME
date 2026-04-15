// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.recipe.alchemyTable;

import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.EnumDyeColor;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.item.ItemBanner;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.oredict.OreDictionary;
import java.util.List;
import net.minecraft.init.Items;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;

public class AlchemyTableDyeableRecipe extends AlchemyTableRecipe
{
    private ItemStack inputItem;
    
    public AlchemyTableDyeableRecipe(final int lpDrained, final int ticksRequired, final int tierRequired, final ItemStack inputItem) {
        super(inputItem, lpDrained, ticksRequired, tierRequired, new Object[0]);
        final ArrayList<ItemStack> validDyes = new ArrayList<ItemStack>();
        validDyes.add(new ItemStack(Items.field_151057_cb));
        validDyes.add(new ItemStack(Items.field_151100_aR, 1, 32767));
        final ArrayList<Object> recipe = new ArrayList<Object>();
        recipe.add(inputItem);
        recipe.add(validDyes);
        this.input = recipe;
        this.inputItem = inputItem;
    }
    
    @Override
    public ItemStack getRecipeOutput(final List<ItemStack> inputList) {
        int nameTagOrDyeLocation = -1;
        int inputItemLocation = -1;
        for (int x = 0; x < inputList.size(); ++x) {
            final ItemStack slot = inputList.get(x);
            if (slot != null) {
                final boolean match = OreDictionary.itemMatches(this.inputItem, slot, false);
                if (match) {
                    inputItemLocation = x;
                }
                else if (slot.func_77973_b() == Items.field_151057_cb || slot.func_77973_b() == Items.field_151100_aR) {
                    nameTagOrDyeLocation = x;
                }
            }
        }
        if (nameTagOrDyeLocation == -1 || inputItemLocation == -1) {
            return this.output.func_77946_l();
        }
        final ItemStack tagOrDyeStack = inputList.get(nameTagOrDyeLocation);
        final ItemStack inputStack = inputList.get(inputItemLocation);
        if (inputStack.func_190926_b() || tagOrDyeStack.func_190926_b()) {
            return this.output.func_77946_l();
        }
        final ItemStack outputStack = inputStack.func_77946_l();
        if (tagOrDyeStack.func_77973_b() == Items.field_151057_cb) {
            if (!outputStack.func_77942_o()) {
                outputStack.func_77982_d(new NBTTagCompound());
            }
            outputStack.func_77978_p().func_74778_a("color", tagOrDyeStack.func_82833_r());
            return outputStack;
        }
        final EnumDyeColor dyeColor = ItemBanner.func_179225_h(tagOrDyeStack);
        if (!outputStack.func_77942_o()) {
            outputStack.func_77982_d(new NBTTagCompound());
        }
        outputStack.func_77978_p().func_74778_a("color", String.valueOf(Utils.DYE_COLOR_VALUES.getOrDefault(dyeColor, 0)));
        return outputStack;
    }
    
    @Override
    public boolean matches(final List<ItemStack> checkedList, final World world, final BlockPos pos) {
        boolean hasNameTagOrDye = false;
        boolean hasInputItem = false;
        for (final ItemStack slot : checkedList) {
            if (!slot.func_190926_b()) {
                final boolean match = OreDictionary.itemMatches(this.inputItem, slot, false);
                if (match && hasInputItem) {
                    return false;
                }
                if (match) {
                    hasInputItem = true;
                }
                else {
                    if (slot.func_77973_b() != Items.field_151057_cb && slot.func_77973_b() != Items.field_151100_aR) {
                        continue;
                    }
                    if (hasNameTagOrDye) {
                        return false;
                    }
                    hasNameTagOrDye = true;
                }
            }
        }
        return hasNameTagOrDye && hasInputItem;
    }
}
