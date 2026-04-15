// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.armor;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.EnumRarity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.util.math.BlockPos;
import ic2.core.init.Localization;
import ic2.api.item.HudMode;
import ic2.core.util.StackUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import ic2.core.IC2;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import ic2.api.item.ElectricItem;
import net.minecraftforge.common.ISpecialArmor;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.inventory.EntityEquipmentSlot;
import ic2.core.ref.ItemName;
import ic2.api.item.IItemHudProvider;

public class ItemArmorNanoSuit extends ItemArmorElectric implements IItemHudProvider
{
    public ItemArmorNanoSuit(final ItemName name, final EntityEquipmentSlot armorType) {
        super(name, "nano", armorType, 1000000.0, 1600.0, 3);
        if (armorType == EntityEquipmentSlot.FEET) {
            MinecraftForge.EVENT_BUS.register((Object)this);
        }
    }
    
    @Override
    public ISpecialArmor.ArmorProperties getProperties(final EntityLivingBase player, final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        if (source == DamageSource.field_76379_h && this.field_77881_a == EntityEquipmentSlot.FEET) {
            final int energyPerDamage = this.getEnergyPerDamage();
            int damageLimit = Integer.MAX_VALUE;
            if (energyPerDamage > 0) {
                damageLimit = (int)Math.min(damageLimit, 25.0 * ElectricItem.manager.getCharge(armor) / energyPerDamage);
            }
            return new ISpecialArmor.ArmorProperties(10, (damage < 8.0) ? 1.0 : 0.875, damageLimit);
        }
        return super.getProperties(player, armor, source, damage, slot);
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onEntityLivingFallEvent(final LivingFallEvent event) {
        if (IC2.platform.isSimulating() && event.getEntity() instanceof EntityLivingBase) {
            final EntityLivingBase entity = (EntityLivingBase)event.getEntity();
            final ItemStack armor = entity.func_184582_a(EntityEquipmentSlot.FEET);
            if (armor != null && armor.func_77973_b() == this) {
                final int fallDamage = (int)event.getDistance() - 3;
                if (fallDamage >= 8) {
                    return;
                }
                final double energyCost = this.getEnergyPerDamage() * fallDamage;
                if (energyCost <= ElectricItem.manager.getCharge(armor)) {
                    ElectricItem.manager.discharge(armor, energyCost, Integer.MAX_VALUE, true, false, false);
                    event.setCanceled(true);
                }
            }
        }
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        final NBTTagCompound nbtData = StackUtil.getOrCreateNbtData(stack);
        byte toggleTimer = nbtData.func_74771_c("toggleTimer");
        boolean ret = false;
        if (this.field_77881_a == EntityEquipmentSlot.HEAD) {
            IC2.platform.profilerStartSection("NanoHelmet");
            boolean Nightvision = nbtData.func_74767_n("Nightvision");
            short hubmode = nbtData.func_74765_d("HudMode");
            if (IC2.keyboard.isAltKeyDown(player) && IC2.keyboard.isModeSwitchKeyDown(player) && toggleTimer == 0) {
                toggleTimer = 10;
                Nightvision = !Nightvision;
                if (IC2.platform.isSimulating()) {
                    nbtData.func_74757_a("Nightvision", Nightvision);
                    if (Nightvision) {
                        IC2.platform.messagePlayer(player, "Nightvision enabled.", new Object[0]);
                    }
                    else {
                        IC2.platform.messagePlayer(player, "Nightvision disabled.", new Object[0]);
                    }
                }
            }
            if (IC2.keyboard.isAltKeyDown(player) && IC2.keyboard.isHudModeKeyDown(player) && toggleTimer == 0) {
                toggleTimer = 10;
                if (hubmode == HudMode.getMaxMode()) {
                    hubmode = 0;
                }
                else {
                    ++hubmode;
                }
                if (IC2.platform.isSimulating()) {
                    nbtData.func_74777_a("HudMode", hubmode);
                    IC2.platform.messagePlayer(player, Localization.translate(HudMode.getFromID(hubmode).getTranslationKey()), new Object[0]);
                }
            }
            if (IC2.platform.isSimulating() && toggleTimer > 0) {
                final NBTTagCompound nbtTagCompound = nbtData;
                final String s = "toggleTimer";
                --toggleTimer;
                nbtTagCompound.func_74774_a(s, toggleTimer);
            }
            if (Nightvision && IC2.platform.isSimulating() && ElectricItem.manager.use(stack, 1.0, (EntityLivingBase)player)) {
                final BlockPos pos = new BlockPos((int)Math.floor(player.field_70165_t), (int)Math.floor(player.field_70163_u), (int)Math.floor(player.field_70161_v));
                final int skylight = player.func_130014_f_().func_175671_l(pos);
                if (skylight > 8) {
                    IC2.platform.removePotion((EntityLivingBase)player, MobEffects.field_76439_r);
                    player.func_70690_d(new PotionEffect(MobEffects.field_76440_q, 100, 0, true, true));
                }
                else {
                    IC2.platform.removePotion((EntityLivingBase)player, MobEffects.field_76440_q);
                    player.func_70690_d(new PotionEffect(MobEffects.field_76439_r, 300, 0, true, true));
                }
                ret = true;
            }
            IC2.platform.profilerEndSection();
        }
        if (ret) {
            player.field_71069_bz.func_75142_b();
        }
    }
    
    @Override
    public double getDamageAbsorptionRatio() {
        return 0.9;
    }
    
    @Override
    public int getEnergyPerDamage() {
        return 5000;
    }
    
    @SideOnly(Side.CLIENT)
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
    
    @Override
    public boolean doesProvideHUD(final ItemStack stack) {
        return this.field_77881_a == EntityEquipmentSlot.HEAD && ElectricItem.manager.getCharge(stack) > 0.0;
    }
    
    @Override
    public HudMode getHudMode(final ItemStack stack) {
        return HudMode.getFromID(StackUtil.getOrCreateNbtData(stack).func_74765_d("HudMode"));
    }
}
