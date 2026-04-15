// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.armor;

import ic2.core.IC2DamageSource;
import java.util.Iterator;
import ic2.core.slot.ArmorSlot;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockLiquid;
import net.minecraft.util.math.BlockPos;
import ic2.core.util.StackUtil;
import ic2.core.util.LiquidUtil;
import ic2.api.util.FluidContainerOutputMode;
import ic2.core.ref.FluidName;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayer;
import ic2.core.IC2;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraftforge.common.ISpecialArmor;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.inventory.EntityEquipmentSlot;
import ic2.core.ref.ItemName;
import ic2.api.item.IHazmatLike;

public class ItemArmorHazmat extends ItemArmorUtility implements IHazmatLike
{
    public ItemArmorHazmat(final ItemName name, final EntityEquipmentSlot type) {
        super(name, "hazmat", type);
        this.func_77656_e(64);
        if (this.field_77881_a == EntityEquipmentSlot.FEET) {
            MinecraftForge.EVENT_BUS.register((Object)this);
        }
    }
    
    @Override
    public ISpecialArmor.ArmorProperties getProperties(final EntityLivingBase player, final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        if (this.field_77881_a == EntityEquipmentSlot.HEAD && hazmatAbsorbs(source) && hasCompleteHazmat(player)) {
            if (source == DamageSource.field_76372_a || source == DamageSource.field_76371_c || source == DamageSource.field_190095_e) {
                player.func_70690_d(new PotionEffect(MobEffects.field_76426_n, 60, 1));
            }
            return new ISpecialArmor.ArmorProperties(10, 1.0, Integer.MAX_VALUE);
        }
        if (this.field_77881_a == EntityEquipmentSlot.FEET && source == DamageSource.field_76379_h) {
            return new ISpecialArmor.ArmorProperties(10, (damage < 8.0) ? 1.0 : 0.875, (armor.func_77958_k() - armor.func_77952_i() + 2) * 2 * 25);
        }
        return new ISpecialArmor.ArmorProperties(0, 0.05, (armor.func_77958_k() - armor.func_77952_i() + 2) / 2 * 25);
    }
    
    @Override
    public void damageArmor(final EntityLivingBase entity, final ItemStack stack, final DamageSource source, final int damage, final int slot) {
        if (hazmatAbsorbs(source) && hasCompleteHazmat(entity)) {
            return;
        }
        int damageTotal = damage * 2;
        if (this.field_77881_a == EntityEquipmentSlot.FEET && source == DamageSource.field_76379_h) {
            damageTotal = (damage + 1) / 2;
        }
        stack.func_77972_a(damageTotal, entity);
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onEntityLivingFallEvent(final LivingFallEvent event) {
        if (IC2.platform.isSimulating() && event.getEntity() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntity();
            final ItemStack armor = (ItemStack)player.field_71071_by.field_70460_b.get(0);
            if (armor != null && armor.func_77973_b() == this) {
                final int fallDamage = (int)event.getDistance() - 3;
                if (fallDamage >= 8) {
                    return;
                }
                final int armorDamage = (fallDamage + 1) / 2;
                if (armorDamage <= armor.func_77958_k() - armor.func_77952_i() && armorDamage >= 0) {
                    armor.func_77972_a(armorDamage, (EntityLivingBase)player);
                    event.setCanceled(true);
                }
            }
        }
    }
    
    public boolean isRepairable() {
        return true;
    }
    
    @Override
    public int getArmorDisplay(final EntityPlayer player, final ItemStack armor, final int slot) {
        return 1;
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        if (!world.field_72995_K && this.field_77881_a == EntityEquipmentSlot.HEAD) {
            if (player.func_70027_ad() && hasCompleteHazmat((EntityLivingBase)player)) {
                if (this.isInLava(player)) {
                    player.func_70690_d(new PotionEffect(MobEffects.field_76426_n, 20, 0, true, true));
                }
                player.func_70066_B();
            }
            final int maxAir = 300;
            final int refillThreshold = 100;
            final int airToMbMul = 1000;
            final int airToMbDiv = 150;
            final int minAmount = 7;
            final int air = player.func_70086_ai();
            if (air <= 100) {
                int needed = (300 - air) * 1000 / 150;
                int supplied = 0;
                for (int i = 0; i < player.field_71071_by.field_70462_a.size() && needed > 0; ++i) {
                    final ItemStack cStack = (ItemStack)player.field_71071_by.field_70462_a.get(i);
                    if (cStack != null) {
                        final LiquidUtil.FluidOperationResult result = LiquidUtil.drainContainer(cStack, FluidName.air.getInstance(), needed, FluidContainerOutputMode.InPlacePreferred);
                        if (result != null) {
                            if (result.fluidChange.amount >= 7) {
                                if (result.extraOutput == null || StackUtil.storeInventoryItem(result.extraOutput, player, false)) {
                                    player.field_71071_by.field_70462_a.set(i, (Object)result.inPlaceOutput);
                                    final int amount = result.fluidChange.amount;
                                    supplied += amount;
                                    needed -= amount;
                                }
                            }
                        }
                    }
                }
                player.func_70050_g(air + supplied * 150 / 1000);
            }
        }
    }
    
    public boolean isInLava(final EntityPlayer player) {
        final int x = (int)Math.floor(player.field_70165_t);
        final int y = (int)Math.floor(player.field_70163_u + 0.02);
        final int z = (int)Math.floor(player.field_70161_v);
        final IBlockState state = player.func_130014_f_().func_180495_p(new BlockPos(x, y, z));
        if (state.func_177230_c() instanceof BlockLiquid && (state.func_185904_a() == Material.field_151587_i || state.func_185904_a() == Material.field_151581_o)) {
            final float height = y + 1 - BlockLiquid.func_149801_b((int)state.func_177229_b((IProperty)BlockLiquid.field_176367_b));
            return player.field_70163_u < height;
        }
        return false;
    }
    
    @Override
    public boolean addsProtection(final EntityLivingBase entity, final EntityEquipmentSlot slot, final ItemStack stack) {
        return true;
    }
    
    public static boolean hasCompleteHazmat(final EntityLivingBase living) {
        for (final EntityEquipmentSlot slot : ArmorSlot.getAll()) {
            final ItemStack stack = living.func_184582_a(slot);
            if (stack == null || !(stack.func_77973_b() instanceof IHazmatLike)) {
                return false;
            }
            final IHazmatLike hazmat = (IHazmatLike)stack.func_77973_b();
            if (!hazmat.addsProtection(living, slot, stack)) {
                return false;
            }
            if (hazmat.fullyProtects(living, slot, stack)) {
                return true;
            }
        }
        return true;
    }
    
    public static boolean hazmatAbsorbs(final DamageSource source) {
        return source == DamageSource.field_76372_a || source == DamageSource.field_76368_d || source == DamageSource.field_76371_c || source == DamageSource.field_190095_e || source == DamageSource.field_76370_b || source == IC2DamageSource.electricity || source == IC2DamageSource.radiation;
    }
    
    @Override
    public boolean isMetalArmor(final ItemStack itemstack, final EntityPlayer player) {
        return false;
    }
}
