// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.item;

import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.Map;
import net.minecraftforge.oredict.OreDictionary;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.FMLLog;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import java.util.HashMap;
import net.minecraft.item.Item;

public class ItemMultiType extends Item
{
    protected HashMap<Integer, String> names;
    private int nextVariant;
    private boolean hasRegistered;
    
    public ItemMultiType(final CreativeTabs tab, final String registryName) {
        this.names = new HashMap<Integer, String>();
        this.nextVariant = 0;
        this.hasRegistered = false;
        this.setRegistryName(registryName);
        this.func_77656_e(0);
        this.func_77627_a(true);
        this.func_77637_a(tab);
        this.setUnlocalizedName(new ResourceLocation(registryName).func_110623_a());
        this.func_77625_d(64);
    }
    
    public ItemMultiType setUnlocalizedName(final String unlocalizedName) {
        super.func_77655_b(unlocalizedName);
        return this;
    }
    
    @Nonnull
    public ItemStack registerItem(final int meta, final String name) {
        if (this.names.containsKey(meta)) {
            FMLLog.warning("[ItemMultiType.%s]: Variant %s with meta %s is already registered to %s with meta %s", new Object[] { this.getRegistryName(), name, meta, this.names.get(meta), meta });
        }
        this.names.put(meta, name);
        final ItemStack stack = new ItemStack((Item)this, 1, meta);
        this.incVariant();
        return stack;
    }
    
    @Nonnull
    public ItemStack registerOreDict(final int meta, final String name) {
        final ItemStack stack = this.registerItem(meta, name);
        OreDictionary.registerOre(name, stack);
        return stack;
    }
    
    @Nonnull
    public ItemStack registerItem(final String name) {
        return this.registerItem(this.nextVariant, name);
    }
    
    @Nonnull
    public ItemStack registerOreDict(final String name) {
        final ItemStack stack = this.registerItem(this.nextVariant, name);
        OreDictionary.registerOre(name, stack);
        return stack;
    }
    
    private void incVariant() {
        if (this.names.containsKey(this.nextVariant)) {
            ++this.nextVariant;
            while (this.names.containsKey(this.nextVariant)) {
                ++this.nextVariant;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        if (!this.hasRegistered) {
            for (final Map.Entry<Integer, String> entry : this.names.entrySet()) {
                final ModelResourceLocation location = new ModelResourceLocation(this.getRegistryName(), "type=" + entry.getValue().toLowerCase());
                ModelLoader.setCustomModelResourceLocation((Item)this, (int)entry.getKey(), location);
            }
            this.hasRegistered = true;
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (final Map.Entry<Integer, String> entry : this.names.entrySet()) {
                subItems.add((Object)new ItemStack((Item)this, 1, (int)entry.getKey()));
            }
        }
    }
    
    public String func_77667_c(final ItemStack stack) {
        final int meta = stack.func_77952_i();
        return this.func_77658_a() + "." + this.names.get(meta);
    }
}
