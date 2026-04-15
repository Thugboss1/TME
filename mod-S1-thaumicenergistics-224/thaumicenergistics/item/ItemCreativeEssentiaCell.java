// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import appeng.api.config.FuzzyMode;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import thaumicenergistics.client.render.IThEModel;
import appeng.api.storage.ICellWorkbenchItem;

public class ItemCreativeEssentiaCell extends ItemBase implements ICellWorkbenchItem, IThEModel
{
    public ItemCreativeEssentiaCell() {
        super("essentia_cell_creative");
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add("Contains all types of essentia");
    }
    
    public boolean isEditable(final ItemStack itemStack) {
        return false;
    }
    
    public IItemHandler getUpgradesInventory(final ItemStack itemStack) {
        return null;
    }
    
    public IItemHandler getConfigInventory(final ItemStack itemStack) {
        return null;
    }
    
    public FuzzyMode getFuzzyMode(final ItemStack itemStack) {
        return null;
    }
    
    public void setFuzzyMode(final ItemStack itemStack, final FuzzyMode fuzzyMode) {
    }
    
    @SideOnly(Side.CLIENT)
    public void initModel() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation("thaumicenergistics:cell/essentia_cell_creative", "inventory"));
    }
}
