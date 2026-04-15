// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.item.Item;

public class ItemBase extends Item
{
    public ItemBase() {
        this.func_77637_a((CreativeTabs)TinkerRegistry.tabGeneral);
    }
    
    @SideOnly(Side.CLIENT)
    public void initModel() {
        if (this.getRegistryName() != null) {
            ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
        }
    }
}
