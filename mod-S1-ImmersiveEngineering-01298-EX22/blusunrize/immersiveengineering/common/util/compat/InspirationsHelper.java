// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import java.util.Iterator;
import blusunrize.immersiveengineering.api.crafting.BottlingMachineRecipe;
import net.minecraft.potion.PotionUtils;
import net.minecraft.init.Items;
import blusunrize.immersiveengineering.common.crafting.MixerPotionHelper;
import net.minecraft.potion.PotionType;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;

public class InspirationsHelper extends IECompatModule
{
    @GameRegistry.ObjectHolder("inspirations:materials")
    public static final Item ITEM_MATERIAL;
    
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
        if (InspirationsHelper.ITEM_MATERIAL != null) {
            final CreativeTabs[] tabs = InspirationsHelper.ITEM_MATERIAL.getCreativeTabs();
            if (tabs.length > 2 && tabs[2] == CreativeTabs.field_78038_k) {
                final ItemStack splashBottle = new ItemStack(InspirationsHelper.ITEM_MATERIAL, 1, 2);
                final ItemStack lingeringBottle = new ItemStack(InspirationsHelper.ITEM_MATERIAL, 1, 3);
                for (final PotionType potionType : PotionType.field_185176_a) {
                    if (!MixerPotionHelper.BLACKLIST.contains(potionType.getRegistryName().toString())) {
                        BottlingMachineRecipe.addRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_185155_bH), potionType), splashBottle, MixerPotionHelper.getFluidStackForType(potionType, 250));
                        BottlingMachineRecipe.addRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_185156_bI), potionType), lingeringBottle, MixerPotionHelper.getFluidStackForType(potionType, 250));
                    }
                }
            }
        }
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
    }
    
    static {
        ITEM_MATERIAL = null;
    }
}
