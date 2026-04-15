// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import forestry.core.utils.Translator;
import forestry.api.storage.BackpackManager;
import java.awt.Color;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import forestry.api.storage.IBackpackDefinition;

public class BackpackDefinition implements IBackpackDefinition
{
    private final int primaryColor;
    private final int secondaryColor;
    private final Predicate<ItemStack> filter;
    
    public BackpackDefinition(final Color primaryColor, final Color secondaryColor) {
        this(primaryColor, secondaryColor, BackpackManager.backpackInterface.createBackpackFilter());
    }
    
    public BackpackDefinition(final Color primaryColor, final Color secondaryColor, final Predicate<ItemStack> filter) {
        this.primaryColor = primaryColor.getRGB();
        this.secondaryColor = secondaryColor.getRGB();
        this.filter = filter;
    }
    
    @Override
    public Predicate<ItemStack> getFilter() {
        return this.filter;
    }
    
    @Override
    public String getName(final ItemStack backpack) {
        final Item item = backpack.func_77973_b();
        String display = Translator.translateToLocal(item.func_77657_g(backpack) + ".name").trim();
        final NBTTagCompound tagCompound = backpack.func_77978_p();
        if (tagCompound != null && tagCompound.func_150297_b("display", 10)) {
            final NBTTagCompound nbt = tagCompound.func_74775_l("display");
            if (nbt.func_150297_b("Name", 8)) {
                display = nbt.func_74779_i("Name");
            }
        }
        return display;
    }
    
    @Override
    public int getPrimaryColour() {
        return this.primaryColor;
    }
    
    @Override
    public int getSecondaryColour() {
        return this.secondaryColor;
    }
}
