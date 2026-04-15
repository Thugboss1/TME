// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.common.model.TRSRTransformation;
import java.util.Optional;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.HashSet;
import blusunrize.immersiveengineering.api.tool.RailgunHandler;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.common.entities.EntityRailgunShot;
import org.apache.commons.lang3.tuple.Triple;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.shader.ShaderCase;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.api.shader.ShaderRegistry;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.SoundCategory;
import blusunrize.immersiveengineering.common.util.IESounds;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumHandSide;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.EnumAction;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraftforge.energy.CapabilityEnergy;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.common.util.inventory.IEItemStackHandler;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.Capability;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.gui.IESlot;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import blusunrize.immersiveengineering.api.tool.ITool;
import blusunrize.immersiveengineering.api.tool.ZoomHandler;
import blusunrize.immersiveengineering.common.util.EnergyHelper;

public class ItemRailgun extends ItemUpgradeableTool implements EnergyHelper.IIEEnergyItem, ZoomHandler.IZoomTool, ITool, IOBJModelCallback<ItemStack>
{
    float[] zoomSteps;
    
    public ItemRailgun() {
        super("railgun", 1, "RAILGUN", new String[0]);
        this.zoomSteps = new float[] { 0.1f, 0.15625f, 0.2f, 0.25f, 0.3125f, 0.4f, 0.5f, 0.625f };
    }
    
    @Override
    public int getSlotCount(final ItemStack stack) {
        return 3;
    }
    
    @Override
    public Slot[] getWorkbenchSlots(final Container container, final ItemStack stack) {
        final IItemHandler inv = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        return new Slot[] { (Slot)new IESlot.Upgrades(container, inv, 0, 80, 32, "RAILGUN", stack, true), (Slot)new IESlot.Upgrades(container, inv, 1, 100, 32, "RAILGUN", stack, true) };
    }
    
