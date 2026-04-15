// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items.tools;

import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.item.Item;
import net.minecraft.item.ItemHoe;

public class ItemIEHoe extends ItemHoe
{
    private final String oreDict;
    
    public ItemIEHoe(final Item.ToolMaterial materialIn, final String name, final String oreDict) {
        super(materialIn);
        this.oreDict = oreDict;
        this.func_77655_b("immersiveengineering." + name);
        this.func_77637_a(ImmersiveEngineering.creativeTab);
        IEContent.registeredIEItems.add((Item)this);
    }
    
    public boolean func_82789_a(final ItemStack itemToRepair, final ItemStack stack) {
        return this.oreDict != null && Utils.compareToOreName(stack, this.oreDict);
    }
}
