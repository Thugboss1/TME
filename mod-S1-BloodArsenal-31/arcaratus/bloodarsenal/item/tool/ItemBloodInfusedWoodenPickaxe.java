// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.tool;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import arcaratus.bloodarsenal.registry.Constants;

public class ItemBloodInfusedWoodenPickaxe extends Wooden
{
    public ItemBloodInfusedWoodenPickaxe() {
        super("pickaxe", 1.3f, Constants.Item.PICKAXE_EFFECTIVE_ON);
    }
    
    public boolean func_150897_b(final IBlockState blockIn) {
        return (blockIn == Blocks.field_150343_Z) ? (this.field_77862_b.func_77996_d() == 3) : ((blockIn != Blocks.field_150484_ah && blockIn != Blocks.field_150482_ag) ? ((blockIn != Blocks.field_150412_bA && blockIn != Blocks.field_150475_bE) ? ((blockIn != Blocks.field_150340_R && blockIn != Blocks.field_150352_o) ? ((blockIn != Blocks.field_150339_S && blockIn != Blocks.field_150366_p) ? ((blockIn != Blocks.field_150368_y && blockIn != Blocks.field_150369_x) ? ((blockIn != Blocks.field_150450_ax && blockIn != Blocks.field_150439_ay) ? (blockIn.func_185904_a() == Material.field_151576_e || blockIn.func_185904_a() == Material.field_151573_f || blockIn.func_185904_a() == Material.field_151574_g) : (this.field_77862_b.func_77996_d() >= 2)) : (this.field_77862_b.func_77996_d() >= 1)) : (this.field_77862_b.func_77996_d() >= 1)) : (this.field_77862_b.func_77996_d() >= 2)) : (this.field_77862_b.func_77996_d() >= 2)) : (this.field_77862_b.func_77996_d() >= 2));
    }
    
    public float func_150893_a(final ItemStack stack, final IBlockState state) {
        return (state.func_185904_a() != Material.field_151573_f && state.func_185904_a() != Material.field_151574_g && state.func_185904_a() != Material.field_151576_e) ? super.func_150893_a(stack, state) : this.field_77864_a;
    }
    
    public Multimap<String, AttributeModifier> func_111205_h(final EntityEquipmentSlot equipmentSlot) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.func_111205_h(equipmentSlot);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemBloodInfusedWoodenPickaxe.field_111210_e, "Weapon modifier", 1.3, 0));
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemBloodInfusedWoodenPickaxe.field_185050_h, "Tool modifier", -3.0, 0));
        }
        return multimap;
    }
}
