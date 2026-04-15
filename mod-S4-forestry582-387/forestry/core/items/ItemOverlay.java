// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.core.config.Config;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;

public class ItemOverlay extends ItemForestry implements IColoredItem
{
    protected final IOverlayInfo[] overlays;
    
    public ItemOverlay(final CreativeTabs tab, final IOverlayInfo[] overlays) {
        this.func_77656_e(0);
        this.func_77627_a(true);
        this.func_77637_a(tab);
        this.overlays = overlays;
    }
    
    public boolean func_77645_m() {
        return false;
    }
    
    public boolean isRepairable() {
        return false;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < this.overlays.length; ++i) {
                if (Config.isDebug || !this.overlays[i].isSecret()) {
                    subItems.add((Object)new ItemStack((Item)this, 1, i));
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        for (int i = 0; i < this.overlays.length; ++i) {
            manager.registerItemModel(item, i);
        }
    }
    
    public String func_77667_c(final ItemStack stack) {
        if (stack.func_77952_i() < 0 || stack.func_77952_i() >= this.overlays.length) {
            return super.func_77667_c(stack);
        }
        return super.func_77667_c(stack) + "." + this.overlays[stack.func_77952_i()].getUid();
    }
    
    @Override
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        final int meta = stack.func_77960_j();
        if (meta < 0 || meta >= this.overlays.length) {
            return 16777215;
        }
        final IOverlayInfo overlayInfo = this.overlays[meta];
        if (tintIndex == 0 || overlayInfo.getSecondaryColor() == 0) {
            return overlayInfo.getPrimaryColor();
        }
        return overlayInfo.getSecondaryColor();
    }
    
    public interface IOverlayInfo
    {
        String getUid();
        
        int getPrimaryColor();
        
        int getSecondaryColor();
        
        boolean isSecret();
    }
}
