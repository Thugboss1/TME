// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.recipes;

import java.util.Iterator;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.HashMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.api.recipes.IDescriptiveRecipe;
import net.minecraftforge.oredict.ShapedOreRecipe;

public class ShapedRecipeCustom extends ShapedOreRecipe implements IDescriptiveRecipe
{
    private final NonNullList<NonNullList<ItemStack>> input;
    private final NonNullList<String> oreDicts;
    private int width;
    private int height;
    private boolean mirrored;
    
    public ShapedRecipeCustom(final ItemStack result, Object... recipe) {
        super((ResourceLocation)null, result, recipe);
        this.mirrored = true;
        final ItemStack output = result.func_77946_l();
        String shape = "";
        int idx = 0;
        if (recipe[idx] instanceof Boolean) {
            this.mirrored = (boolean)recipe[idx];
            if (recipe[idx + 1] instanceof Object[]) {
                recipe = (Object[])recipe[idx + 1];
            }
            else {
                idx = 1;
            }
        }
        if (recipe[idx] instanceof String[]) {
            final String[] array;
            final String[] parts = array = (String[])recipe[idx++];
            for (final String s : array) {
                this.width = s.length();
                shape += s;
            }
            this.height = parts.length;
        }
        else {
            while (recipe[idx] instanceof String) {
                final String s2 = (String)recipe[idx++];
                shape += s2;
                this.width = s2.length();
                ++this.height;
            }
        }
        if (this.width * this.height != shape.length()) {
            String ret = "Invalid shaped ore recipe: ";
            for (final Object tmp : recipe) {
                ret = ret + tmp + ", ";
            }
            ret += output;
            throw new RuntimeException(ret);
        }
        final HashMap<Character, NonNullList<ItemStack>> itemMap = new HashMap<Character, NonNullList<ItemStack>>();
        final HashMap<Character, String> oreMap = new HashMap<Character, String>();
        while (idx < recipe.length) {
            final Character chr = (Character)recipe[idx];
            final Object in = recipe[idx + 1];
            if (in instanceof ItemStack) {
                final ItemStack copy = ((ItemStack)in).func_77946_l();
                final NonNullList<ItemStack> ingredient = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                ingredient.add((Object)copy);
                itemMap.put(chr, ingredient);
            }
            else if (in instanceof Item) {
                final ItemStack itemStack = new ItemStack((Item)in);
                final NonNullList<ItemStack> ingredient = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                ingredient.add((Object)itemStack);
                itemMap.put(chr, ingredient);
            }
            else if (in instanceof Block) {
                final ItemStack itemStack = new ItemStack((Block)in, 1, 32767);
                final NonNullList<ItemStack> ingredient = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                ingredient.add((Object)itemStack);
                itemMap.put(chr, ingredient);
            }
            else {
                if (!(in instanceof String)) {
                    String ret2 = "Invalid shaped ore recipe: ";
                    for (final Object tmp2 : recipe) {
                        ret2 = ret2 + tmp2 + ", ";
                    }
                    ret2 += output;
                    throw new RuntimeException(ret2);
                }
                itemMap.put(chr, (NonNullList<ItemStack>)OreDictionary.getOres((String)in));
                oreMap.put(chr, (String)in);
            }
            idx += 2;
        }
        this.input = (NonNullList<NonNullList<ItemStack>>)NonNullList.func_191197_a(shape.length(), (Object)NonNullList.func_191196_a());
        this.oreDicts = (NonNullList<String>)NonNullList.func_191197_a(shape.length(), (Object)"");
        int x = 0;
        for (final char chr2 : shape.toCharArray()) {
            final NonNullList<ItemStack> stacks = itemMap.get(chr2);
            if (stacks != null) {
                this.input.set(x, (Object)stacks);
                if (oreMap.get(chr2) != null) {
                    this.oreDicts.set(x, (Object)oreMap.get(chr2));
                }
            }
            ++x;
        }
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public NonNullList<NonNullList<ItemStack>> getRawIngredients() {
        return this.input;
    }
    
    public NonNullList<String> getOreDicts() {
        return this.oreDicts;
    }
    
    public ItemStack getOutput() {
        return this.func_77571_b();
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        for (int x = 0; x <= inv.func_174922_i() - this.width; ++x) {
            for (int y = 0; y <= inv.func_174923_h() - this.height; ++y) {
                if (this.checkMatch(inv, x, y, false)) {
                    return true;
                }
                if (this.mirrored && this.checkMatch(inv, x, y, true)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean func_192399_d() {
        return false;
    }
    
    public boolean checkMatch(final InventoryCrafting inv, final int startX, final int startY, final boolean mirror) {
        for (int x = 0; x < inv.func_174922_i(); ++x) {
            for (int y = 0; y < inv.func_174923_h(); ++y) {
                final int subX = x - startX;
                final int subY = y - startY;
                NonNullList<ItemStack> target = null;
                if (subX >= 0 && subY >= 0 && subX < this.width && subY < this.height) {
                    if (mirror) {
                        target = (NonNullList<ItemStack>)this.input.get(this.width - subX - 1 + subY * this.width);
                    }
                    else {
                        target = (NonNullList<ItemStack>)this.input.get(subX + subY * this.width);
                    }
                }
                final ItemStack stackInSlot = inv.func_70463_b(x, y);
                if (target != null && !target.isEmpty()) {
                    boolean matched = false;
                    for (Iterator<ItemStack> itr = target.iterator(); itr.hasNext() && !matched; matched = ItemStackUtil.isCraftingEquivalent(itr.next(), stackInSlot)) {}
                    if (!matched) {
                        return false;
                    }
                }
                else if (!stackInSlot.func_190926_b()) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public static ShapedRecipeCustom createShapedRecipe(final ItemStack product, final Object... materials) {
        return new ShapedRecipeCustom(product, materials);
    }
}
