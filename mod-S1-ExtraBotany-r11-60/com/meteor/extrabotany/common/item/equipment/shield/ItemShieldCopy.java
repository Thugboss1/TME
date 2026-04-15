// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.shield;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.EnumAction;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import com.meteor.extrabotany.ExtraBotanyCreativeTab;
import net.minecraft.item.Item;
import com.meteor.extrabotany.client.render.IModelReg;
import net.minecraft.item.ItemShield;

public class ItemShieldCopy extends ItemShield implements IModelReg
{
    private Item.ToolMaterial material;
    private String name;
    
    public ItemShieldCopy(final Item.ToolMaterial material, final String name) {
        this.func_77637_a((CreativeTabs)ExtraBotanyCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("extrabotany", name));
        this.func_77655_b(name);
        this.name = name;
        this.material = material;
        this.func_77656_e(material.func_77997_a() * 2);
    }
    
    public String func_77653_i(final ItemStack stack) {
        return I18n.func_74838_a("item.extrabotany:" + this.name + ".name");
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item\\.", "item.extrabotany:");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 72000;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        playerIn.func_184598_c(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)playerIn.func_184586_b(hand));
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.BLOCK;
    }
    
    public boolean isShield(final ItemStack stack, final EntityLivingBase entity) {
        return true;
    }
    
    public int getShieldBlockingCooldown(final ItemStack stack, final EntityLivingBase attacked, final float damage, final DamageSource source) {
        return 0;
    }
    
    public void onAttackBlocked(final ItemStack stack, final EntityLivingBase attacked, final float damage, final DamageSource source) {
        if (!attacked.field_70170_p.field_72995_K && source.func_76346_g() instanceof EntityLivingBase) {
            final EntityLivingBase attacker = (EntityLivingBase)source.func_76346_g();
            final ItemStack attackerItem = attacker.func_184614_ca();
            if (!attackerItem.func_190926_b() && attackerItem.func_77973_b().canDisableShield(attackerItem, stack, attacked, attacker)) {
                final float attackStrength = (attacker instanceof EntityPlayer) ? ((EntityPlayer)attacker).func_184825_o(0.5f) : 1.0f;
                float criticalChance = 0.25f + EnchantmentHelper.func_185293_e(attacker) * 0.05f;
                if (attacker.func_70051_ag() && attackStrength > 0.9f) {
                    criticalChance += 0.75f;
                }
                if (attacked.field_70170_p.field_73012_v.nextFloat() < criticalChance) {
                    if (attacked instanceof EntityPlayer) {
                        ((EntityPlayer)attacked).func_184811_cZ().func_185145_a((Item)this, 100);
                        attacked.func_184597_cx();
                    }
                    attacked.field_70170_p.func_72960_a((Entity)attacked, (byte)30);
                }
            }
        }
    }
    
    public float getBlockedDamage(final ItemStack stack, final EntityLivingBase attacked, final float damage, final DamageSource source) {
        return 0.0f;
    }
    
    public float getDefenderKnockbackMultiplier(final ItemStack stack, final EntityLivingBase attacked, final float damage, final DamageSource source) {
        return 0.6f - Math.min(this.material.func_77997_a() / 2500.0f, 1.0f) * 0.6f;
    }
    
    public float getAttackerKnockbackMultiplier(final ItemStack stack, final EntityLivingBase attacked, final float damage, final DamageSource source) {
        return 0.6f;
    }
    
