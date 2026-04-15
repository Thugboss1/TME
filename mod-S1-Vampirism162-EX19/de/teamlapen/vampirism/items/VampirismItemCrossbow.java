// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.stats.StatList;
import net.minecraft.util.SoundCategory;
import de.teamlapen.vampirism.core.ModSounds;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Enchantments;
import de.teamlapen.vampirism.api.items.IEntityCrossbowArrow;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumHandSide;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import de.teamlapen.vampirism.core.ModEnchantments;
import java.util.Random;
import de.teamlapen.vampirism.api.items.IVampirismCrossbowArrow;
import net.minecraft.item.Item;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.api.items.IVampirismCrossbow;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import de.teamlapen.vampirism.api.items.IFactionLevelItem;

public abstract class VampirismItemCrossbow extends VampirismItem implements IFactionLevelItem<IHunterPlayer>, IVampirismCrossbow
{
    private int enchantability;
    
    public VampirismItemCrossbow(final String regName, final int maxDamage) {
        super(regName);
        this.enchantability = 0;
        this.field_77777_bU = 1;
        if (maxDamage > 0) {
            this.func_77656_e(maxDamage);
        }
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return this.enchantability;
    }
    
    @Override
    public int getMinLevel(@Nonnull final ItemStack stack) {
        return 0;
    }
    
    @Nullable
    @Override
    public ISkill getRequiredSkill(@Nonnull final ItemStack stack) {
        return null;
    }
    
    @Nullable
    @Override
    public IPlayableFaction<IHunterPlayer> getUsingFaction(@Nonnull final ItemStack stack) {
        return VReference.HUNTER_FACTION;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack stack = playerIn.func_184586_b(handIn);
        this.shoot(playerIn, 0.0f, 0.0f, worldIn, stack, handIn);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public void setEnchantability(final int enchantability) {
        this.enchantability = enchantability;
    }
    
    public void setEnchantability(final Item.ToolMaterial material) {
        this.enchantability = material.func_77995_e();
    }
    
    @Nonnull
    protected ItemStack findAmmo(final EntityPlayer player, final ItemStack bowStack) {
        if (this.isArrow(player.func_184586_b(EnumHand.OFF_HAND))) {
            return player.func_184586_b(EnumHand.OFF_HAND);
        }
        if (this.isArrow(player.func_184586_b(EnumHand.MAIN_HAND))) {
            return player.func_184586_b(EnumHand.MAIN_HAND);
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack itemstack = player.field_71071_by.func_70301_a(i);
            if (this.isArrow(itemstack)) {
                return itemstack;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    protected float getArrowVelocity() {
        return 1.0f;
    }
    
    protected int getCooldown(final EntityPlayer player, final ItemStack stack) {
        return 20;
    }
    
    protected boolean isArrow(@Nonnull final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() instanceof IVampirismCrossbowArrow;
    }
    
    protected boolean isCritical(final Random random) {
        return false;
    }
    
    protected boolean isCrossbowInfinite(final ItemStack stack, final EntityPlayer player) {
        final int enchant = EnchantmentHelper.func_77506_a((Enchantment)ModEnchantments.crossbowinfinite, stack);
        return enchant > 0 || player.func_184812_l_();
    }
    
    protected static int isCrossbowFrugal(final ItemStack crossbowStack) {
        return EnchantmentHelper.func_77506_a((Enchantment)ModEnchantments.crossbowfrugality, crossbowStack);
    }
    
    protected boolean isIgnoreHurtTime(final ItemStack crossbow) {
        return false;
    }
    
    protected boolean shoot(final EntityPlayer player, final float heightOffset, final float centerOffset, final World world, final ItemStack stack, final EnumHand hand) {
        final boolean creative = player.field_71075_bZ.field_75098_d;
        final boolean bowInfinite = this.isCrossbowInfinite(stack, player);
        final int bowFrugal = isCrossbowFrugal(stack);
        ItemStack itemstack = this.findAmmo(player, stack);
        if (!itemstack.func_190926_b() || bowInfinite) {
            if (itemstack.func_190926_b()) {
                itemstack = new ItemStack((Item)ModItems.crossbow_arrow);
            }
            final float f = this.getArrowVelocity();
            if (f >= 0.1) {
                final boolean consumeArrow = this.shouldConsumeArrow(player.func_70681_au(), itemstack, creative, bowInfinite, bowFrugal);
                if (!world.field_72995_K) {
                    final boolean rightHand = (player.func_184591_cq() == EnumHandSide.RIGHT && hand == EnumHand.MAIN_HAND) || (player.func_184591_cq() == EnumHandSide.LEFT && hand == EnumHand.OFF_HAND);
                    final IVampirismCrossbowArrow itemarrow = (itemstack.func_77973_b() instanceof IVampirismCrossbowArrow) ? itemstack.func_77973_b() : ModItems.crossbow_arrow;
                    final EntityArrow entityarrow = itemarrow.createEntity(itemstack, world, player, heightOffset, 0.3f + centerOffset, rightHand);
                    entityarrow.func_184547_a((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, f * 3.0f, 1.0f);
                    if (this.isCritical(player.func_70681_au())) {
                        entityarrow.func_70243_d(true);
                    }
                    if (this.isIgnoreHurtTime(stack)) {
                        ((IEntityCrossbowArrow)entityarrow).setIgnoreHurtTimer();
                    }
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
                    stack.func_77972_a(1, (EntityLivingBase)player);
                    if (!consumeArrow) {
                        entityarrow.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
                    }
                    world.func_72838_d((Entity)entityarrow);
                    world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u + 0.5, player.field_70161_v, ModSounds.crossbow, SoundCategory.PLAYERS, 1.0f, world.field_73012_v.nextFloat() * 0.1f + 0.9f);
                }
                if (consumeArrow) {
                    itemstack.func_190918_g(1);
                    if (itemstack.func_190926_b()) {
                        player.field_71071_by.func_184437_d(itemstack);
                    }
                }
                player.func_71029_a(StatList.func_188057_b((Item)this));
                player.func_184811_cZ().func_185145_a(stack.func_77973_b(), this.getCooldown(player, stack));
                return true;
            }
        }
        return false;
    }
    
    protected boolean shouldConsumeArrow(final Random rnd, final ItemStack arrowStack, final boolean playerCreative, final boolean bowInfinite, final int bowFrugal) {
        return !playerCreative && (!bowInfinite || !this.canArrowBeInfinite(arrowStack)) && (bowFrugal <= 0 || rnd.nextInt(Math.max(2, 4 - bowFrugal)) != 0);
    }
    
    private boolean canArrowBeInfinite(final ItemStack arrowStack) {
        final Item arrow = arrowStack.func_77973_b();
        return !(arrow instanceof IVampirismCrossbowArrow) || ((IVampirismCrossbowArrow)arrow).isCanBeInfinite(arrowStack);
    }
}
