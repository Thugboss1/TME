// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item.tool;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.stats.StatList;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.Entity;
import net.minecraft.init.Enchantments;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.enchantment.EnchantmentHelper;
import cofh.core.init.CoreEnchantments;
import net.minecraft.init.Items;
import net.minecraft.item.ItemArrow;
import net.minecraft.util.EnumActionResult;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import cofh.api.item.IToolBow;
import cofh.core.item.IFOVUpdateItem;
import cofh.core.item.IEnchantableItem;
import net.minecraft.item.ItemBow;

public class ItemBowCore extends ItemBow implements IEnchantableItem, IFOVUpdateItem, IToolBow
{
    protected String repairIngot;
    protected Item.ToolMaterial toolMaterial;
    protected float arrowDamageMultiplier;
    protected float arrowSpeedMultiplier;
    protected float zoomMultiplier;
    protected boolean showInCreative;
    
    public ItemBowCore(final Item.ToolMaterial toolMaterial) {
        this.repairIngot = "";
        this.arrowDamageMultiplier = 0.0f;
        this.arrowSpeedMultiplier = 0.0f;
        this.zoomMultiplier = 0.15f;
        this.showInCreative = true;
        this.toolMaterial = toolMaterial;
        this.func_77625_d(1);
        this.func_77656_e(toolMaterial.func_77997_a() + 325);
        this.func_185043_a(new ResourceLocation("pull"), (IItemPropertyGetter)new IItemPropertyGetter() {
            @SideOnly(Side.CLIENT)
            public float func_185085_a(final ItemStack stack, @Nullable final World worldIn, @Nullable final EntityLivingBase entityIn) {
                if (entityIn == null) {
                    return 0.0f;
                }
                final ItemStack itemstack = entityIn.func_184607_cu();
                return (!itemstack.func_190926_b() && itemstack.func_77973_b() instanceof ItemBowCore) ? ((stack.func_77988_m() - entityIn.func_184605_cv()) / 20.0f) : 0.0f;
            }
        });
        this.func_185043_a(new ResourceLocation("pulling"), (IItemPropertyGetter)new IItemPropertyGetter() {
            @SideOnly(Side.CLIENT)
            public float func_185085_a(final ItemStack stack, @Nullable final World worldIn, @Nullable final EntityLivingBase entityIn) {
                return (entityIn != null && entityIn.func_184587_cr() && entityIn.func_184607_cu() == stack) ? 1.0f : 0.0f;
            }
        });
    }
    
    public ItemBowCore setRepairIngot(final String repairIngot) {
        this.repairIngot = repairIngot;
        return this;
    }
    
    public ItemBowCore setArrowDamage(final float multiplier) {
        this.arrowDamageMultiplier = multiplier;
        return this;
    }
    
    public ItemBowCore setArrowSpeed(final float multiplier) {
        this.arrowSpeedMultiplier = multiplier;
        return this;
    }
    
    public ItemBowCore setZoomMultiplier(final float multiplier) {
        this.zoomMultiplier = multiplier;
        return this;
    }
    
