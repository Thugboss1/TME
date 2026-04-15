// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.core.BotaniaCreativeTab;
import vazkii.botania.client.render.IModelRegister;
import net.minecraft.item.Item;

public abstract class ItemMod extends Item implements IModelRegister
{
    public ItemMod(final String name) {
        this.func_77637_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("botania", name));
        this.func_77655_b(name);
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item\\.", "item.botania:");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
}
