// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.relic;

import com.meteor.extrabotany.common.lib.LibAdvancements;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.EnumAction;
import net.minecraft.potion.PotionEffect;
import com.meteor.extrabotany.common.brew.ModPotions;
import com.meteor.extrabotany.common.core.handler.ModSounds;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.item.Item;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import com.meteor.extrabotany.common.entity.EntitySubspace;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.meteor.extrabotany.common.core.network.AbstractPacket;
import com.meteor.extrabotany.common.core.network.ExtraBotanyNetwork;
import com.meteor.extrabotany.common.core.network.PacketLeftClickSpear;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemSpearSubspace extends ItemModRelic implements IManaUsingItem
{
    public ItemSpearSubspace() {
        super("spearsubspace");
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> attrib = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        final UUID uuid = new UUID((this.func_77658_a() + slot).hashCode(), 0L);
        if (slot == EntityEquipmentSlot.MAINHAND) {
            attrib.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(uuid, "spear modifier ", 8.0, 0));
            attrib.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemSpearSubspace.field_185050_h, "Tool modifier", -1.6, 0));
            attrib.put((Object)EntityPlayer.REACH_DISTANCE.func_111108_a(), (Object)new AttributeModifier(uuid, "Weapon modifier", 2.0, 0));
        }
        return attrib;
    }
    
    @SubscribeEvent
    public void leftClick(final PlayerInteractEvent.LeftClickEmpty evt) {
        if (!evt.getItemStack().func_190926_b() && evt.getItemStack().func_77973_b() == this) {
            ExtraBotanyNetwork.sendToServer(new PacketLeftClickSpear());
        }
    }
    
    @SubscribeEvent
    public void attackEntity(final AttackEntityEvent evt) {
        if (!evt.getEntityPlayer().field_70170_p.field_72995_K) {
            this.trySpawnSpear(evt.getEntityPlayer());
        }
    }
    
    public void trySpawnSpear(final EntityPlayer player) {
        if (!player.func_184614_ca().func_190926_b() && player.func_184614_ca().func_77973_b() == this && player.func_184825_o(0.0f) == 1.0f && ManaItemHandler.requestManaExact(player.func_184614_ca(), player, 600, true)) {
            final World world = player.func_130014_f_();
            final EntitySubspace sub = new EntitySubspace(world, (EntityLivingBase)player);
            sub.setLiveTicks(24);
            sub.setDelay(5);
            sub.field_70165_t = player.field_70165_t;
            sub.field_70163_u = player.field_70163_u + 2.5 + world.field_73012_v.nextFloat() * 0.2f;
            sub.field_70161_v = player.field_70161_v;
            sub.field_70177_z = player.field_70177_z;
            sub.setRotation(MathHelper.func_76142_g(-player.field_70177_z + 180.0f));
            sub.setType(1);
            sub.setSize(0.4f + world.field_73012_v.nextFloat() * 0.15f);
            if (!world.field_72995_K) {
                world.func_72838_d((Entity)sub);
            }
        }
    }
    
    @Override
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean selected) {
        if (!world.field_72995_K && entity instanceof EntityPlayer) {
            this.updateRelic(stack, (EntityPlayer)entity);
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(@Nonnull final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public void func_77615_a(final ItemStack stack, final World world, final EntityLivingBase player, final int timeLeft) {
        if (this.isRightPlayer((EntityPlayer)player, stack)) {
            if (ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)player, 10000, true)) {
                ((EntityPlayer)player).func_184811_cZ().func_185145_a((Item)this, 600);
            }
            else {
                ((EntityPlayer)player).func_184811_cZ().func_185145_a((Item)this, 1200);
            }
            player.func_70031_b(true);
            player.func_70637_d(true);
            player.field_70181_x += 1.5;
            if (!world.field_72995_K) {
                for (int i = 0; i < 24; ++i) {
                    Vector3 look = new Vector3(player.func_70040_Z()).multiply(1.0, 0.0, 1.0);
                    final double playerRot = Math.toRadians(player.field_70177_z + 90.0f);
                    if (look.x == 0.0 && look.z == 0.0) {
                        look = new Vector3(Math.cos(playerRot), 0.0, Math.sin(playerRot));
                    }
                    look = look.normalize().multiply(-2.0);
                    final int div = i / 8;
                    final int mod = i % 8;
                    final Vector3 pl = look.add(Vector3.fromEntityCenter((Entity)player)).add(0.0, 1.6, div * 0.1);
                    final Vector3 axis = look.normalize().crossProduct(new Vector3(-1.0, 0.0, -1.0)).normalize();
                    final double rot = mod * 3.141592653589793 / 7.0 - 1.5707963267948966;
                    Vector3 axis2 = axis.multiply(div * 3.5 + 5.0).rotate(rot, look);
                    if (axis2.y < 0.0) {
                        axis2 = axis2.multiply(1.0, -1.0, 1.0);
                    }
                    final Vector3 end = pl.add(axis2);
                    final EntitySubspace sub = new EntitySubspace(world, player);
                    sub.setLiveTicks(120);
                    sub.setDelay(15 + world.field_73012_v.nextInt(12));
                    sub.field_70165_t = end.x;
                    sub.field_70163_u = end.y - 0.5 + world.field_73012_v.nextFloat();
                    sub.field_70161_v = end.z;
                    sub.field_70177_z = player.field_70177_z;
                    sub.setRotation(MathHelper.func_76142_g(-player.field_70177_z + 180.0f));
                    sub.setInterval(10 + world.field_73012_v.nextInt(10));
                    sub.setSize(1.0f + world.field_73012_v.nextFloat());
                    sub.setType(0);
                    world.func_72838_d((Entity)sub);
                    if (i == 1) {
                        sub.func_184185_a(ModSounds.spearsubspace, 1.6f, 1.0f);
                    }
                }
            }
            player.func_70690_d(new PotionEffect(ModPotions.eternity, 120, 0));
        }
        super.func_77615_a(stack, world, player, timeLeft);
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.NONE;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 200;
    }
    
    public boolean usesMana(final ItemStack arg0) {
        return true;
    }
    
    @Override
    public ResourceLocation getRequiredAdvancementId(final ItemStack stack) {
        return LibAdvancements.HERRSCHER_DEFEAT_ID;
    }
}
