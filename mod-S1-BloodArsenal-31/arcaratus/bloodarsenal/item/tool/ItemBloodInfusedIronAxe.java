// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.tool;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.registry.Constants;

public class ItemBloodInfusedIronAxe extends Iron
{
    public ItemBloodInfusedIronAxe() {
        super("axe", 4.6f, Constants.Item.AXE_EFFECTIVE_ON);
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        return (state.func_185904_a() != Material.field_151585_k && state.func_185904_a() != Material.field_151575_d && state.func_185904_a() != Material.field_151584_j) ? super.func_150893_a(stack, state) : this.field_77864_a;
    }
    
    public Multimap<String, AttributeModifier> func_111205_h(final EntityEquipmentSlot equipmentSlot) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.func_111205_h(equipmentSlot);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemBloodInfusedIronAxe.field_111210_e, "Weapon modifier", 4.2, 0));
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemBloodInfusedIronAxe.field_185050_h, "Tool modifier", -4.2, 0));
        }
        return multimap;
    }
}
