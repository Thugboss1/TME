// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.tools;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import net.foxmcloud.draconicadditions.DAFeatures;
import net.minecraft.util.ActionResult;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import net.minecraftforge.common.capabilities.Capability;
import net.foxmcloud.draconicadditions.capabilities.ChaosInBloodProvider;
import net.foxmcloud.draconicadditions.capabilities.IChaosInBlood;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileChaosHolderBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.foxmcloud.draconicadditions.CommonMethods;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import java.util.ArrayList;
import java.util.List;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import com.brandon3055.draconicevolution.api.IInvCharge;
import com.brandon3055.draconicevolution.api.itemupgrade.IUpgradableItem;
import net.foxmcloud.draconicadditions.items.IChaosContainer;
import com.brandon3055.brandonscore.items.ItemEnergyBase;

public class ChaosContainer extends ItemEnergyBase implements IChaosContainer, IUpgradableItem, IInvCharge
{
    public ChaosContainer() {
        this.func_77625_d(1);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            subItems.add((Object)new ItemStack((Item)this));
            final ItemStack stack = new ItemStack((Item)this);
            this.setEnergy(stack, this.getCapacity(stack));
            this.addChaos(stack, this.getMaxChaos(stack));
            subItems.add((Object)stack);
        }
    }
    
    public int getMaxChaos(final ItemStack stack) {
        final int upgrade = UpgradeHelper.getUpgradeLevel(stack, "shieldCap");
        return ToolStats.CHAOS_CONTAINER_MAX_CHAOS * (upgrade + 1);
    }
    
    public int getCapacity(final ItemStack stack) {
        final int upgrade = UpgradeHelper.getUpgradeLevel(stack, "rfCap");
        return ToolStats.CHAOS_CONTAINER_MAX_RF * (upgrade + 1);
    }
    
    public int getMaxReceive(final ItemStack stack) {
        final int upgrade = UpgradeHelper.getUpgradeLevel(stack, "rfCap");
        return ToolStats.CHAOS_CONTAINER_MAX_TRANSFER * (upgrade + 1);
    }
    
    public int getMaxExtract(final ItemStack stack) {
        return this.getMaxChaos(stack) * ToolStats.CHAOS_CONTAINER_RF_PER_CHAOS * 2;
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return this.getChaos(stack) > 0;
    }
    
    public List<String> getValidUpgrades(final ItemStack stack) {
        return new ArrayList<String>() {
            {
                this.add("rfCap");
                this.add("shieldCap");
            }
        };
    }
    
    public int getMaxUpgradeLevel(final ItemStack stack, final String upgrade) {
        return 3;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!(entity instanceof EntityPlayer) || world.field_72995_K) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)entity;
        this.upkeep(player, stack, world);
    }
    
    public void upkeep(final EntityPlayer player, final ItemStack stack, final World world) {
        if (this.func_77636_d(stack) && !player.func_184812_l_()) {
            if (CommonMethods.cheatCheck(stack, world)) {
                ItemNBTHelper.setInteger(stack, "Energy", 0);
            }
            final int drainedRF = this.extractEnergy(stack, this.getChaos(stack) * ToolStats.CHAOS_CONTAINER_RF_PER_CHAOS, false);
            if (drainedRF != this.getChaos(stack) * ToolStats.CHAOS_CONTAINER_RF_PER_CHAOS) {
                final Vec3D pos = new Vec3D(player.field_70165_t, player.field_70163_u, player.field_70161_v);
                CommonMethods.explodeEntity(pos, world);
                player.func_70097_a(CommonMethods.chaosBurst, (float)this.getChaos(stack));
                player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.chaosContainer.explode", new Object[0]), true);
                stack.func_190918_g(1);
            }
        }
        else {
            CommonMethods.cheatCheck(stack, world);
        }
    }
    
    public boolean onDroppedByPlayer(final ItemStack stack, final EntityPlayer player) {
        if (this.getChaos(stack) > 0 && !player.func_184812_l_()) {
            player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.chaosContainer.cantdrop", new Object[0]), true);
            return false;
        }
        ItemNBTHelper.setLong(stack, "cheatCheck", 0L);
        return true;
    }
    
    public boolean onLeftClickEntity(final ItemStack stack, final EntityPlayer player, final Entity entity) {
        if (entity instanceof EntityLiving) {
            final EntityLiving ent = (EntityLiving)entity;
            if (this.getChaos(stack) > 0 && !ent.func_180431_b(CommonMethods.chaosBurst)) {
                final Vec3D pos = new Vec3D(ent.field_70165_t, ent.field_70163_u, ent.field_70161_v);
                CommonMethods.explodeEntity(pos, player.field_70170_p);
                if (!player.field_70170_p.field_72995_K) {
                    final float damage = Math.min((float)this.getChaos(stack), ent.func_110143_aJ());
                    entity.func_70097_a(CommonMethods.chaosBurst, damage);
                    this.removeChaos(stack, (int)Math.floor(damage));
                }
                return true;
            }
        }
        return false;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        if (world.func_175625_s(pos) instanceof TileChaosHolderBase) {
            final TileChaosHolderBase tileEntity = (TileChaosHolderBase)world.func_175625_s(pos);
            if (((ChaosContainer)stack.func_77973_b()).getChaos(stack) > 0 && tileEntity.chaos.value != tileEntity.getMaxChaos()) {
                final int chaosToRemove = Math.min(this.getMaxChaos(stack) - tileEntity.chaos.value, this.getChaos(stack));
                this.removeChaos(stack, chaosToRemove);
                final ManagedInt chaos = tileEntity.chaos;
                chaos.value += chaosToRemove;
            }
            else {
                final int chaosToAdd = Math.min(this.getMaxChaos(stack) - this.getChaos(stack), tileEntity.chaos.value);
                this.addChaos(stack, chaosToAdd);
                final ManagedInt chaos2 = tileEntity.chaos;
                chaos2.value -= chaosToAdd;
            }
            return EnumActionResult.SUCCESS;
        }
        final IChaosInBlood pCap = (IChaosInBlood)player.getCapability((Capability)ChaosInBloodProvider.PLAYER_CAP, (EnumFacing)null);
        if (pCap != null && player.func_70089_S() && pCap.getChaos() > 0.0f) {
            final ActionResult<ItemStack> result = this.func_77659_a(world, player, hand);
            stack = (ItemStack)result.func_188398_b();
            return result.func_188397_a();
        }
        return EnumActionResult.PASS;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final IChaosInBlood pCap = (IChaosInBlood)player.getCapability((Capability)ChaosInBloodProvider.PLAYER_CAP, (EnumFacing)null);
        if (pCap != null && player.func_70089_S() && pCap.getChaos() > 0.0f) {
            final int chaosToAdd = (int)(Math.min(pCap.getChaos(), 2.0f) * 4.0f);
            this.addChaos(stack, chaosToAdd);
            pCap.removeChaos(chaosToAdd / 4.0f);
            if (pCap.getChaos() <= 0.25) {
                final ItemStack chest = player.field_71071_by.func_70440_f(2);
                if (chest.func_77973_b() == DAFeatures.chaoticChest && ItemNBTHelper.getBoolean(chest, "injecting", false)) {
                    ItemNBTHelper.setBoolean(chest, "injecting", false);
                    player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.chaosInjection.failsafe", new Object[0]), true);
                }
            }
            else {
                player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.chaosContainer.charge", new Object[0]), true);
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        tooltip.add(this.getChaosInfo(stack));
        if (this.getMaxEnergyStored(stack) > 0) {
            tooltip.add(I18n.func_135052_a("info.da.shieldcharge.txt", new Object[0]) + ": " + this.getEnergyStored(stack) + " / " + this.getMaxEnergyStored(stack) + " RF");
        }
    }
    
    public boolean canCharge(final ItemStack stack, final EntityPlayer player) {
        return true;
    }
}
