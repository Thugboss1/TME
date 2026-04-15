// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.items;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.util.I18N;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.creativetab.CreativeTabs;
import forestry.api.core.IItemModelRegister;
import binnie.design.api.IToolHammer;
import net.minecraft.item.Item;

public class ItemHammer extends Item implements IToolHammer, IItemModelRegister
{
    private final boolean isDurableHammer;
    
    public ItemHammer(final boolean durable) {
        this.isDurableHammer = durable;
        this.func_77637_a(CreativeTabs.field_78040_i);
        this.func_77625_d(1);
        this.func_77656_e(durable ? 1562 : 251);
        final String name = durable ? "durable_hammer" : "hammer";
        this.func_77655_b(name);
        this.setRegistryName(name);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0, this.isDurableHammer ? "durable_hammer" : "carpentry_hammer");
    }
    
    public String func_77653_i(final ItemStack itemStack) {
        return I18N.localise("extratrees.item.hammer." + (this.isDurableHammer ? "master.name" : "name"));
    }
    
    public boolean isActive(final ItemStack itemStack) {
        return true;
    }
    
    public void onHammerUsed(final ItemStack itemStack, final EntityPlayer player) {
        itemStack.func_77972_a(1, (EntityLivingBase)player);
    }
}
