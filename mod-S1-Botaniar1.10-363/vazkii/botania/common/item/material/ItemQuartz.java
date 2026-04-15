// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.material;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.item.Item;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.api.recipe.IElvenItem;
import vazkii.botania.common.item.ItemMod;

public class ItemQuartz extends ItemMod implements IElvenItem
{
    private static final int SUBTYPES = 7;
    
    public ItemQuartz() {
        super("quartz");
        this.func_77627_a(true);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (int i = ConfigHandler.darkQuartzEnabled ? 0 : 1; i < 7; ++i) {
                list.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return this.getUnlocalizedNameLazy(stack) + stack.func_77952_i();
    }
    
    private String getUnlocalizedNameLazy(final ItemStack par1ItemStack) {
        return super.func_77667_c(par1ItemStack);
    }
    
    @Override
    public boolean isElvenItem(final ItemStack stack) {
        return stack.func_77952_i() == 5;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAppendMeta(this, 7, "quartz");
    }
}
