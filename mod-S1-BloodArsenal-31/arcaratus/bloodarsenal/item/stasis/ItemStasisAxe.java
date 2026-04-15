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
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;

public class ItemStasisAxe extends ItemStasisTool
{
    public ItemStasisAxe() {
        super("axe", 3.0f);
    }
    
    @Override
    public float func_150893_a(final ItemStack itemStack, final IBlockState state) {
        return (!this.getActivated(itemStack) || (state.func_185904_a() != Material.field_151585_k && state.func_185904_a() != Material.field_151575_d && state.func_185904_a() != Material.field_151584_j)) ? super.func_150893_a(itemStack, state) : this.field_77864_a;
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot equipmentSlot, final ItemStack itemStack) {
        final Multimap<String, AttributeModifier> multimap = super.getAttributeModifiers(equipmentSlot, itemStack);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemStasisAxe.field_111210_e, "Weapon modifier", 9.0, 0));
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemStasisAxe.field_185050_h, "Tool modifier", -3.0, 0));
        }
        return multimap;
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getMeshDefinition() {
        return (ItemMeshDefinition)new CustomMeshDefinitionActivatable("stasis_axe");
    }
}
