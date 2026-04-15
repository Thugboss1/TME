// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.monster.EntityEnderman;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.item.equipment.tool.manasteel.ItemManasteelSword;

public class ItemEnderDagger extends ItemManasteelSword
{
    public ItemEnderDagger() {
        super(BotaniaAPI.manasteelToolMaterial, "enderDagger");
        this.func_77656_e(69);
        this.setNoRepair();
    }
    
    @Override
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, @Nonnull final EntityLivingBase attacker) {
        if (!target.field_70170_p.field_72995_K && target instanceof EntityEnderman && attacker instanceof EntityPlayer) {
            target.func_70097_a(DamageSource.func_76365_a((EntityPlayer)attacker), 20.0f);
        }
        stack.func_77972_a(1, attacker);
        return true;
    }
    
    @Override
    public void func_77663_a(final ItemStack stack, final World world, final Entity player, final int par4, final boolean par5) {
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return false;
    }
    
    @Nonnull
    public Multimap<String, AttributeModifier> func_111205_h(final EntityEquipmentSlot equipmentSlot) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.func_111205_h(equipmentSlot);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemEnderDagger.field_185050_h, "Weapon modifier", -1.25, 0));
        }
        return multimap;
    }
}
