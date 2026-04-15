// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import blusunrize.immersiveengineering.common.gui.IESlot;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.minecraft.util.EnumHandSide;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.EnumAction;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import java.util.Iterator;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.SoundCategory;
import blusunrize.immersiveengineering.common.util.IESounds;
import blusunrize.immersiveengineering.common.util.IEDamageSources;
import net.minecraft.entity.EntityLiving;
import net.minecraft.potion.PotionEffect;
import blusunrize.immersiveengineering.common.util.IEPotions;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import blusunrize.immersiveengineering.common.util.inventory.IEItemStackHandler;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemArmor;
import net.minecraft.block.BlockDispenser;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import blusunrize.immersiveengineering.common.util.EnergyHelper;

public class ItemIEShield extends ItemUpgradeableTool implements EnergyHelper.IIEEnergyItem, IOBJModelCallback<ItemStack>
{
    public ItemIEShield() {
        super("shield", 1, "SHIELD", new String[0]);
        this.func_77656_e(1024);
        BlockDispenser.field_149943_a.func_82595_a((Object)this, (Object)ItemArmor.field_96605_cw);
    }
    
    @Override
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        if (!stack.func_190926_b()) {
            return (ICapabilityProvider)new IEItemStackHandler(stack) {
                final EnergyHelper.ItemEnergyStorage energyStorage = new EnergyHelper.ItemEnergyStorage(stack);
                final CapabilityShader.ShaderWrapper_Item shaders = new CapabilityShader.ShaderWrapper_Item("immersiveengineering:shield", stack);
                
                @Override
                public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
                    return capability == CapabilityEnergy.ENERGY || capability == CapabilityShader.SHADER_CAPABILITY || super.hasCapability(capability, facing);
                }
                
                @Override
                public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
                    if (capability == CapabilityEnergy.ENERGY) {
                        return (T)this.energyStorage;
                    }
                    if (capability == CapabilityShader.SHADER_CAPABILITY) {
                        return (T)this.shaders;
                    }
                    return super.getCapability(capability, facing);
                }
            };
        }
        return null;
    }
    
    @Override
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        if (slotChanged) {
            return true;
        }
        if (oldStack.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null) && newStack.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
            final CapabilityShader.ShaderWrapper wrapperOld = (CapabilityShader.ShaderWrapper)oldStack.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
            final CapabilityShader.ShaderWrapper wrapperNew = (CapabilityShader.ShaderWrapper)newStack.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
            if (!ItemStack.func_77989_b(wrapperOld.getShaderItem(), wrapperNew.getShaderItem())) {
                return true;
            }
        }
        return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        if (this.getMaxEnergyStored(stack) > 0) {
            final String stored = this.getEnergyStored(stack) + "/" + this.getMaxEnergyStored(stack);
            list.add(I18n.func_135052_a("desc.immersiveengineering.info.energyStored", new Object[] { stored }));
        }
    }
    
    @Override
    public void func_77663_a(final ItemStack stack, final World world, final Entity ent, final int slot, boolean inHand) {
        super.func_77663_a(stack, world, ent, slot, inHand);
        if (world.field_72995_K) {
            return;
        }
        if (ent instanceof EntityLivingBase) {
            inHand |= (((EntityLivingBase)ent).func_184586_b(EnumHand.OFF_HAND) == stack);
        }
        final boolean blocking = ent instanceof EntityLivingBase && ((EntityLivingBase)ent).func_184585_cz();
        if (!inHand || !blocking) {
            if (this.getUpgrades(stack).func_74764_b("flash_cooldown") && this.extractEnergy(stack, 20, true) == 20) {
                this.extractEnergy(stack, 20, false);
                int cooldown = this.getUpgrades(stack).func_74762_e("flash_cooldown");
                if (--cooldown <= 0) {
                    this.getUpgrades(stack).func_82580_o("flash_cooldown");
                }
                else {
                    this.getUpgrades(stack).func_74768_a("flash_cooldown", cooldown);
                }
            }
            if (this.getUpgrades(stack).func_74764_b("shock_cooldown") && this.extractEnergy(stack, 20, true) == 20) {
                this.extractEnergy(stack, 20, false);
                int cooldown = this.getUpgrades(stack).func_74762_e("shock_cooldown");
                if (--cooldown <= 0) {
                    this.getUpgrades(stack).func_82580_o("shock_cooldown");
                }
                else {
                    this.getUpgrades(stack).func_74768_a("shock_cooldown", cooldown);
                }
            }
        }
    }
    
    public boolean isShield(final ItemStack stack, @Nullable final EntityLivingBase entity) {
        return true;
    }
    
    public void hitShield(final ItemStack stack, final EntityPlayer player, final DamageSource source, final float amount, final LivingAttackEvent event) {
        if (this.getUpgrades(stack).func_74767_n("flash") && this.getUpgrades(stack).func_74762_e("flash_cooldown") <= 0) {
            final Vec3d look = player.func_70040_Z();
            final List<EntityLivingBase> targets = Utils.getTargetsInCone(player.func_130014_f_(), player.func_174791_d().func_178788_d(look), player.func_70040_Z().func_186678_a(9.0), 1.57079f, 0.5f);
            for (final EntityLivingBase t : targets) {
                if (!player.equals((Object)t)) {
                    t.func_70690_d(new PotionEffect(IEPotions.flashed, 100, 1));
                    if (!(t instanceof EntityLiving)) {
                        continue;
                    }
                    ((EntityLiving)t).func_70624_b((EntityLivingBase)null);
                }
            }
            this.getUpgrades(stack).func_74768_a("flash_cooldown", 40);
        }
        if (this.getUpgrades(stack).func_74767_n("shock") && this.getUpgrades(stack).func_74762_e("shock_cooldown") <= 0) {
            boolean b = false;
            if (event.getSource().func_76352_a() && event.getSource().func_76364_f() != null) {
                final Entity projectile = event.getSource().func_76364_f();
                projectile.func_70106_y();
                event.setCanceled(true);
                b = true;
            }
            if (event.getSource().func_76346_g() != null && event.getSource().func_76346_g() instanceof EntityLivingBase && event.getSource().func_76346_g().func_70068_e((Entity)player) < 4.0) {
                final IEDamageSources.ElectricDamageSource dmgsrc = IEDamageSources.causeTeslaDamage(1.0f, true);
                dmgsrc.apply(event.getSource().func_76346_g());
                b = true;
            }
            if (b) {
                this.getUpgrades(stack).func_74768_a("shock_cooldown", 40);
                player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, IESounds.spark, SoundCategory.BLOCKS, 2.5f, 0.5f + Utils.RAND.nextFloat());
            }
        }
    }
    
    public boolean func_82789_a(final ItemStack stack, final ItemStack material) {
        return Utils.compareToOreName(material, "ingotSteel");
    }
    
    @Override
    public int getMaxEnergyStored(final ItemStack container) {
        return (this.getUpgrades(container).func_74767_n("flash") || this.getUpgrades(container).func_74767_n("shock")) ? 1600 : 0;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 72000;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack itemstack = playerIn.func_184586_b(handIn);
        playerIn.func_184598_c(handIn);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.BLOCK;
    }
    
    @Override
    public boolean shouldRenderGroup(final ItemStack object, final String group) {
        if ("flash".equals(group)) {
            return this.getUpgrades(object).func_74767_n("flash");
        }
        return !"shock".equals(group) || this.getUpgrades(object).func_74767_n("shock");
    }
    
    @Override
    public Matrix4 handlePerspective(final ItemStack Object, final ItemCameraTransforms.TransformType cameraTransformType, final Matrix4 perspective, final EntityLivingBase entity) {
        if (entity != null && entity.func_184587_cr()) {
            if (entity.func_184600_cs() == EnumHand.MAIN_HAND == (entity.func_184591_cq() == EnumHandSide.RIGHT)) {
                if (cameraTransformType == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND) {
                    perspective.rotate(-0.15, 1.0, 0.0, 0.0).translate(-0.25, 0.5, -0.4375);
                }
                else if (cameraTransformType == ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND) {
                    perspective.rotate(0.52359, 1.0, 0.0, 0.0).rotate(0.78539, 0.0, 1.0, 0.0).translate(0.40625, -0.125, -0.125);
                }
            }
            else if (cameraTransformType == ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND) {
                perspective.rotate(0.15, 1.0, 0.0, 0.0).translate(0.25, 0.375, 0.4375);
            }
            else if (cameraTransformType == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND) {
                perspective.rotate(-0.52359, 1.0, 0.0, 0.0).rotate(0.78539, 0.0, 1.0, 0.0).translate(0.1875, 0.3125, 0.5625);
            }
        }
        return perspective;
    }
    
    @Override
    public boolean canModify(final ItemStack stack) {
        return true;
    }
    
    @Override
    public Slot[] getWorkbenchSlots(final Container container, final ItemStack stack) {
        final IItemHandler inv = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        return new Slot[] { (Slot)new IESlot.Upgrades(container, inv, 0, 80, 32, "SHIELD", stack, true), (Slot)new IESlot.Upgrades(container, inv, 1, 100, 32, "SHIELD", stack, true) };
    }
    
    @Override
    public int getSlotCount(final ItemStack stack) {
        return 2;
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return false;
    }
}
