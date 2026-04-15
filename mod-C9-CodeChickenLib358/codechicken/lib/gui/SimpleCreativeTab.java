// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.gui;

import javax.annotation.Nonnull;
import codechicken.lib.internal.CCLLog;
import org.apache.logging.log4j.Level;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import java.util.function.Supplier;
import net.minecraft.creativetab.CreativeTabs;

public class SimpleCreativeTab extends CreativeTabs
{
    private static final boolean IGNORE_INVALID;
    private Supplier<ItemStack> stackSupplier;
    
    @Deprecated
    public SimpleCreativeTab(final String tabLabel, final String tabIcon) {
        this(tabLabel, tabIcon, 0);
    }
    
    @Deprecated
    public SimpleCreativeTab(final String tabLabel, final String name, final int meta) {
        this(tabLabel, () -> {
            ItemStack stack = new ItemStack(Items.field_151137_ax);
            final ResourceLocation location = new ResourceLocation(name);
            final Item item = (Item)ForgeRegistries.ITEMS.getValue(location);
            if (item == null) {
                final String error = String.format("Error creating SimpleCreativeTab with name %s, unable to find \"%s\" in the Item Registry. Please ensure the name of the item is correct.", tabLabel, name);
                if (SimpleCreativeTab.IGNORE_INVALID) {
                    CCLLog.big(Level.WARN, error, new Object[0]);
                }
                else {
                    throw new IllegalArgumentException(error);
                }
            }
            else {
                stack = new ItemStack(item, 1, meta);
            }
            return stack;
        });
    }
    
    public SimpleCreativeTab(final String label, final Supplier<ItemStack> stackSupplier) {
        super(label);
        this.stackSupplier = stackSupplier;
    }
    
    @Nonnull
    public ItemStack func_78016_d() {
        return this.stackSupplier.get();
    }
    
    static {
        IGNORE_INVALID = System.getProperty("ccl.ignoreInvalidTabItem", "false").equalsIgnoreCase("true");
    }
}
