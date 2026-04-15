// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import forestry.core.utils.ItemTooltipUtil;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.creativetab.CreativeTabs;
import forestry.core.CreativeTabForestry;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.Item;

public class ItemForestry extends Item implements IItemModelRegister
{
    public ItemForestry() {
        this.func_77637_a(CreativeTabForestry.tabForestry);
    }
    
    public ItemForestry(final CreativeTabs creativeTab) {
        this.func_77637_a(creativeTab);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0);
    }
    
    public ItemStack getItemStack() {
        return new ItemStack((Item)this);
    }
    
    public ItemStack getItemStack(final int amount) {
        return new ItemStack((Item)this, amount);
    }
    
    public ItemStack getWildcard() {
        return new ItemStack((Item)this, 1, 32767);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        super.func_77624_a(stack, world, (List)tooltip, advanced);
        ItemTooltipUtil.addInformation(stack, world, tooltip, advanced);
    }
}
