// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.crafting;

import net.minecraft.item.Item;
import thaumicperiphery.ModContent;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ModItems;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class PhantomInkRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public static final String TAG_PHANTOM_INK = "phantomInk";
    
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        boolean ink = false;
        boolean inkable = false;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (!ink && stack.func_77973_b() == ModItems.phantomInk) {
                    ink = true;
                }
                else {
                    if (inkable || !this.isInkable(stack)) {
                        return false;
                    }
                    inkable = true;
                }
            }
        }
        return ink && inkable;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack result = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (this.isInkable(stack)) {
                    result = stack.func_77946_l();
                    break;
                }
            }
        }
        if (!result.func_190926_b()) {
            NBTTagCompound tag = result.func_77942_o() ? result.func_77978_p() : new NBTTagCompound();
            if (tag.func_74764_b("phantomInk")) {
                tag.func_82580_o("phantomInk");
                if (tag.func_82582_d()) {
                    tag = null;
                }
            }
            else {
                tag.func_74757_a("phantomInk", true);
            }
            result.func_77982_d(tag);
        }
        return result;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    public boolean func_192399_d() {
        return true;
    }
    
    protected boolean isInkable(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        final int meta = stack.func_77960_j();
        boolean inkable = false;
        if (item == ItemsTC.amuletVis) {
            inkable = true;
        }
        if (item == ItemsTC.focusPouch) {
            inkable = true;
        }
        if (item == ModContent.pauldron || item == ModContent.pauldron_repulsion || item == ModContent.magic_quiver || item == ModContent.vis_phylactery) {
            inkable = true;
        }
        if (item == ItemsTC.baubles && (meta == 0 || meta == 2 || meta == 4 || meta == 6)) {
            inkable = true;
        }
        return inkable;
    }
    
    public static boolean hasPhantomInk(final ItemStack stack) {
        return stack.func_77942_o() && stack.func_77978_p().func_74764_b("phantomInk");
    }
}
