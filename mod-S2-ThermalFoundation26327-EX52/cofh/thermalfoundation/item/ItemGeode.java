// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item;

import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.item.ItemStack;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemGeode extends ItemMulti implements IInitializer
{
    public static ItemStack geode;
    
    public ItemGeode() {
        super("thermalfoundation");
        this.func_77655_b("geode");
        this.func_77637_a(ThermalFoundation.tabItems);
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("geode"));
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        ItemGeode.geode = this.addItem(0, "geode");
        return true;
    }
    
    public boolean initialize() {
        return true;
    }
}
