// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item.tool;

import net.minecraft.block.material.Material;
import java.util.Collection;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.Item;

public class ItemPickaxeCore extends ItemToolCore
{
    public ItemPickaxeCore(final Item.ToolMaterial toolMaterial) {
        super(2.0f, -2.8f, toolMaterial);
        this.addToolClass("pickaxe");
        this.field_150914_c.addAll((Collection)ItemPickaxe.field_150915_c);
        this.effectiveMaterials.add((Object)Material.field_151573_f);
        this.effectiveMaterials.add((Object)Material.field_151574_g);
        this.effectiveMaterials.add((Object)Material.field_151576_e);
        this.effectiveMaterials.add((Object)Material.field_151588_w);
        this.effectiveMaterials.add((Object)Material.field_151598_x);
        this.effectiveMaterials.add((Object)Material.field_151592_s);
        this.effectiveMaterials.add((Object)Material.field_151591_t);
    }
}
