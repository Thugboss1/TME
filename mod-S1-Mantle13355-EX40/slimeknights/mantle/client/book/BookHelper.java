// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Arrays;
import net.minecraft.nbt.NBTBase;
import net.minecraft.item.ItemStack;

public class BookHelper
{
    public static String getSavedPage(final ItemStack item) {
        if (!item.func_190926_b() && item.func_77942_o()) {
            final NBTTagCompound mantleBook = item.func_77978_p().func_74775_l("mantle").func_74775_l("book");
            if (mantleBook.func_150297_b("page", Arrays.asList(NBTBase.field_82578_b).indexOf("STRING"))) {
                return mantleBook.func_74779_i("page");
            }
        }
        return "";
    }
    
    public static void writeSavedPage(final ItemStack item, final String page) {
        NBTTagCompound compound = item.func_77978_p();
        if (compound == null) {
            compound = new NBTTagCompound();
        }
        final NBTTagCompound mantle = compound.func_74775_l("mantle");
        final NBTTagCompound book = mantle.func_74775_l("book");
        book.func_74778_a("page", page);
        mantle.func_74782_a("book", (NBTBase)book);
        compound.func_74782_a("mantle", (NBTBase)mantle);
        item.func_77982_d(compound);
    }
}
