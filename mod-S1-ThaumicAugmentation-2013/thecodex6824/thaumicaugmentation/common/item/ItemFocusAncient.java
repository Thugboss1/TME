// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import thaumcraft.common.config.ConfigItems;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.item.Item;
import thecodex6824.thaumicaugmentation.common.util.IModelProvider;
import thaumcraft.common.items.casters.ItemFocus;

public class ItemFocusAncient extends ItemFocus implements IModelProvider<Item>
{
    public ItemFocusAncient() {
        super("focus_ancient", 35);
        this.func_77655_b("thaumicaugmentation.focus_ancient");
        this.func_77637_a(TAItems.CREATIVE_TAB);
        ConfigItems.ITEM_VARIANT_HOLDERS.remove(this);
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ARCANE;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == TAItems.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            items.add((Object)new ItemStack((Item)this, 1, 0));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName().toString(), "inventory"));
    }
}
