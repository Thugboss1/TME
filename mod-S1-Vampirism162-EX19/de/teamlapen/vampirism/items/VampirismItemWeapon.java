// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public class VampirismItemWeapon extends VampirismItem
{
    private final float attackDamage;
    private final Item.ToolMaterial material;
    private final float attackSpeed;
    
    public VampirismItemWeapon(final String regName, final Item.ToolMaterial material) {
        this(regName, material, 0.4f);
    }
    
    public VampirismItemWeapon(final String regName, final Item.ToolMaterial material, final float attackSpeedModifier) {
        this(regName, material, attackSpeedModifier, 3.0f + material.func_78000_c());
    }
    
    public VampirismItemWeapon(final String regName, final Item.ToolMaterial material, final float attackSpeedModifier, final float attackDamage) {
        super(regName);
        this.material = material;
        this.field_77777_bU = 1;
        this.func_77656_e(material.func_77997_a());
        this.attackDamage = attackDamage;
        this.attackSpeed = attackSpeedModifier;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        if (flagIn.func_194127_a()) {
            tooltip.add("ModDamage: " + this.getAttackDamage(stack));
            tooltip.add("ModSpeed: " + this.getAttackSpeed(stack));
        }
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot equipmentSlot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(equipmentSlot, stack);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(VampirismItemWeapon.field_111210_e, "Weapon modifier", (double)this.getAttackDamage(stack), 0));
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(VampirismItemWeapon.field_185050_h, "Weapon modifier", (double)(-(1.0f - this.getAttackSpeed(stack))), 1));
        }
        return multimap;
    }
    
    public boolean func_82789_a(final ItemStack toRepair, final ItemStack repair) {
        final ItemStack mat = this.material.getRepairItemStack();
        return (!mat.func_190926_b() && OreDictionary.itemMatches(mat, repair, false)) || super.func_82789_a(toRepair, repair);
    }
    
    public int func_77619_b() {
        return this.material.func_77995_e();
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        stack.func_77972_a(1, attacker);
        return true;
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public boolean func_179218_a(final ItemStack stack, final World worldIn, final IBlockState state, final BlockPos pos, final EntityLivingBase entityLiving) {
        if (state.func_185887_b(worldIn, pos) != 0.0) {
            stack.func_77972_a(2, entityLiving);
        }
        return true;
    }
    
    protected float getAttackDamage(final ItemStack stack) {
        return this.attackDamage;
    }
    
    protected float getAttackSpeed(final ItemStack stack) {
        return this.attackSpeed;
    }
}
