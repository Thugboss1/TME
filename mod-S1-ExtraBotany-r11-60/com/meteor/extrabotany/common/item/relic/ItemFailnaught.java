// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.relic;

import com.meteor.extrabotany.common.lib.LibAdvancements;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.EnumRarity;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import vazkii.botania.common.item.relic.ItemRelic;
import vazkii.botania.common.advancements.RelicBindTrigger;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.util.math.MathHelper;
import com.meteor.extrabotany.common.entity.EntityMagicArrow;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import javax.annotation.Nullable;
import com.meteor.extrabotany.common.entity.EntityItemUnbreakable;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.DamageSource;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import com.meteor.extrabotany.ExtraBotanyCreativeTab;
import com.meteor.extrabotany.api.item.IAdvancementRequired;
import com.meteor.extrabotany.client.render.IModelReg;
import vazkii.botania.api.item.IRelic;
import vazkii.botania.api.mana.IManaUsingItem;
import net.minecraft.item.ItemBow;

public class ItemFailnaught extends ItemBow implements IManaUsingItem, IRelic, IModelReg, IAdvancementRequired
{
    private static final String TAG_SOULBIND_UUID = "soulbindUUID";
    
    public ItemFailnaught() {
        this.func_77637_a((CreativeTabs)ExtraBotanyCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("extrabotany", "failnaught"));
        this.func_77655_b("failnaught");
        this.func_185043_a(new ResourceLocation("minecraft:pull"), (stack, worldIn, entityIn) -> {
            if (entityIn == null) {
                return 0.0f;
            }
            final ItemStack itemstack = entityIn.func_184607_cu();
            return (!itemstack.func_190926_b() && itemstack.func_77973_b() instanceof ItemFailnaught) ? ((stack.func_77988_m() - entityIn.func_184605_cv()) * this.chargeVelocityMultiplier() / 20.0f) : 0.0f;
        });
    }
    
    private static void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
    
    public static DamageSource damageSource() {
        return new DamageSource("botania-relic");
    }
    
    @Nullable
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return (Entity)new EntityItemUnbreakable(world, location.field_70165_t, location.field_70163_u, location.field_70161_v, itemstack);
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> attrib = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        final UUID uuid = new UUID((this.func_77658_a() + slot).hashCode(), 0L);
        if (slot == EntityEquipmentSlot.MAINHAND) {
            attrib.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(uuid, "Weapon modifier", 5.0, 0));
            attrib.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemFailnaught.field_185050_h, "Tool modifier", -2.6, 0));
        }
        return attrib;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(@Nonnull final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public void func_77615_a(final ItemStack stack, final World world, final EntityLivingBase entity, final int timeLeft) {
        if (!(entity instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)entity;
        final int i = (int)((this.func_77626_a(stack) - timeLeft) * this.chargeVelocityMultiplier());
        if (i < 8) {
            return;
        }
        final int rank = (i - 8) / 5;
        if (this.isRightPlayer(player, stack) && ManaItemHandler.requestManaExactForTool(stack, player, Math.min(800, 350 + rank * 20), true)) {
            final EntityMagicArrow arrow = new EntityMagicArrow(world, (EntityLivingBase)player);
            arrow.shoot((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, 3.0f, 1.0f);
            arrow.setDamage(Math.min(80, 8 + rank * 2));
            arrow.field_70177_z = player.field_70177_z;
            arrow.setRotation(MathHelper.func_76142_g(-player.field_70177_z + 180.0f));
            final int j = EnchantmentHelper.func_77506_a(Enchantments.field_185309_u, stack);
            if (j > 0) {
                arrow.setDamage(arrow.getDamage() + j * 2);
            }
            arrow.setLife(Math.min(150, 5 + i * 4));
            if (!world.field_72995_K) {
                world.func_72838_d((Entity)arrow);
            }
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187737_v, SoundCategory.NEUTRAL, 1.0f, 1.0f / (ItemFailnaught.field_77697_d.nextFloat() * 0.4f + 1.2f) + 0.5f);
        }
    }
    
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    public int func_77626_a(final ItemStack itemStack) {
        return 72000;
    }
    
    float chargeVelocityMultiplier() {
        return 1.0f;
    }
    
    public int func_77619_b() {
        return 10;
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item\\.", "item.extrabotany:");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean selected) {
        super.func_77663_a(stack, world, entity, slot, selected);
        if (!world.field_72995_K && entity instanceof EntityPlayer) {
            this.updateRelic(stack, (EntityPlayer)entity);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flags) {
        this.addBindInfo(tooltip, stack);
        addStringToTooltip("DMG:" + (8 + 2 * EnchantmentHelper.func_77506_a(Enchantments.field_185309_u, stack)), tooltip);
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
    
    public ResourceLocation getRequiredAdvancementId(final ItemStack stack) {
        return LibAdvancements.GAIA_DEFEAT_ID;
    }
}
