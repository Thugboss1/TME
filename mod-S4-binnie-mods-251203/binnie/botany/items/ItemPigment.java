// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import binnie.core.util.I18N;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.botany.api.genetics.EnumFlowerColor;
import forestry.api.core.IModelManager;
import binnie.botany.CreativeTabBotany;
import forestry.core.items.IColoredItem;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.Item;

public class ItemPigment extends Item implements IItemModelRegister, IColoredItem
{
    public ItemPigment() {
        this.func_77655_b("botany.pigment");
        this.func_77627_a(true);
        this.func_77637_a(CreativeTabBotany.INSTANCE);
        this.setRegistryName("pigment");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final EnumFlowerColor color : EnumFlowerColor.values()) {
            manager.registerItemModel(item, color.ordinal());
        }
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        final EnumFlowerColor color = EnumFlowerColor.get(stack.func_77952_i());
        return color.getFlowerColorAllele().getColor(false);
    }
    
    public String func_77653_i(final ItemStack stack) {
        final EnumFlowerColor color = EnumFlowerColor.get(stack.func_77952_i());
        return I18N.localise("item.botany.pigment.name", color.getFlowerColorAllele().getColorName());
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final EnumFlowerColor color : EnumFlowerColor.values()) {
                items.add((Object)new ItemStack((Item)this, 1, color.ordinal()));
            }
        }
    }
}
