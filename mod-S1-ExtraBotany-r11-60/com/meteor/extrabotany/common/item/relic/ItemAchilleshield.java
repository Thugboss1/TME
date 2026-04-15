// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.relic;

import com.meteor.extrabotany.common.lib.LibAdvancements;
import net.minecraft.item.EnumRarity;
import vazkii.botania.common.item.relic.ItemRelic;
import vazkii.botania.common.advancements.RelicBindTrigger;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import java.util.Iterator;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.IProjectile;
import net.minecraft.util.EntityDamageSourceIndirect;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import com.prototype.eventhelper.region.Events;
import net.minecraft.util.math.Vec3d;
import com.meteor.extrabotany.common.entity.EntityItemUnbreakable;
import net.minecraft.entity.Entity;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import vazkii.botania.common.item.equipment.tool.ItemThunderSword;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.BotaniaAPI;
import com.meteor.extrabotany.api.item.IAdvancementRequired;
import vazkii.botania.api.item.IPixieSpawner;
import vazkii.botania.api.item.IRelic;
import com.meteor.extrabotany.common.item.equipment.shield.ItemManasteelShield;

public class ItemAchilleshield extends ItemManasteelShield implements IRelic, IPixieSpawner, IAdvancementRequired
{
    private static final String TAG_SOULBIND_UUID = "soulbindUUID";
    private static final String TAG_LIGHTNING_SEED = "lightningSeed";
    private static final String TAG_MODE = "mode";
    
    public ItemAchilleshield() {
        super(BotaniaAPI.terrasteelToolMaterial, "achilleshield");
        this.func_185043_a(new ResourceLocation("release"), (IItemPropertyGetter)new IItemPropertyGetter() {
            @SideOnly(Side.CLIENT)
            public float func_185085_a(final ItemStack stack, @Nullable final World worldIn, @Nullable final EntityLivingBase entityIn) {
                return (entityIn != null && ItemAchilleshield.this.isReleased(stack)) ? 1.0f : 0.0f;
            }
        });
    }
    
    private static void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
    
