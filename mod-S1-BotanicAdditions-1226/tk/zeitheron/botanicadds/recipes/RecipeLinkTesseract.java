// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.recipes;

import tk.zeitheron.botanicadds.blocks.tiles.TileManaTesseract;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import tk.zeitheron.botanicadds.init.BlocksBA;
import net.minecraft.item.Item;
import net.minecraft.item.crafting.ShapelessRecipes;

public class RecipeLinkTesseract extends ShapelessRecipes
{
    static final Item tesseract;
    
    public RecipeLinkTesseract() {
        super("", new ItemStack((Block)BlocksBA.MANA_TESSERACT), (NonNullList)items());
    }
    
    private static final NonNullList<Ingredient> items() {
        final NonNullList<Ingredient> i = (NonNullList<Ingredient>)NonNullList.func_191197_a(2, (Object)Ingredient.field_193370_a);
        i.set(0, (Object)Ingredient.func_193367_a(RecipeLinkTesseract.tesseract));
        i.set(1, (Object)new IngredientAnything());
        return i;
    }
    
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        ItemStack other = ItemStack.field_190927_a;
        ItemStack tess = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack it = inv.func_70301_a(i);
            if (!it.func_190926_b()) {
                if (it.func_77973_b() == RecipeLinkTesseract.tesseract && tess.func_190926_b()) {
                    tess = it;
                }
                else {
                    if (!other.func_190926_b()) {
                        return false;
                    }
                    other = it;
                }
            }
        }
        return !other.func_190926_b() && !tess.func_190926_b();
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack other = ItemStack.field_190927_a;
        ItemStack tess = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack it = inv.func_70301_a(i);
            if (!it.func_190926_b()) {
                if (it.func_77973_b() == RecipeLinkTesseract.tesseract && tess.func_190926_b()) {
                    tess = it;
                }
                else {
                    if (!other.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    other = it;
                }
            }
        }
        if (!other.func_190926_b() && !tess.func_190926_b()) {
            final ItemStack tess2 = tess.func_77946_l();
            if (!tess2.func_77942_o()) {
                tess2.func_77982_d(new NBTTagCompound());
            }
            tess2.func_77978_p().func_74768_a("Channel", TileManaTesseract.computeHash(other));
            tess2.func_190920_e(1);
            return tess2;
        }
        return ItemStack.field_190927_a;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final NonNullList<ItemStack> its = (NonNullList<ItemStack>)super.func_179532_b(inv);
        int otheri = 0;
        ItemStack other = ItemStack.field_190927_a;
        ItemStack tess = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack it = inv.func_70301_a(i);
            if (!it.func_190926_b()) {
                if (it.func_77973_b() == RecipeLinkTesseract.tesseract && tess.func_190926_b()) {
                    tess = it;
                }
                else if (other.func_190926_b()) {
                    other = it;
                    otheri = i;
                }
            }
        }
        its.set(otheri, (Object)other.func_77946_l().func_77979_a(1));
        return its;
    }
    
    static {
        tesseract = Item.func_150898_a((Block)BlocksBA.MANA_TESSERACT);
    }
}