    public boolean canBlockDamageSource(final ItemStack stack, final EntityLivingBase attacked, final EnumHand hand, final DamageSource source) {
        if (attacked.func_184587_cr() && attacked.func_184600_cs() == hand && !source.func_76363_c() && attacked.func_184585_cz()) {
            final Vec3d vec3d = source.func_188404_v();
            if (vec3d != null) {
                final Vec3d vec3d2 = attacked.func_70676_i(1.0f);
                Vec3d vec3d3 = vec3d.func_72444_a(new Vec3d(attacked.field_70165_t, attacked.field_70163_u, attacked.field_70161_v)).func_72432_b();
                vec3d3 = new Vec3d(vec3d3.field_72450_a, 0.0, vec3d3.field_72449_c);
                if (vec3d3.func_72430_b(vec3d2) < 0.0) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public enum EventHandler
    {
        INSTANCE;
        
        private boolean ignoreEvent;
        
        private EventHandler() {
            this.ignoreEvent = false;
        }
        
        @SubscribeEvent
        public void onLivingAttacked(final LivingAttackEvent event) {
            if (this.ignoreEvent) {
                return;
            }
            this.ignoreEvent = true;
            final EntityLivingBase attacked = event.getEntityLiving();
            final DamageSource source = event.getSource();
            for (final EnumHand hand : EnumHand.values()) {
                final ItemStack stack = attacked.func_184586_b(hand);
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemShieldCopy) {
                    final ItemShieldCopy shield = (ItemShieldCopy)stack.func_77973_b();
                    if (shield.canBlockDamageSource(stack, attacked, hand, source)) {
                        if (!attacked.field_70170_p.field_72995_K) {
                            event.setCanceled(true);
                        }
                        if (!attacked.field_70170_p.field_72995_K) {
                            final float defenderKbMultiplier = shield.getDefenderKnockbackMultiplier(stack, attacked, event.getAmount(), source);
                            final float newDamage = shield.getBlockedDamage(stack, attacked, event.getAmount(), source);
                            if (newDamage > 0.0f) {
                                final double prevMotionX = attacked.field_70159_w;
                                final double prevMotionY = attacked.field_70181_x;
                                final double prevMotionZ = attacked.field_70179_y;
                                DamageSource newSource;
                                if (source instanceof EntityDamageSourceIndirect) {
                                    newSource = (DamageSource)new EntityDamageSourceIndirect(source.field_76373_n, source.func_76364_f(), source.func_76346_g()) {
                                        public Vec3d func_188404_v() {
                                            return null;
                                        }
                                    };
                                }
                                else if (source instanceof EntityDamageSource) {
                                    newSource = (DamageSource)new EntityDamageSource(source.field_76373_n, source.func_76346_g()) {
                                        public Vec3d func_188404_v() {
                                            return null;
                                        }
                                    };
                                }
                                else {
                                    newSource = new DamageSource(source.field_76373_n) {
                                        public Vec3d func_188404_v() {
                                            return null;
                                        }
                                    };
                                }
                                if (source.func_151517_h()) {
                                    newSource.func_151518_m();
                                }
                                if (source.func_76363_c()) {
                                    newSource.func_76348_h();
                                }
                                if (source.func_76347_k()) {
                                    newSource.func_76361_j();
                                }
                                if (source.func_82725_o()) {
                                    newSource.func_82726_p();
                                }
                                if (source.func_76350_n()) {
                                    newSource.func_76351_m();
                                }
                                if (source.func_94541_c()) {
                                    newSource.func_94540_d();
                                }
                                if (source.func_76352_a()) {
                                    newSource.func_76349_b();
                                }
                                attacked.func_70097_a(newSource, newDamage);
                                attacked.field_70159_w = prevMotionX;
                                attacked.field_70181_x = prevMotionY;
                                attacked.field_70179_y = prevMotionZ;
                            }
                            if (source.func_76346_g() != null) {
                                final double prevMotionY2 = attacked.field_70181_x;
                                attacked.func_70653_a(source.func_76346_g(), defenderKbMultiplier, source.func_76346_g().field_70165_t - attacked.field_70165_t, source.func_76346_g().field_70161_v - attacked.field_70161_v);
                                attacked.field_70181_x = prevMotionY2;
                                attacked.field_70133_I = true;
                            }
                            attacked.field_70170_p.func_72960_a((Entity)attacked, (byte)29);
                        }
                        if (!attacked.field_70170_p.field_72995_K && source.func_76346_g() == source.func_76364_f() && source.func_76346_g() instanceof EntityLivingBase) {
                            final float attackerKbMultiplier = shield.getAttackerKnockbackMultiplier(stack, attacked, event.getAmount(), source);
                            if (attackerKbMultiplier > 0.0f) {
                                ((EntityLivingBase)source.func_76346_g()).func_70653_a((Entity)attacked, attackerKbMultiplier, attacked.field_70165_t - source.func_76346_g().field_70165_t, attacked.field_70161_v - source.func_76346_g().field_70161_v);
                            }
                        }
                        if (attacked instanceof EntityPlayer) {
                            final int cooldown = shield.getShieldBlockingCooldown(stack, attacked, event.getAmount(), source);
                            if (cooldown > 0) {
                                ((EntityPlayer)attacked).func_184811_cZ().func_185145_a((Item)shield, cooldown);
                                attacked.func_184597_cx();
                            }
                        }
                        shield.onAttackBlocked(stack, attacked, event.getAmount(), source);
                        if (!attacked.field_70170_p.field_72995_K) {
                            final int itemDamage = 1 + MathHelper.func_76141_d(event.getAmount());
                            stack.func_77972_a(itemDamage, attacked);
                            if (stack.func_190916_E() <= 0) {
                                final EnumHand enumhand = attacked.func_184600_cs();
                                if (attacked instanceof EntityPlayer) {
                                    ForgeEventFactory.onPlayerDestroyItem((EntityPlayer)attacked, stack, enumhand);
                                }
                                if (enumhand == EnumHand.MAIN_HAND) {
                                    attacked.func_184201_a(EntityEquipmentSlot.MAINHAND, ItemStack.field_190927_a);
                                }
                                else {
                                    attacked.func_184201_a(EntityEquipmentSlot.OFFHAND, ItemStack.field_190927_a);
                                }
                                attacked.field_70170_p.func_72960_a((Entity)attacked, (byte)30);
                            }
                            break;
                        }
                        break;
                    }
                }
            }
            this.ignoreEvent = false;
        }
    }
}
