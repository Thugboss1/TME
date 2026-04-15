// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.material;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.api.recipe.IFlowerComponent;
import vazkii.botania.common.item.ItemMod;

public class ItemRune extends ItemMod implements IFlowerComponent
{
    public ItemRune() {
        super("rune");
        this.func_77627_a(true);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 16; ++i) {
                stacks.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return this.getUnlocalizedNameLazy(stack) + stack.func_77952_i();
    }
    
    String getUnlocalizedNameLazy(final ItemStack stack) {
        return super.func_77667_c(stack);
    }
    
    @Override
    public int getParticleColor(final ItemStack stack) {
        return 11053224;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        final String[] runeNames = { "water", "fire", "earth", "air", "spring", "summer", "autumn", "winter", "mana", "lust", "gluttony", "greed", "sloth", "wrath", "envy", "pride" };
        ModelHandler.registerItemMetas(this, runeNames.length, i -> "rune_" + runeNames[i]);
    }
}
