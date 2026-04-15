// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools.quartz;

import appeng.util.Platform;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import appeng.core.features.AEFeature;
import net.minecraft.item.ItemAxe;

public class ToolQuartzAxe extends ItemAxe
{
    private final AEFeature type;
    
    public ToolQuartzAxe(final AEFeature type) {
        super(Item.ToolMaterial.IRON);
        this.type = type;
    }
    
    public boolean func_82789_a(final ItemStack a, final ItemStack b) {
        return Platform.canRepair(this.type, a, b);
    }
}
