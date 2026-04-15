// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.tool;

import net.minecraft.item.EnumAction;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.item.Item;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import com.meteor.extrabotany.common.item.ItemMod;

public class ItemWalkingCane extends ItemMod
{
    public ItemWalkingCane() {
        super("walkingcane");
        this.func_77625_d(1);
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> attrib = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        final UUID uuid = new UUID((this.func_77658_a() + slot.toString()).hashCode(), 0L);
        if (slot == EntityEquipmentSlot.MAINHAND || slot == EntityEquipmentSlot.OFFHAND) {
            attrib.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(uuid, "walkingcane modifier ", 0.25, 1));
        }
        return attrib;
    }
    
    public void func_77615_a(final ItemStack stack, final World world, final EntityLivingBase player, final int timeLeft) {
        final int time = this.func_77626_a(stack) - timeLeft;
        if (ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)player, 40, true)) {
            if (player instanceof EntityPlayer) {
                ((EntityPlayer)player).func_71020_j(0.2f);
            }
            player.func_70031_b(true);
            float increase = 0.07f * time + 0.67f;
            if (increase > 0.9f) {
                increase = 0.9f;
            }
            player.field_70181_x += increase;
            ((EntityPlayer)player).func_184811_cZ().func_185145_a((Item)this, 120);
            float speed = 0.12f * time + 1.1f;
            if (speed > 1.825f) {
                speed = 1.825f;
            }
            player.field_70159_w = -MathHelper.func_76126_a(player.field_70177_z / 180.0f * 3.1415927f) * MathHelper.func_76134_b(player.field_70125_A / 180.0f * 3.1415927f) * speed;
            player.field_70179_y = MathHelper.func_76134_b(player.field_70177_z / 180.0f * 3.1415927f) * MathHelper.func_76134_b(player.field_70125_A / 180.0f * 3.1415927f) * speed;
        }
        super.func_77615_a(stack, world, player, timeLeft);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        final ItemStack itemStackIn = playerIn.func_184586_b(hand);
        playerIn.func_184598_c(hand);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.NONE;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 200;
    }
}
