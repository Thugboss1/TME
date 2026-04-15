// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.relic;

import com.meteor.extrabotany.common.lib.LibAdvancements;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.EnumAction;
import java.util.Iterator;
import net.minecraft.init.SoundEvents;
import net.minecraft.potion.PotionEffect;
import com.meteor.extrabotany.common.brew.ModBrew;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.world.World;
import vazkii.botania.common.entity.EntityManaBurst;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.entity.Entity;
import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.meteor.extrabotany.common.core.network.AbstractPacket;
import com.meteor.extrabotany.common.core.network.ExtraBotanyNetwork;
import com.meteor.extrabotany.common.core.network.PacketLeftClickCopy;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.ResourceLocation;
import com.meteor.extrabotany.api.item.IAdvancementRequired;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemBuddhistRelics extends ItemModRelic implements IManaUsingItem, IAdvancementRequired
{
    private static final String TAG_MODE = "mode";
    private static final int MODE = 5;
    private static final int MANA_PER_SECONDS = 4;
    
    public ItemBuddhistRelics() {
        super("buddhistrelics");
        this.func_185043_a(new ResourceLocation("extrabotany", "mode"), (stack, world, entity) -> (float)this.getMode(stack));
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> attrib = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        final UUID uuid = new UUID((this.func_77658_a() + slot).hashCode(), 0L);
        if (slot == EntityEquipmentSlot.MAINHAND) {
            attrib.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(uuid, "Weapon modifier", (this.getMode(stack) == 4) ? 15.0 : 0.0, 0));
            attrib.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemBuddhistRelics.field_185050_h, "Tool modifier", -2.6, 0));
            attrib.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(uuid, "Weapon modifier", (this.getMode(stack) == 4) ? 0.3 : 0.0, 1));
        }
        return attrib;
    }
    
    @SubscribeEvent
    public void leftClick(final PlayerInteractEvent.LeftClickEmpty evt) {
        if (!evt.getItemStack().func_190926_b() && evt.getItemStack().func_77973_b() == this) {
            ExtraBotanyNetwork.sendToServer(new PacketLeftClickCopy());
        }
    }
    
    @SubscribeEvent
    public void attackEntity(final AttackEntityEvent evt) {
        if (!evt.getEntityPlayer().field_70170_p.field_72995_K) {
            this.trySpawnBurst(evt.getEntityPlayer());
        }
    }
    
    public void trySpawnBurst(final EntityPlayer player) {
        if (!player.func_184614_ca().func_190926_b() && player.func_184614_ca().func_77973_b() == this && this.getMode(player.func_184614_ca()) == 4 && player.func_184825_o(0.0f) == 1.0f) {
            final EntityManaBurst burst = ItemExcaliber.getBurst(player, new ItemStack(ModItems.excaliber));
            player.field_70170_p.func_72838_d((Entity)burst);
            player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.terraBlade, SoundCategory.PLAYERS, 0.4f, 1.4f);
        }
    }
    
    @Override
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean selected) {
        if (!world.field_72995_K && entity instanceof EntityPlayer) {
            this.updateRelic(stack, (EntityPlayer)entity);
            if (!ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)entity, 4, true) && this.getMode(stack) != 0) {
                this.setMode(stack, 0);
            }
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final int range = 20;
        if (!player.func_70093_af()) {
            if (this.getMode(stack) > 0 && this.getMode(stack) < 4) {
                player.func_184598_c(hand);
                if (this.getMode(stack) == 2) {
                    return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
                }
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
            }
            else if (this.getMode(stack) == 5) {
                final ItemCamera camera = new ItemCamera();
                camera.func_77659_a(world, player, hand);
            }
        }
        else {
            this.switchMode(stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)player.func_184586_b(hand));
    }
    
    @Nonnull
    public ItemStack func_77654_b(@Nonnull final ItemStack stack, final World world, final EntityLivingBase player) {
        if (this.getMode(stack) == 2 && !world.field_72995_K) {
            for (final PotionEffect effect : ModBrew.oneforall.getPotionEffects(stack)) {
                final PotionEffect newEffect = new PotionEffect(effect.func_188419_a(), (int)(effect.func_76459_b() * 2.0f), effect.func_76458_c() + 1, true, true);
                if (effect.func_188419_a().func_76403_b()) {
                    effect.func_188419_a().func_180793_a((Entity)player, (Entity)player, player, newEffect.func_76458_c(), 1.0);
                }
                else {
                    player.func_70690_d(newEffect);
                }
            }
            if (world.field_73012_v.nextBoolean()) {
                world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187739_dZ, SoundCategory.PLAYERS, 1.0f, 1.0f);
            }
        }
        return stack;
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase living, final int count) {
        super.onUsingTick(stack, living, count);
        if (!(living instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)living;
        if (ManaItemHandler.requestManaExact(stack, player, 500, true) && this.getMode(stack) == 1 && count % 5 == 0) {
            player.func_71024_bL().func_75122_a(1, 1.0f);
        }
    }
    
    public void func_77615_a(final ItemStack stack, final World world, final EntityLivingBase entity, final int timeLeft) {
        if (!(entity instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)entity;
        if (this.getMode(stack) == 3) {
            final ItemFailnaught failnaught = new ItemFailnaught();
            failnaught.func_77615_a(stack, world, entity, timeLeft);
        }
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack stack) {
        if (this.getMode(stack) == 2) {
            return EnumAction.DRINK;
        }
        if (this.getMode(stack) == 1) {
            return EnumAction.EAT;
        }
        if (this.getMode(stack) == 3) {
            return EnumAction.BOW;
        }
        return EnumAction.NONE;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return (this.getMode(stack) == 2) ? 18 : 72000;
    }
    
    public void switchMode(final ItemStack stack) {
        if (this.getMode(stack) < 5) {
            this.setMode(stack, this.getMode(stack) + 1);
        }
        else {
            this.setMode(stack, 0);
        }
    }
    
    public int getMode(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "mode", 0);
    }
    
    public void setMode(final ItemStack stack, final int mode) {
        ItemNBTHelper.setInt(stack, "mode", mode);
    }
    
    public boolean usesMana(final ItemStack arg0) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77636_d(final ItemStack stack) {
        return true;
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return enchantment.field_77351_y == EnumEnchantmentType.WEAPON;
    }
    
    @Override
    public ResourceLocation getRequiredAdvancementId(final ItemStack stack) {
        return LibAdvancements.GAIA_DEFEAT_ID;
    }
}
