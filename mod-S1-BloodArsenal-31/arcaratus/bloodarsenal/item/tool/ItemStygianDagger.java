// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.tool;

import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraft.item.Item;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.ItemSword;

public class ItemStygianDagger extends ItemSword implements IVariantProvider
{
    public ItemStygianDagger(final String name) {
        super(Item.ToolMaterial.GOLD);
        this.func_77655_b("bloodarsenal." + name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_77625_d(1);
        this.func_77656_e(3);
        this.func_77664_n();
    }
}