    @Override
    public boolean canModify(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void recalculateUpgrades(final ItemStack stack) {
        super.recalculateUpgrades(stack);
        if (this.getEnergyStored(stack) > this.getMaxEnergyStored(stack)) {
            ItemNBTHelper.setInt(stack, "energy", this.getMaxEnergyStored(stack));
        }
    }
    
    @Override
    public void clearUpgrades(final ItemStack stack) {
        super.clearUpgrades(stack);
        if (this.getEnergyStored(stack) > this.getMaxEnergyStored(stack)) {
            ItemNBTHelper.setInt(stack, "energy", this.getMaxEnergyStored(stack));
        }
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
    
    @Override
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        if (!stack.func_190926_b()) {
            return (ICapabilityProvider)new IEItemStackHandler(stack) {
                final EnergyHelper.ItemEnergyStorage energyStorage = new EnergyHelper.ItemEnergyStorage(stack);
                final CapabilityShader.ShaderWrapper_Item shaders = new CapabilityShader.ShaderWrapper_Item("immersiveengineering:railgun", stack);
                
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
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        final String stored = this.getEnergyStored(stack) + "/" + this.getMaxEnergyStored(stack);
        list.add(I18n.func_135052_a("desc.immersiveengineering.info.energyStored", new Object[] { stored }));
    }
    
    @Override
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack);
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public EnumAction func_77661_b(final ItemStack p_77661_1_) {
        return EnumAction.NONE;
    }
    
    private EnumHandSide getActiveSide(final EntityLivingBase user) {
        EnumHandSide ret = user.func_184591_cq();
        if (user.func_184600_cs() != EnumHand.MAIN_HAND) {
            ret = ((ret == EnumHandSide.LEFT) ? EnumHandSide.RIGHT : EnumHandSide.LEFT);
        }
        return ret;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        int energy = Config.IEConfig.Tools.railgun_consumption;
        final float energyMod = 1.0f + this.getUpgrades(stack).func_74760_g("consumption");
        energy *= (int)energyMod;
        if (this.extractEnergy(stack, energy, true) == energy && !findAmmo(player).func_190926_b()) {
            player.func_184598_c(hand);
            player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, (this.getChargeTime(stack) <= 20) ? IESounds.chargeFast : IESounds.chargeSlow, SoundCategory.PLAYERS, 1.5f, 1.0f);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase user, final int count) {
        final int inUse = this.func_77626_a(stack) - count;
        if (inUse > this.getChargeTime(stack) && inUse % 20 == user.func_70681_au().nextInt(20)) {
            user.field_70170_p.func_184148_a((EntityPlayer)null, user.field_70165_t, user.field_70163_u, user.field_70161_v, IESounds.spark, SoundCategory.PLAYERS, 0.8f + 0.2f * user.func_70681_au().nextFloat(), 0.5f + 0.5f * user.func_70681_au().nextFloat());
            final Triple<ItemStack, ShaderRegistry.ShaderRegistryEntry, ShaderCase> shader = ShaderRegistry.getStoredShaderAndCase(stack);
            if (shader != null) {
                final Vec3d pos = Utils.getLivingFrontPos(user, 0.4375, user.field_70131_O * 0.75, this.getActiveSide(user), false, 1.0f);
                ((ShaderRegistry.ShaderRegistryEntry)shader.getMiddle()).getEffectFunction().execute(user.field_70170_p, (ItemStack)shader.getLeft(), stack, ((ShaderCase)shader.getRight()).getShaderType(), pos, null, 0.0625f);
            }
        }
    }
    
    public void func_77615_a(final ItemStack stack, final World world, final EntityLivingBase user, final int timeLeft) {
        if (user instanceof EntityPlayer) {
            final int inUse = this.func_77626_a(stack) - timeLeft;
            ItemNBTHelper.remove(stack, "inUse");
            if (inUse < this.getChargeTime(stack)) {
                return;
            }
            int energy = Config.IEConfig.Tools.railgun_consumption;
            final float energyMod = 1.0f + this.getUpgrades(stack).func_74760_g("consumption");
            energy *= (int)energyMod;
            if (this.extractEnergy(stack, energy, true) == energy) {
                final ItemStack ammo = findAmmo((EntityPlayer)user);
                if (!ammo.func_190926_b()) {
                    final Vec3d vec = user.func_70040_Z();
                    final float speed = 20.0f;
                    final EntityRailgunShot shot = new EntityRailgunShot(user.field_70170_p, user, vec.field_72450_a * speed, vec.field_72448_b * speed, vec.field_72449_c * speed, Utils.copyStackWithAmount(ammo, 1));
                    ammo.func_190918_g(1);
                    if (ammo.func_190916_E() <= 0) {
                        ((EntityPlayer)user).field_71071_by.func_184437_d(ammo);
                    }
                    user.field_70170_p.func_184148_a((EntityPlayer)null, user.field_70165_t, user.field_70163_u, user.field_70161_v, IESounds.railgunFire, SoundCategory.PLAYERS, 1.0f, 0.5f + 0.5f * user.func_70681_au().nextFloat());
                    this.extractEnergy(stack, energy, false);
                    if (!world.field_72995_K) {
                        user.field_70170_p.func_72838_d((Entity)shot);
                    }
                    final Triple<ItemStack, ShaderRegistry.ShaderRegistryEntry, ShaderCase> shader = ShaderRegistry.getStoredShaderAndCase(stack);
                    if (shader != null) {
                        final Vec3d pos = Utils.getLivingFrontPos(user, 0.75, user.field_70131_O * 0.75, this.getActiveSide(user), false, 1.0f);
                        ((ShaderRegistry.ShaderRegistryEntry)shader.getMiddle()).getEffectFunction().execute(world, (ItemStack)shader.getLeft(), stack, ((ShaderCase)shader.getRight()).getShaderType(), pos, user.func_70040_Z(), 0.125f);
                    }
                }
            }
        }
    }
    
    public static ItemStack findAmmo(final EntityPlayer player) {
        if (isAmmo(player.func_184586_b(EnumHand.OFF_HAND))) {
            return player.func_184586_b(EnumHand.OFF_HAND);
        }
        if (isAmmo(player.func_184586_b(EnumHand.MAIN_HAND))) {
            return player.func_184586_b(EnumHand.MAIN_HAND);
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack itemstack = player.field_71071_by.func_70301_a(i);
            if (isAmmo(itemstack)) {
                return itemstack;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static boolean isAmmo(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        final RailgunHandler.RailgunProjectileProperties prop = RailgunHandler.getProjectileProperties(stack);
        return prop != null;
    }
    
    public int getChargeTime(final ItemStack railgun) {
        return (int)(40.0f / (1.0f + this.getUpgrades(railgun).func_74760_g("speed")));
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 72000;
    }
    
    @Override
    public void removeFromWorkbench(final EntityPlayer player, final ItemStack stack) {
    }
    
    @Override
    public int getMaxEnergyStored(final ItemStack container) {
        return 1600;
    }
    
    public String[] compileRender(final ItemStack stack) {
        final HashSet<String> render = new HashSet<String>();
        render.add("frame");
        render.add("barrel");
        render.add("grip");
        render.add("capacitors");
        render.add("sled");
        render.add("wires");
        final NBTTagCompound upgrades = this.getUpgrades(stack);
        if (upgrades.func_74769_h("speed") > 0.0) {
            render.add("upgrade_speed");
        }
        if (upgrades.func_74767_n("scope")) {
            render.add("upgrade_scope");
        }
        return render.toArray(new String[render.size()]);
    }
    
    @Override
    public boolean canZoom(final ItemStack stack, final EntityPlayer player) {
        return this.getUpgrades(stack).func_74767_n("scope");
    }
    
    @Override
    public float[] getZoomSteps(final ItemStack stack, final EntityPlayer player) {
        return this.zoomSteps;
    }
    
    @Override
    public boolean isTool(final ItemStack item) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldRenderGroup(final ItemStack stack, final String group) {
        if (group.equals("upgrade_scope")) {
            return this.getUpgrades(stack).func_74767_n("scope");
        }
        return !group.equals("upgrade_speed") || this.getUpgrades(stack).func_74769_h("speed") > 0.0;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Optional<TRSRTransformation> applyTransformations(final ItemStack stack, final String group, final Optional<TRSRTransformation> transform) {
        return transform;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Matrix4 handlePerspective(final ItemStack stack, final ItemCameraTransforms.TransformType cameraTransformType, final Matrix4 perspective, final EntityLivingBase entity) {
        return perspective;
    }
}
