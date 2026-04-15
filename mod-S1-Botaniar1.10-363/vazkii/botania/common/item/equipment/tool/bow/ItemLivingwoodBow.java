// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool.bow;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.api.mana.ManaItemHandler;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.entity.player.EntityPlayerMP;
import vazkii.botania.common.core.helper.PlayerHelper;
import net.minecraft.item.Item;
import net.minecraft.stats.StatList;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemArrow;
import net.minecraft.init.Items;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.core.BotaniaCreativeTab;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import vazkii.botania.client.render.IModelRegister;
import vazkii.botania.api.mana.IManaUsingItem;
import net.minecraft.item.ItemBow;

public class ItemLivingwoodBow extends ItemBow implements IManaUsingItem, IModelRegister
{
    private static final Predicate<ItemStack> AMMO_FUNC;
    public static final int MANA_PER_DAMAGE = 40;
    
    public ItemLivingwoodBow() {
        this("livingwoodBow");
    }
    
    public ItemLivingwoodBow(final String name) {
        this.func_77637_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("botania", name));
        this.func_77655_b(name);
        this.func_77656_e(500);
        this.func_185043_a(new ResourceLocation("minecraft:pull"), (stack, worldIn, entityIn) -> {
            if (entityIn == null) {
                return 0.0f;
            }
            final ItemStack itemstack = entityIn.func_184607_cu();
            return (!itemstack.func_190926_b() && itemstack.func_77973_b() instanceof ItemLivingwoodBow) ? ((stack.func_77988_m() - entityIn.func_184605_cv()) * this.chargeVelocityMultiplier() / 20.0f) : 0.0f;
        });
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item.", "item.botania:");
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(@Nonnull final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final boolean flag = this.canFire(stack, player);
        final ActionResult<ItemStack> ret = (ActionResult<ItemStack>)ForgeEventFactory.onArrowNock(stack, world, player, hand, flag);
        if (ret != null) {
            return ret;
        }
        if (!player.field_71075_bZ.field_75098_d && !flag) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public void func_77615_a(@Nonnull final ItemStack stack, @Nonnull final World world, final EntityLivingBase shooter, final int useTicks) {
        final EntityPlayer player = (EntityPlayer)shooter;
        final boolean flag = this.canFire(stack, player);
        ItemStack itemstack = this.getAmmo(player);
        int i = (int)((this.func_77626_a(stack) - useTicks) * this.chargeVelocityMultiplier());
        i = ForgeEventFactory.onArrowLoose(stack, world, player, i, !itemstack.func_190926_b() || flag);
        if (i < 0) {
            return;
        }
        if (!itemstack.func_190926_b() || flag) {
            if (itemstack.func_190926_b()) {
                itemstack = new ItemStack(Items.field_151032_g);
            }
            final float f = func_185059_b(i);
            if (f >= 0.1) {
                final boolean infinite = player.field_71075_bZ.field_75098_d || (itemstack.func_77973_b() instanceof ItemArrow && ((ItemArrow)itemstack.func_77973_b()).isInfinite(itemstack, stack, player));
                if (!world.field_72995_K) {
                    final ItemArrow itemarrow = (ItemArrow)((itemstack.func_77973_b() instanceof ItemArrow) ? itemstack.func_77973_b() : Items.field_151032_g);
                    final EntityArrow entityarrow = itemarrow.func_185052_a(world, itemstack, shooter);
                    entityarrow.func_184547_a((Entity)shooter, shooter.field_70125_A, shooter.field_70177_z, 0.0f, f * 3.0f, 1.0f);
                    if (f == 1.0f) {
                        entityarrow.func_70243_d(true);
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
                    if (infinite) {
                        entityarrow.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
                    }
                    world.func_72838_d((Entity)entityarrow);
                    this.onFire(stack, shooter, infinite, entityarrow);
                }
                world.func_184148_a((EntityPlayer)null, shooter.field_70165_t, shooter.field_70163_u, shooter.field_70161_v, SoundEvents.field_187737_v, SoundCategory.NEUTRAL, 1.0f, 1.0f / (ItemLivingwoodBow.field_77697_d.nextFloat() * 0.4f + 1.2f) + f * 0.5f);
                player.func_71029_a(StatList.func_188057_b((Item)this));
            }
        }
    }
    
    float chargeVelocityMultiplier() {
        return 1.0f;
    }
    
    boolean canFire(final ItemStack stack, final EntityPlayer player) {
        return player.field_71075_bZ.field_75098_d || EnchantmentHelper.func_77506_a(Enchantments.field_185312_x, stack) > 0 || PlayerHelper.hasAmmo(player, ItemLivingwoodBow.AMMO_FUNC);
    }
    
    void onFire(final ItemStack bow, final EntityLivingBase living, final boolean infinity, final EntityArrow arrow) {
        if (living instanceof EntityPlayerMP) {
            ToolCommons.damageItem(bow, 1, living, 40);
            if (((EntityPlayerMP)living).field_71134_c.func_73081_b().func_77144_e() && !infinity) {
                PlayerHelper.consumeAmmo((EntityPlayer)living, ItemLivingwoodBow.AMMO_FUNC);
            }
        }
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity player, final int par4, final boolean par5) {
        if (!world.field_72995_K && player instanceof EntityPlayer && stack.func_77952_i() > 0 && ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)player, 80, true)) {
            stack.func_77964_b(stack.func_77952_i() - 1);
        }
    }
    
    public boolean func_82789_a(final ItemStack par1ItemStack, final ItemStack par2ItemStack) {
        return (par2ItemStack.func_77973_b() == ModItems.manaResource && par2ItemStack.func_77952_i() == 3) || super.func_82789_a(par1ItemStack, par2ItemStack);
    }
    
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    private ItemStack getAmmo(final EntityPlayer player) {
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
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
    
    static {
        AMMO_FUNC = (s -> !s.func_190926_b() && s.func_77973_b() instanceof ItemArrow);
    }
}
