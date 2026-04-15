// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.handlers;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.IInventory;
import com.brandon3055.brandonscore.utils.InventoryUtils;
import com.brandon3055.draconicevolution.items.tools.WyvernBow;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.DEFeatures;
import java.util.Random;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import com.brandon3055.draconicevolution.entity.EntityCustomArrow;
import cofh.redstoneflux.api.IEnergyContainerItem;
import net.minecraft.util.EnumActionResult;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class BowHandler
{
    public static ActionResult<ItemStack> onBowRightClick(final ItemStack stack, final World world, final EntityPlayer player, final EnumHand hand) {
        final BowProperties properties = new BowProperties(stack, player);
        if (properties.canFire()) {
            final ActionResult<ItemStack> ret = (ActionResult<ItemStack>)ForgeEventFactory.onArrowNock(stack, world, player, hand, true);
            if (ret != null) {
                return ret;
            }
            player.func_184598_c(hand);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public static void onBowUsingTick(final ItemStack stack, final EntityPlayer player, final int count) {
        final BowProperties properties = new BowProperties(stack, player);
        final int j = 72000 - count;
        if (properties.autoFire && j >= properties.getDrawTicks()) {
            player.func_184597_cx();
        }
    }
    
    public static void onPlayerStoppedUsingBow(final ItemStack stack, final World world, final EntityPlayer player, final int timeLeft) {
        final BowProperties properties = new BowProperties(stack, player);
        if (!properties.canFire() || !(stack.func_77973_b() instanceof IEnergyContainerItem)) {
            return;
        }
        int charge = stack.func_77988_m() - timeLeft;
        charge = ForgeEventFactory.onArrowLoose(stack, world, player, charge, true);
        if (charge < 0) {
            return;
        }
        final float drawArrowSpeedModifier = Math.min(charge / (float)properties.getDrawTicks(), 1.0f);
        if (drawArrowSpeedModifier < 0.1) {
            return;
        }
        final float velocity = properties.arrowSpeed * drawArrowSpeedModifier * 3.0f;
        final EntityCustomArrow customArrow = new EntityCustomArrow(properties, world, (EntityLivingBase)player);
        customArrow.func_184547_a((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, velocity, 1.0f);
        customArrow.bowProperties = properties;
        if (drawArrowSpeedModifier == 1.0f) {
            customArrow.func_70243_d(true);
        }
        if (properties.consumeArrowAndEnergy()) {
            customArrow.field_70251_a = EntityArrow.PickupStatus.ALLOWED;
        }
        else {
            customArrow.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
        }
        if (!world.field_72995_K) {
            world.func_72838_d((Entity)customArrow);
        }
        world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187737_v, SoundCategory.NEUTRAL, 1.0f, 1.0f / (world.field_73012_v.nextFloat() * 0.4f + 1.2f) + (drawArrowSpeedModifier + velocity / 40.0f) * 0.5f);
    }
    
    public static void enderShot(final ItemStack stack, final World world, final EntityPlayer player, final int count, final Random itemRand, final float pullSpeedModifier, final float speedModifier, final float soundPitchModifier, final int minRelease) {
    }
    
    public static class BowProperties
    {
        public ItemStack bow;
        public EntityPlayer player;
        public float arrowDamage;
        public float arrowSpeed;
        public float explosionPower;
        public float shockWavePower;
        public float zoomModifier;
        private int drawTimeReduction;
        public boolean autoFire;
        public boolean energyBolt;
        public String cantFireMessage;
        
        public BowProperties() {
            this.arrowDamage = 0.0f;
            this.arrowSpeed = 0.0f;
            this.explosionPower = 0.0f;
            this.shockWavePower = 0.0f;
            this.zoomModifier = 0.0f;
            this.drawTimeReduction = 0;
            this.autoFire = false;
            this.energyBolt = false;
            this.cantFireMessage = null;
            this.bow = new ItemStack((Item)DEFeatures.wyvernBow);
            this.player = null;
        }
        
        public BowProperties(final ItemStack bow, final EntityPlayer player) {
            this.arrowDamage = 0.0f;
            this.arrowSpeed = 0.0f;
            this.explosionPower = 0.0f;
            this.shockWavePower = 0.0f;
            this.zoomModifier = 0.0f;
            this.drawTimeReduction = 0;
            this.autoFire = false;
            this.energyBolt = false;
            this.cantFireMessage = null;
            this.bow = bow;
            this.player = player;
            this.updateValues();
        }
        
        public int calculateEnergyCost() {
            this.updateValues();
            double rfCost = 80.0;
            rfCost *= 1.0f + this.arrowDamage;
            rfCost *= (1.0f + this.arrowSpeed) * (1.0f + this.arrowSpeed) * (1.0f + this.arrowSpeed);
            rfCost *= 1.0f + this.explosionPower * 20.0f;
            rfCost *= 1.0f + this.shockWavePower * 10.0f;
            if (this.energyBolt) {
                rfCost *= 30.0;
            }
            return (int)rfCost;
        }
        
        public boolean canFire() {
            this.updateValues();
            final ItemStack ammo = new ItemStack(Items.field_151032_g);
            if (this.player == null) {
                return false;
            }
            if (!(this.bow.func_77973_b() instanceof IEnergyContainerItem)) {
                this.cantFireMessage = "[Error] This bow is not a valid energy container (This is a bug, Please report on the Draconic Evolution github)";
                return false;
            }
            if (!this.energyBolt && this.shockWavePower > 0.0f) {
                this.cantFireMessage = "msg.de.shockWaveForEnergyBoltsOnly.txt";
                return false;
            }
            if (this.energyBolt && this.explosionPower > 0.0f) {
                this.cantFireMessage = "msg.de.explosiveNotForEnergyBolts.txt";
                return false;
            }
            if (this.calculateEnergyCost() > ((IEnergyContainerItem)this.bow.func_77973_b()).getEnergyStored(this.bow) && !this.player.field_71075_bZ.field_75098_d) {
                this.cantFireMessage = "msg.de.insufficientPowerToFire.txt";
                return false;
            }
            if (!this.energyBolt && !this.player.field_71071_by.func_70431_c(ammo) && EnchantmentHelper.func_77506_a(Enchantment.func_180305_b("infinity"), this.bow) == 0 && !this.player.field_71075_bZ.field_75098_d) {
                this.cantFireMessage = "msg.de.outOfArrows.txt";
                return false;
            }
            this.cantFireMessage = null;
            return true;
        }
        
        private void updateValues() {
            this.arrowDamage = (float)ToolConfigHelper.getDoubleField("bowArrowDamage", this.bow);
            this.arrowSpeed = 1.0f + ToolConfigHelper.getIntegerField("bowArrowSpeedModifier", this.bow) / 100.0f;
            this.explosionPower = (float)ToolConfigHelper.getDoubleField("bowExplosionPower", this.bow);
            this.shockWavePower = (float)ToolConfigHelper.getDoubleField("bowShockPower", this.bow);
            this.drawTimeReduction = UpgradeHelper.getUpgradeLevel(this.bow, "drawSpeed");
            this.zoomModifier = ToolConfigHelper.getIntegerField("bowZoomModifier", this.bow) / 100.0f;
            this.autoFire = ToolConfigHelper.getBooleanField("bowAutoFire", this.bow);
            this.energyBolt = ToolConfigHelper.getBooleanField("bowFireArrow", this.bow);
        }
        
        public int getDrawTicks() {
            final int reduction = Math.min(this.drawTimeReduction, 4);
            final double d = reduction * reduction * reduction * 0.25;
            return (int)(20.0 / (1.0 + d));
        }
        
        public boolean consumeArrowAndEnergy() {
            if (!this.player.field_71075_bZ.field_75098_d) {
                ((WyvernBow)this.bow.func_77973_b()).modifyEnergy(this.bow, -this.calculateEnergyCost());
            }
            if (!this.energyBolt && EnchantmentHelper.func_77506_a(Enchantment.func_180305_b("infinity"), this.bow) == 0 && !this.player.field_71075_bZ.field_75098_d) {
                InventoryUtils.consumeStack(new ItemStack(Items.field_151032_g), (IInventory)this.player.field_71071_by);
                return true;
            }
            return false;
        }
        
        public void writeToNBT(final NBTTagCompound compound) {
            compound.func_74776_a("ArrowDamage", this.arrowDamage);
            compound.func_74776_a("ArrowExplosive", this.explosionPower);
            compound.func_74776_a("ArrowShock", this.shockWavePower);
            compound.func_74757_a("ArrowEnergy", this.energyBolt);
        }
        
        public void readFromNBT(final NBTTagCompound compound) {
            this.arrowDamage = compound.func_74760_g("ArrowDamage");
            this.explosionPower = compound.func_74760_g("ArrowExplosive");
            this.shockWavePower = compound.func_74760_g("ArrowShock");
            this.energyBolt = compound.func_74767_n("ArrowEnergy");
        }
    }
}
