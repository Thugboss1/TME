// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item.prefab;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.util.IModelProvider;
import net.minecraft.item.Item;

public class ItemTABase extends Item implements IModelProvider<Item>
{
    protected String[] subItemNames;
    
    public ItemTABase(final String... subItems) {
        this.func_77627_a(subItems.length > 0);
        this.subItemNames = subItems;
    }
    
    public String func_77667_c(final ItemStack stack) {
        if (this.subItemNames.length > 0 && stack.func_77960_j() < this.subItemNames.length) {
            return super.func_77658_a() + "." + this.subItemNames[stack.func_77960_j()];
        }
        return super.func_77658_a();
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == TAItems.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            if (this.subItemNames.length > 0) {
                for (int i = 0; i < this.subItemNames.length; ++i) {
                    items.add((Object)new ItemStack((Item)this, 1, i));
                }
            }
            else {
                super.func_150895_a(tab, (NonNullList)items);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        if (this.subItemNames.length > 0) {
            for (int i = 0; i < this.subItemNames.length; ++i) {
                ModelLoader.setCustomModelResourceLocation((Item)this, i, new ModelResourceLocation(this.getRegistryName() + "_" + this.subItemNames[i], "inventory"));
            }
        }
        else {
            ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName().toString(), "inventory"));
        }
    }
}