    public ItemBowCore setShowInCreative(final boolean showInCreative) {
        this.showInCreative = showInCreative;
        return this;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab) && this.showInCreative) {
            items.add((Object)new ItemStack((Item)this, 1, 0));
        }
    }
    
    public boolean func_82789_a(final ItemStack itemToRepair, final ItemStack stack) {
        return ItemHelper.isOreNameEqual(stack, this.repairIngot);
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public int getItemEnchantability(final ItemStack stack) {
        return this.toolMaterial.func_77995_e();
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final boolean flag = !this.func_185060_a(player).func_190926_b();
        final ActionResult<ItemStack> ret = (ActionResult<ItemStack>)ForgeEventFactory.onArrowNock(stack, world, player, hand, flag);
        if (ret != null) {
            return ret;
        }
        if (!player.field_71075_bZ.field_75098_d && !flag) {
            return (ActionResult<ItemStack>)(flag ? new ActionResult(EnumActionResult.PASS, (Object)stack) : new ActionResult(EnumActionResult.FAIL, (Object)stack));
        }
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public void func_77615_a(final ItemStack stack, final World world, final EntityLivingBase livingBase, final int timeLeft) {
        if (livingBase instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)livingBase;
            ItemStack arrowStack = this.func_185060_a(player);
            final boolean flag = player.field_71075_bZ.field_75098_d || (arrowStack.func_77973_b() instanceof ItemArrow && ((ItemArrow)arrowStack.func_77973_b()).isInfinite(arrowStack, stack, player));
            int charge = this.func_77626_a(stack) - timeLeft;
            charge = ForgeEventFactory.onArrowLoose(stack, world, (EntityPlayer)livingBase, charge, !arrowStack.func_190926_b() || flag);
            if (charge < 0) {
                return;
            }
            if (!arrowStack.func_190926_b() || flag) {
                if (arrowStack.func_190926_b()) {
                    arrowStack = new ItemStack(Items.field_151032_g);
                }
                final float f = func_185059_b(charge);
                final float speedMod = 1.0f + this.arrowSpeedMultiplier;
                if (f >= 0.1) {
                    if (!world.field_72995_K) {
                        final int encMultishot = MathHelper.clamp(EnchantmentHelper.func_77506_a(CoreEnchantments.multishot, stack), 0, 10);
                        final int encPunch = EnchantmentHelper.func_77506_a(Enchantments.field_185310_v, stack);
                        final int encPower = EnchantmentHelper.func_77506_a(Enchantments.field_185309_u, stack);
                        final boolean encFlame = EnchantmentHelper.func_77506_a(Enchantments.field_185311_w, stack) > 0;
                        this.onBowFired(player, stack);
                        final ItemArrow arrowItem = (ItemArrow)((arrowStack.func_77973_b() instanceof ItemArrow) ? arrowStack.func_77973_b() : Items.field_151032_g);
                        for (int shot = 0; shot <= encMultishot; ++shot) {
                            final EntityArrow arrow = arrowItem.func_185052_a(world, arrowStack, (EntityLivingBase)player);
                            arrow.func_184547_a((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, f * 3.0f * speedMod, 1.0f + (1.5f - f) * shot);
                            arrow.func_70239_b(arrow.func_70242_d() * (1.0f + this.arrowDamageMultiplier));
                            if (f >= 1.0f) {
                                arrow.func_70243_d(true);
                            }
                            if (encPower > 0) {
                                arrow.func_70239_b(arrow.func_70242_d() + encPower * 0.5 + 0.5);
                            }
                            if (encPunch > 0) {
                                arrow.func_70240_a(encPunch);
                            }
                            if (encFlame) {
                                arrow.func_70015_d(100);
                            }
                            if (flag || shot > 0) {
                                arrow.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
                            }
                            world.func_72838_d((Entity)arrow);
                        }
                        stack.func_77972_a(1, (EntityLivingBase)player);
                    }
                    world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187737_v, SoundCategory.PLAYERS, 1.0f, 1.0f / (ItemBowCore.field_77697_d.nextFloat() * 0.4f + 1.2f) + f * 0.5f);
                    if (!flag) {
                        arrowStack.func_190918_g(1);
                        if (arrowStack.func_190916_E() == 0) {
                            player.field_71071_by.func_184437_d(arrowStack);
                        }
                    }
                    player.func_71029_a(StatList.func_188057_b((Item)this));
                }
            }
        }
    }
    
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return enchantment == CoreEnchantments.multishot;
    }
    
    public float getFOVMod(final ItemStack stack, final EntityPlayer player) {
        final float progress = MathHelper.clamp((stack.func_77988_m() - player.func_184605_cv()) / 20.0f, 0.0f, 1.0f);
        return progress * progress * this.zoomMultiplier;
    }
    
    public void onBowFired(final EntityPlayer player, final ItemStack item) {
    }
    
    public float getArrowDamageMultiplier(final ItemStack item) {
        return this.arrowDamageMultiplier;
    }
    
    public float getArrowSpeedMultiplier(final ItemStack item) {
        return this.arrowSpeedMultiplier;
    }
}
