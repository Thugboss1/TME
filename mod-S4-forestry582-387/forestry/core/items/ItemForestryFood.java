// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import forestry.core.CreativeTabForestry;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.ItemFood;

public class ItemForestryFood extends ItemFood implements IItemModelRegister
{
    private boolean isDrink;
    
    public ItemForestryFood(final int heal) {
        this(heal, 0.6f);
    }
    
    public ItemForestryFood(final int heal, final float saturation) {
        super(heal, saturation, false);
        this.isDrink = false;
        this.func_77637_a(CreativeTabForestry.tabForestry);
    }
    
    public EnumAction func_77661_b(final ItemStack itemstack) {
        if (this.isDrink) {
            return EnumAction.DRINK;
        }
        return EnumAction.EAT;
    }
    
    public ItemForestryFood setIsDrink() {
        this.isDrink = true;
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0);
    }
}
