// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item.addon;

import com.buuz135.industrial.utils.RecipeUtils;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;

public class RangeAddonItem extends CustomAddon
{
    public RangeAddonItem() {
        super("range_addon");
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    public boolean canBeAddedTo(final SidedTileEntity machine) {
        return !machine.getAddons().contains(this) && machine instanceof WorkingAreaElectricMachine && ((WorkingAreaElectricMachine)machine).canAcceptRangeUpgrades();
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 12; ++i) {
                items.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    public void registerRenderer() {
        for (int i = 0; i < 12; ++i) {
            ModelLoader.setCustomModelResourceLocation((Item)this, i, new ModelResourceLocation(this.getRegistryName().toString() + i, "inventory"));
        }
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        tooltip.add("Range: +" + (stack.func_77960_j() + 1));
    }
    
    @Override
    public void createRecipe() {
        final Object[] items = { new ItemStack(Blocks.field_150347_e), new ItemStack(Items.field_151100_aR, 1, 4), "ingotIron", "TIER3", "TIER4", "TIER5", "TIER6", "ingotGold", new ItemStack(Items.field_151128_bU), new ItemStack(Items.field_151045_i), "TIER10", new ItemStack(Items.field_151166_bC) };
        for (int i = 0; i < 12; ++i) {
            RecipeUtils.addShapedRecipe(new ItemStack((Item)this, 1, i), "ipi", "igi", "ipi", 'i', items[i], 'p', ItemRegistry.plastic, 'g', "paneGlass");
        }
    }
}