    public static DamageSource damageSource() {
        return new DamageSource("botania-relic");
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        if (playerIn.func_70093_af() && playerIn.func_110139_bj() >= 12.0f) {
            this.setReleased(playerIn.func_184586_b(hand), !this.isReleased(playerIn.func_184586_b(hand)));
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)playerIn.func_184586_b(hand));
        }
        if (!this.isReleased(playerIn.func_184586_b(hand))) {
            playerIn.func_184598_c(hand);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)playerIn.func_184586_b(hand));
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase entity, @Nonnull final EntityLivingBase attacker) {
        final ItemThunderSword sword = new ItemThunderSword();
        if (this.isReleased(stack)) {
            sword.func_77644_a(stack, entity, attacker);
        }
        else {
            attacker.func_110149_m(Math.min(20.0f, attacker.func_110139_bj() + 2.0f));
        }
        return super.func_77644_a(stack, entity, attacker);
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> attrib = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        final UUID uuid = new UUID((this.func_77658_a() + slot).hashCode(), 0L);
        if (slot == EntityEquipmentSlot.MAINHAND) {
            attrib.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(uuid, "Weapon modifier", this.isReleased(stack) ? 15.0 : 6.0, 0));
            attrib.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemAchilleshield.field_185050_h, "Tool modifier", -2.6, 0));
            attrib.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(uuid, "Tool modifier", this.isReleased(stack) ? 0.4000000059604645 : 0.0, 1));
        }
        return attrib;
    }
    
    public boolean isReleased(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "mode", false);
    }
    
    public void setReleased(final ItemStack stack, final boolean mode) {
        ItemNBTHelper.setBoolean(stack, "mode", mode);
    }
    
    @Nullable
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return (Entity)new EntityItemUnbreakable(world, location.field_70165_t, location.field_70163_u, location.field_70161_v, itemstack);
    }
    
    public void onEnemyRammed(final ItemStack stack, final EntityLivingBase user, final EntityLivingBase enemy, final Vec3d rammingDir) {
        if (user instanceof EntityPlayer) {
            if (!user.field_70170_p.field_72995_K && Events.cantAttack((EntityPlayer)user, (Entity)enemy, false)) {
                return;
            }
            final int knockback = EnchantmentHelper.func_77506_a(Enchantments.field_180313_o, stack);
            final int power = EnchantmentHelper.func_77506_a(Enchantments.field_185302_k, stack);
            enemy.func_70653_a((Entity)user, 1.5f * (1 + knockback), -rammingDir.field_72450_a, -rammingDir.field_72449_c);
            enemy.func_70097_a(DamageSource.field_76376_m, 13.0f + 1.5f * power);
        }
    }
    
    public void onAttackBlocked(final ItemStack stack, final EntityLivingBase attacked, final float damage, final DamageSource source) {
        if (source.func_76364_f() != null && attacked instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)attacked;
            if (ManaItemHandler.requestManaExactForTool(stack, player, 500, true)) {
                source.func_76364_f().func_70097_a(DamageSource.field_76377_j, damage);
            }
        }
        if (source instanceof EntityDamageSourceIndirect) {
            final EntityDamageSourceIndirect indirectSource = (EntityDamageSourceIndirect)source;
            if (indirectSource.func_76364_f() != null && indirectSource.func_76346_g() != null && indirectSource.func_76364_f() instanceof IProjectile) {
                final Vec3d dir = indirectSource.func_76364_f().func_174824_e(1.0f).func_178788_d(indirectSource.func_76346_g().func_174824_e(1.0f)).func_72432_b();
                ((IProjectile)indirectSource.func_76364_f()).func_70186_c(dir.field_72450_a, dir.field_72448_b, dir.field_72449_c, 15.0f, 2.0f);
                if (indirectSource.func_76364_f() instanceof EntityArrow) {
                    ((EntityArrow)indirectSource.func_76364_f()).field_70250_c = (Entity)attacked;
                }
            }
        }
        super.onAttackBlocked(stack, attacked, damage, source);
    }
    
    @Override
    public int getRepairSpeed() {
        return 5;
    }
    
    public float getAttackerKnockbackMultiplier(final ItemStack stack, final EntityLivingBase attacked, final float damage, final DamageSource source) {
        return 1.75f;
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase player, final int count) {
        super.onUsingTick(stack, player, count);
        if (this.isReleased(stack)) {
            player.func_184597_cx();
        }
        if ((player.field_70159_w > 0.0 || player.field_70179_y > 0.0) && player.func_184587_cr()) {
            final Vec3d moveDir = new Vec3d(player.field_70159_w, player.field_70181_x, player.field_70179_y).func_72432_b();
            final List<EntityLivingBase> targets = player.field_70170_p.func_175647_a((Class)EntityLivingBase.class, player.func_174813_aQ().func_186662_g(1.0), e -> e != player);
            for (final EntityLivingBase target : targets) {
                this.onEnemyRammed(stack, player, target, moveDir);
            }
        }
    }
    
    @Override
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean selected) {
        super.func_77663_a(stack, world, entity, slot, selected);
        if (!world.field_72995_K && entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            if (this.isReleased(stack) && player.field_70173_aa % 10 == 0) {
                if (player.func_110139_bj() > 0.0f) {
                    player.func_110149_m(player.func_110139_bj() - 1.0f);
                }
                else {
                    this.setReleased(stack, false);
                }
            }
            this.updateRelic(stack, player);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flags) {
        this.addBindInfo(tooltip, stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void addBindInfo(final List<String> list, final ItemStack stack) {
        if (GuiScreen.func_146272_n()) {
            if (!this.hasUUID(stack)) {
                addStringToTooltip(I18n.func_135052_a("botaniamisc.relicUnbound", new Object[0]), list);
            }
            else if (!this.getSoulbindUUID(stack).equals(Minecraft.func_71410_x().field_71439_g.func_110124_au())) {
                addStringToTooltip(I18n.func_135052_a("botaniamisc.notYourSagittarius", new Object[0]), list);
            }
            else {
                addStringToTooltip(I18n.func_135052_a("botaniamisc.relicSoulbound", new Object[] { Minecraft.func_71410_x().field_71439_g.func_70005_c_() }), list);
            }
        }
        else {
            addStringToTooltip(I18n.func_135052_a("botaniamisc.shiftinfo", new Object[0]), list);
        }
    }
    
    public boolean shouldDamageWrongPlayer() {
        return true;
    }
    
    public int getEntityLifespan(final ItemStack itemStack, final World world) {
        return Integer.MAX_VALUE;
    }
    
    public void updateRelic(final ItemStack stack, final EntityPlayer player) {
        if (stack.func_190926_b() || !(stack.func_77973_b() instanceof IRelic)) {
            return;
        }
        boolean rightPlayer = true;
        if (!this.hasUUID(stack)) {
            this.bindToUUID(player.func_110124_au(), stack);
            if (player instanceof EntityPlayerMP) {
                RelicBindTrigger.INSTANCE.trigger((EntityPlayerMP)player, stack);
            }
        }
        else if (!this.getSoulbindUUID(stack).equals(player.func_110124_au())) {
            rightPlayer = false;
        }
        if (!rightPlayer && player.field_70173_aa % 10 == 0 && (!(stack.func_77973_b() instanceof ItemRelic) || ((ItemRelic)stack.func_77973_b()).shouldDamageWrongPlayer())) {
            player.func_70097_a(damageSource(), 2.0f);
        }
    }
    
    public boolean isRightPlayer(final EntityPlayer player, final ItemStack stack) {
        return this.hasUUID(stack) && this.getSoulbindUUID(stack).equals(player.func_110124_au());
    }
    
    public void bindToUUID(final UUID uuid, final ItemStack stack) {
        ItemNBTHelper.setString(stack, "soulbindUUID", uuid.toString());
    }
    
    public UUID getSoulbindUUID(final ItemStack stack) {
        if (ItemNBTHelper.verifyExistance(stack, "soulbindUUID")) {
            try {
                return UUID.fromString(ItemNBTHelper.getString(stack, "soulbindUUID", ""));
            }
            catch (final IllegalArgumentException ex) {
                ItemNBTHelper.removeEntry(stack, "soulbindUUID");
            }
        }
        return null;
    }
    
    public boolean hasUUID(final ItemStack stack) {
        return this.getSoulbindUUID(stack) != null;
    }
    
    @Nonnull
    public EnumRarity func_77613_e(final ItemStack stack) {
        return BotaniaAPI.rarityRelic;
    }
    
    public float getPixieChance(final ItemStack arg0) {
        return 1.0f;
    }
    
    public ResourceLocation getRequiredAdvancementId(final ItemStack stack) {
        return LibAdvancements.GAIA_DEFEAT_ID;
    }
}
