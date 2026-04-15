// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.brew;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.api.brew.Brew;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.api.brew.IBrewContainer;
import vazkii.botania.common.item.ItemMod;

public class ItemVial extends ItemMod implements IBrewContainer
{
    public ItemVial() {
        this("vial");
    }
    
    public ItemVial(final String name) {
        super(name);
        this.func_77627_a(true);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 2; ++i) {
                list.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + stack.func_77952_i();
    }
    
    @Override
    public ItemStack getItemForBrew(final Brew brew, final ItemStack stack) {
        final ItemStack brewStack = new ItemStack((stack.func_77952_i() == 1) ? ModItems.brewFlask : ModItems.brewVial);
        ItemBrewBase.setBrew(brewStack, brew);
        return brewStack;
    }
    
    @Override
    public int getManaCost(final Brew brew, final ItemStack stack) {
        return brew.getManaCost() * (stack.func_77952_i() + 1);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("botania:vial", "inventory"));
        ModelLoader.setCustomModelResourceLocation((Item)this, 1, new ModelResourceLocation("botania:flask", "inventory"));
    }
}
