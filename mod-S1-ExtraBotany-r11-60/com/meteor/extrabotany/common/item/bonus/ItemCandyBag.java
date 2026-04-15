// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.bonus;

import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nonnull;
import com.meteor.extrabotany.client.ClientProxy;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.api.item.WeightCategory;
import java.util.List;

public class ItemCandyBag extends ItemBonusBase
{
    public static List<WeightCategory> category;
    
    public ItemCandyBag() {
        super("candybag");
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public String func_77667_c(final ItemStack stack) {
        String name = super.func_77667_c(stack);
        if (ClientProxy.christmas) {
            name = name.replaceAll("candybag", "candybagchris");
        }
        return name;
    }
    
    @Override
    public List<WeightCategory> getWeightCategory(final ItemStack stack) {
        return ItemCandyBag.category;
    }
    
    static {
        ItemCandyBag.category = new ArrayList<WeightCategory>();
    }
}
