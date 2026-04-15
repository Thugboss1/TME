// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.item;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import gnu.trove.procedure.TIntObjectProcedure;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import slimeknights.mantle.util.LocUtils;
import net.minecraft.item.Item;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import gnu.trove.map.hash.TIntObjectHashMap;

public class ItemMetaDynamic extends ItemTooltip
{
    private static int MAX;
    protected boolean[] availabilityMask;
    protected TIntObjectHashMap<String> names;
    
    public ItemMetaDynamic() {
        this.availabilityMask = new boolean[1];
        this.names = (TIntObjectHashMap<String>)new TIntObjectHashMap();
        this.func_77627_a(true);
    }
    
    public ItemStack addMeta(final int meta, final String name) {
        if (meta > ItemMetaDynamic.MAX) {
            throw new IllegalArgumentException(String.format("Metadata for %s too high, highest supported value is %d. Meta was %d", name, ItemMetaDynamic.MAX, meta));
        }
        if (this.isValid(meta)) {
            throw new IllegalArgumentException(String.format("Metadata for %s is already taken. Meta %d is %s", name, meta, this.names.get(meta)));
        }
        while (meta >= this.availabilityMask.length) {
            this.availabilityMask = Arrays.copyOf(this.availabilityMask, this.availabilityMask.length * 2);
        }
        this.setValid(meta);
        this.names.put(meta, (Object)name);
        return new ItemStack((Item)this, 1, meta);
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        final int meta = stack.func_77960_j();
        if (this.isValid(meta)) {
            return super.func_77667_c(stack) + "." + LocUtils.makeLocString((String)this.names.get(meta));
        }
        return super.func_77667_c(stack);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i <= this.availabilityMask.length; ++i) {
                if (this.isValid(i)) {
                    subItems.add((Object)new ItemStack((Item)this, 1, i));
                }
            }
        }
    }
    
    public int func_77647_b(final int damage) {
        final int meta = super.func_77647_b(damage);
        return this.isValid(meta) ? meta : 0;
    }
    
    protected void setValid(final int meta) {
        this.availabilityMask[meta] = true;
    }
    
    protected boolean isValid(final int meta) {
        return meta <= ItemMetaDynamic.MAX && meta < this.availabilityMask.length && this.availabilityMask[meta];
    }
    
    @SideOnly(Side.CLIENT)
    public void registerItemModels() {
        this.registerItemModels(this);
    }
    
    @SideOnly(Side.CLIENT)
    protected void registerItemModels(final Item item) {
        final String resourceId = Loader.instance().activeModContainer().getModId().toLowerCase();
        this.names.forEachEntry((TIntObjectProcedure)new TIntObjectProcedure<String>() {
            public boolean execute(final int meta, final String name) {
                ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation(item.getRegistryName(), name));
                return true;
            }
        });
    }
    
    static {
        ItemMetaDynamic.MAX = 131071;
    }
}
