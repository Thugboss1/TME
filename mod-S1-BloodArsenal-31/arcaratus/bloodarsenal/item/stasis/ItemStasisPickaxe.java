// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.stasis;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import arcaratus.bloodarsenal.client.mesh.CustomMeshDefinitionActivatable;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;

public class ItemStasisPickaxe extends ItemStasisTool
{
    public ItemStasisPickaxe() {
        super("pickaxe", 1.0f);
    }
    
    public boolean func_150897_b(final IBlockState blockIn) {
        return (blockIn == Blocks.field_150343_Z) ? (this.field_77862_b.func_77996_d() == 3) : ((blockIn != Blocks.field_150484_ah && blockIn != Blocks.field_150482_ag) ? ((blockIn != Blocks.field_150412_bA && blockIn != Blocks.field_150475_bE) ? ((blockIn != Blocks.field_150340_R && blockIn != Blocks.field_150352_o) ? ((blockIn != Blocks.field_150339_S && blockIn != Blocks.field_150366_p) ? ((blockIn != Blocks.field_150368_y && blockIn != Blocks.field_150369_x) ? ((blockIn != Blocks.field_150450_ax && blockIn != Blocks.field_150439_ay) ? (blockIn.func_185904_a() == Material.field_151576_e || blockIn.func_185904_a() == Material.field_151573_f || blockIn.func_185904_a() == Material.field_151574_g) : (this.field_77862_b.func_77996_d() >= 2)) : (this.field_77862_b.func_77996_d() >= 1)) : (this.field_77862_b.func_77996_d() >= 1)) : (this.field_77862_b.func_77996_d() >= 2)) : (this.field_77862_b.func_77996_d() >= 2)) : (this.field_77862_b.func_77996_d() >= 2));
    }
    
    @Override
    public float func_150893_a(final ItemStack itemStack, final IBlockState state) {
        return (!this.getActivated(itemStack) || (state.func_185904_a() != Material.field_151573_f && state.func_185904_a() != Material.field_151574_g && state.func_185904_a() != Material.field_151576_e)) ? super.func_150893_a(itemStack, state) : this.field_77864_a;
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot equipmentSlot, final ItemStack itemStack) {
        final Multimap<String, AttributeModifier> multimap = super.getAttributeModifiers(equipmentSlot, itemStack);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemStasisPickaxe.field_111210_e, "Weapon modifier", 4.0, 0));
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemStasisPickaxe.field_185050_h, "Tool modifier", -2.6, 0));
        }
        return multimap;
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getMeshDefinition() {
        return (ItemMeshDefinition)new CustomMeshDefinitionActivatable("stasis_pickaxe");
    }
}
