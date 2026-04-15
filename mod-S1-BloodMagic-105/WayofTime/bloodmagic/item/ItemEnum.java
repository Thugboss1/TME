// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.item.Item;
import WayofTime.bloodmagic.item.types.ISubItem;

public class ItemEnum<T extends Enum<T> & ISubItem> extends Item
{
    protected final T[] types;
    
    public ItemEnum(final Class<T> enumClass, final String baseName) {
        this.types = enumClass.getEnumConstants();
        this.func_77655_b("bloodmagic." + baseName);
        this.func_77627_a(this.types.length > 1);
        this.func_77637_a(BloodMagic.TAB_BM);
    }
    
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + "." + this.getItemType(stack).getInternalName();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (!this.func_194125_a(tab)) {
            return;
        }
        for (final T type : this.types) {
            subItems.add((Object)new ItemStack((Item)this, 1, type.ordinal()));
        }
    }
    
    public T getItemType(final ItemStack stack) {
        return this.types[MathHelper.func_76125_a(stack.func_77952_i(), 0, this.types.length - 1)];
    }
    
    public static class Variant<T extends Enum<T> & ISubItem> extends ItemEnum<T> implements IVariantProvider
    {
        public Variant(final Class<T> enumClass, final String baseName) {
            super(enumClass, baseName);
        }
        
        @Override
        public void gatherVariants(final Int2ObjectMap<String> variants) {
            for (int i = 0; i < this.types.length; ++i) {
                variants.put(i, (Object)("type=" + ((T)this.types[i]).getInternalName()));
            }
        }
    }
}
