// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.items;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import binnie.extrabees.items.types.IEBItemMiscProvider;

public class ItemMiscProduct extends ItemProduct<IEBItemMiscProvider>
{
    public ItemMiscProduct(final CreativeTabs tab, final IEBItemMiscProvider[] types) {
        super(types);
        this.func_77637_a(tab);
        this.setRegistryName("misc");
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final IEBItemMiscProvider provider = this.get(stack);
        provider.addInformation(tooltip);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        for (final IEBItemMiscProvider type : (IEBItemMiscProvider[])this.types) {
            ModelLoader.setCustomModelResourceLocation(item, type.ordinal(), new ModelResourceLocation("extrabees:misc/" + type.getModelPath(), "inventory"));
        }
    }
}
