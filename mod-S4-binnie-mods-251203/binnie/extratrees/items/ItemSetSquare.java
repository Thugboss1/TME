// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.items;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.creativetab.CreativeTabs;
import forestry.api.core.IItemModelRegister;
import binnie.design.api.IToolHammer;
import net.minecraft.item.Item;

public class ItemSetSquare extends Item implements IToolHammer, IItemModelRegister
{
    private final EnumSetSquareMode mode;
    
    public ItemSetSquare(final EnumSetSquareMode mode) {
        this.mode = mode;
        this.func_77637_a(CreativeTabs.field_78040_i);
        this.func_77655_b("setSquare" + mode);
        this.setRegistryName("setSquare" + mode);
        this.func_77625_d(1);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0, "setSquare" + this.mode.ordinal());
    }
    
    public String func_77653_i(final ItemStack i) {
        return "Set Square";
    }
    
    public boolean isActive(final ItemStack item) {
        return this.mode == EnumSetSquareMode.Rotate;
    }
    
    public void onHammerUsed(final ItemStack item, final EntityPlayer player) {
    }
    
    public enum EnumSetSquareMode
    {
        Rotate, 
        Edit, 
        Swap;
    }
}
