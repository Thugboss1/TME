// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.item;

import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.arl.util.TooltipHandler;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraftforge.registries.IForgeRegistryEntry;
import vazkii.arl.util.ProxyRegistry;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import java.util.List;
import vazkii.arl.interf.IVariantHolder;
import net.minecraft.item.Item;

public abstract class ItemMod extends Item implements IVariantHolder
{
    public static final List<IVariantHolder> variantHolders;
    private final String[] variants;
    private final String bareName;
    
    public ItemMod(final String name, String... variants) {
        this.func_77655_b(name);
        if (variants.length > 1) {
            this.func_77627_a(true);
        }
        if (variants.length == 0) {
            variants = new String[] { name };
        }
        this.bareName = name;
        this.variants = variants;
    }
    
    @Nonnull
    public Item func_77655_b(@Nonnull final String name) {
        super.func_77655_b(name);
        this.setRegistryName(new ResourceLocation(this.getPrefix() + name));
        ProxyRegistry.register((net.minecraftforge.registries.IForgeRegistryEntry<IForgeRegistryEntry>)this);
        return this;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack par1ItemStack) {
        final int dmg = par1ItemStack.func_77952_i();
        final String[] variants = this.getVariants();
        String name;
        if (dmg >= variants.length) {
            name = this.bareName;
        }
        else {
            name = variants[dmg];
        }
        return "item." + this.getPrefix() + name;
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < this.getVariants().length; ++i) {
                subItems.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    public String[] getVariants() {
        return this.variants;
    }
    
    @SideOnly(Side.CLIENT)
    public static void tooltipIfShift(final List<String> tooltip, final Runnable r) {
        TooltipHandler.tooltipIfShift(tooltip, r);
    }
    
    @SideOnly(Side.CLIENT)
    public static void addToTooltip(final List<String> tooltip, final String s, final Object... format) {
        TooltipHandler.addToTooltip(tooltip, s, format);
    }
    
    @SideOnly(Side.CLIENT)
    public static String local(final String s) {
        return TooltipHandler.local(s);
    }
    
    static {
        variantHolders = new ArrayList<IVariantHolder>();
    }
}
