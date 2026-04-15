// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.item;

import thelm.packagedauto.PackagedAuto;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import thelm.packagedauto.client.IModelRegister;
import net.minecraft.item.Item;

public class ItemMisc extends Item implements IModelRegister
{
    public final ModelResourceLocation modelLocation;
    public static final ItemMisc PACKAGE_COMPONENT;
    public static final ItemMisc ME_PACKAGE_COMPONENT;
    
    protected ItemMisc(final String registryName, final String unlocalizedName, final String modelLocation, final CreativeTabs creativeTab) {
        this.setRegistryName(registryName);
        this.func_77655_b(unlocalizedName);
        this.modelLocation = new ModelResourceLocation(modelLocation);
        this.func_77637_a(creativeTab);
    }
    
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, this.modelLocation);
    }
    
    static {
        PACKAGE_COMPONENT = new ItemMisc("packagedauto:package_component", "packagedauto.package_component", "packagedauto:package_component#inventory", PackagedAuto.CREATIVE_TAB);
        ME_PACKAGE_COMPONENT = new ItemMisc("packagedauto:me_package_component", "packagedauto.me_package_component", "packagedauto:me_package_component#inventory", PackagedAuto.CREATIVE_TAB);
    }
}
