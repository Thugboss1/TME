// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.bonus;

import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.api.item.WeightCategory;
import java.util.List;

public class ItemRewardBag943 extends ItemBonusBase
{
    public static List<WeightCategory> categorysE;
    
    public ItemRewardBag943() {
        super("rewardbag943");
    }
    
    @Override
    public List<WeightCategory> getWeightCategory(final ItemStack stack) {
        return ItemRewardBag943.categorysE;
    }
    
    static {
        ItemRewardBag943.categorysE = new ArrayList<WeightCategory>();
    }
}
