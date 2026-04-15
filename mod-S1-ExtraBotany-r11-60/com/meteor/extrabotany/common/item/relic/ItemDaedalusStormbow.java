// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.relic;

import com.meteor.extrabotany.common.lib.LibAdvancements;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.EnumRarity;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import java.util.UUID;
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
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.math.MathHelper;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.init.Items;
import net.minecraft.item.ItemArrow;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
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

public class ItemDaedalusStormbow extends ItemBow implements IManaUsingItem, IRelic, IModelReg, IAdvancementRequired
{
    private static final String TAG_SOULBIND_UUID = "soulbindUUID";
    
    public ItemDaedalusStormbow() {
        this.func_77637_a((CreativeTabs)ExtraBotanyCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("extrabotany", "daedalusstormbow"));
        this.func_77655_b("daedalusstormbow");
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
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(@Nonnull final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase living, final int count) {
        super.onUsingTick(stack, living, count);
        if (!(living instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)living;
        final World world = player.field_70170_p;
        final boolean flag = player.field_71075_bZ.field_75098_d || EnchantmentHelper.func_77506_a(Enchantments.field_185312_x, stack) > 0;
        ItemStack itemstack = this.func_185060_a(player);
        if (count % 8 == 0) {
            final boolean flag2 = player.field_71075_bZ.field_75098_d || (itemstack.func_77973_b() instanceof ItemArrow && ((ItemArrow)itemstack.func_77973_b()).isInfinite(itemstack, stack, player));
            for (int i = 0; i < 4; ++i) {
                if (!itemstack.func_190926_b() || flag) {
                    if (itemstack.func_190926_b()) {
                        itemstack = new ItemStack(Items.field_151032_g);
                    }
                    if (!world.field_72995_K) {
                        final RayTraceResult raytrace = ToolCommons.raytraceFromEntity(world, (Entity)player, false, 32.0);
                        if (raytrace == null || raytrace.func_178782_a() == null) {
                            return;
                        }
                        final BlockPos target = raytrace.func_178782_a().func_177982_a(0, 1, 0);
                        final int dx = (int)(-3.0 + 6.0 * Math.random());
                        final int dz = (int)(-3.0 + 6.0 * Math.random());
                        final BlockPos spawnpoint = target.func_177982_a(dx, 20, dz);
                        final double d0 = target.func_177958_n() - spawnpoint.func_177958_n();
                        final double d2 = target.func_177952_p() - spawnpoint.func_177952_p();
                        final double d3 = target.func_177956_o() - spawnpoint.func_177956_o();
                        final double d4 = MathHelper.func_76133_a(d0 * d0 + d2 * d2);
                        final float f = (float)(MathHelper.func_181159_b(d2, d0) * 57.29577951308232) - 90.0f;
                        final float f2 = (float)(-(MathHelper.func_181159_b(d3, d4) * 57.29577951308232));
                        final float rotationPitch = this.updateRotation(player.field_70125_A, f2, 360.0f);
                        final float rotationYaw = this.updateRotation(player.field_70177_z, f, 360.0f);
                        final ItemArrow itemarrow = (ItemArrow)((itemstack.func_77973_b() instanceof ItemArrow) ? itemstack.func_77973_b() : Items.field_151032_g);
                        final EntityArrow entityarrow = itemarrow.func_185052_a(world, itemstack, (EntityLivingBase)player);
                        entityarrow.func_184547_a((Entity)player, rotationPitch, rotationYaw, 0.0f, 4.0f, 0.3f);
                        entityarrow.func_70107_b((double)spawnpoint.func_177958_n(), (double)spawnpoint.func_177956_o(), (double)spawnpoint.func_177952_p());
                        entityarrow.func_70243_d(true);
                        final int j = EnchantmentHelper.func_77506_a(Enchantments.field_185309_u, stack);
                        if (j > 0) {
                            entityarrow.func_70239_b(entityarrow.func_70242_d() + j * 0.5 + 0.5);
                        }
                        final int k = EnchantmentHelper.func_77506_a(Enchantments.field_185310_v, stack);
                        if (k > 0) {
                            entityarrow.func_70240_a(k);
                        }
                        if (EnchantmentHelper.func_77506_a(Enchantments.field_185311_w, stack) > 0) {
                            entityarrow.func_70015_d(100);
                        }
                        if (flag2 || (player.field_71075_bZ.field_75098_d && (itemstack.func_77973_b() == Items.field_185166_h || itemstack.func_77973_b() == Items.field_185167_i))) {
                            entityarrow.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
                        }
                        world.func_72838_d((Entity)entityarrow);
                    }
                }
            }
            if (!flag2 && !player.field_71075_bZ.field_75098_d) {
                itemstack.func_190918_g(1);
                if (itemstack.func_190926_b()) {
                    player.field_71071_by.func_184437_d(itemstack);
                }
            }
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187737_v, SoundCategory.PLAYERS, 1.0f, 1.0f / (ItemDaedalusStormbow.field_77697_d.nextFloat() * 0.4f + 1.2f));
        }
    }
    
    public void func_77615_a(final ItemStack stack, final World worldIn, final EntityLivingBase entityLiving, final int timeLeft) {
    }
    
    private float updateRotation(final float angle, final float targetAngle, final float maxIncrease) {
        float f = MathHelper.func_76142_g(targetAngle - angle);
        if (f > maxIncrease) {
            f = maxIncrease;
        }
        if (f < -maxIncrease) {
            f = -maxIncrease;
        }
        return angle + f;
    }
    
    public ItemStack func_185060_a(final EntityPlayer player) {
        if (this.func_185058_h_(player.func_184586_b(EnumHand.OFF_HAND))) {
            return player.func_184586_b(EnumHand.OFF_HAND);
        }
        if (this.func_185058_h_(player.func_184586_b(EnumHand.MAIN_HAND))) {
            return player.func_184586_b(EnumHand.MAIN_HAND);
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack itemstack = player.field_71071_by.func_70301_a(i);
            if (this.func_185058_h_(itemstack)) {
                return itemstack;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    protected boolean func_185058_h_(final ItemStack stack) {
        return stack.func_77973_b() instanceof ItemArrow;
    }
    
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 72000;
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
        return LibAdvancements.NATURE_ORB_CRAFT_ID;
    }
}
