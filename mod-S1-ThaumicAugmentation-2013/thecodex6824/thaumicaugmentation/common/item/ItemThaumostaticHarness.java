// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraft.nbt.NBTBase;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import thecodex6824.thaumicaugmentation.common.capability.provider.CapabilityProviderHarness;
import thecodex6824.thaumicaugmentation.api.entity.PlayerMovementAbilityManager;
import baubles.api.cap.BaubleItem;
import baubles.api.BaubleType;
import net.minecraft.entity.EntityLivingBase;
import thaumcraft.api.items.RechargeHelper;
import thecodex6824.thaumicaugmentation.api.augment.AugmentableItem;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.api.augment.builder.IThaumostaticHarnessAugment;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Optional;
import vazkii.botania.api.item.IPhantomInkable;
import thaumcraft.api.items.IRechargable;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

@Optional.Interface(iface = "vazkii.botania.api.item.IPhantomInkable", modid = "botania")
public class ItemThaumostaticHarness extends ItemTABase implements IRechargable, IPhantomInkable
{
    protected static final int DEFAULT_VIS_CAPACITY = 200;
    protected static final int DEFAULT_VIS_COST = 2;
    protected static final float DEFAULT_FLY_SPEED = 0.05f;
    
    public ItemThaumostaticHarness() {
        super(new String[0]);
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    protected static int getHarnessVisCapacity(final ItemStack stack) {
        final IAugmentableItem item = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
        if (item != null) {
            final IAugment aug = (IAugment)item.getAugment(0).getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug instanceof IThaumostaticHarnessAugment) {
                return ((IThaumostaticHarnessAugment)aug).getVisCapacity();
            }
        }
        return 200;
    }
    
    protected static int getHarnessVisCost(final ItemStack stack, final EntityPlayer player) {
        final IAugmentableItem item = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
        if (item != null) {
            final IAugment aug = (IAugment)item.getAugment(0).getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug instanceof IThaumostaticHarnessAugment) {
                return ((IThaumostaticHarnessAugment)aug).getVisCostPerThreeSeconds(player);
            }
        }
        return 2;
    }
    
    protected static float getHarnessFlySpeed(final ItemStack stack, final EntityPlayer player) {
        final IAugmentableItem item = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
        if (item != null) {
            final IAugment aug = (IAugment)item.getAugment(0).getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug instanceof IThaumostaticHarnessAugment) {
                return ((IThaumostaticHarnessAugment)aug).getFlySpeed(player);
            }
        }
        return 0.05f;
    }
    
    protected static void applyHarnessDrift(final ItemStack stack, final EntityPlayer player) {
        final IAugmentableItem item = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
        if (item != null) {
            final IAugment aug = (IAugment)item.getAugment(0).getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug instanceof IThaumostaticHarnessAugment) {
                ((IThaumostaticHarnessAugment)aug).applyDrift(player);
                return;
            }
        }
        player.field_70159_w *= 1.0149999856948853;
        player.field_70181_x *= 1.0149999856948853;
        player.field_70179_y *= 1.0149999856948853;
    }
    
    protected static boolean allowSprintFlying(final ItemStack stack, final EntityPlayer player) {
        final IAugmentableItem item = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
        if (item != null) {
            final IAugment aug = (IAugment)item.getAugment(0).getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug instanceof IThaumostaticHarnessAugment) {
                return ((IThaumostaticHarnessAugment)aug).shouldAllowSprintFly(player);
            }
        }
        return false;
    }
    
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        final CapabilityProviderHarness provider = new CapabilityProviderHarness(new AugmentableItem(1) {
            @Override
            public boolean isAugmentAcceptable(final ItemStack augment, final int slot) {
                return augment.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null) instanceof IThaumostaticHarnessAugment;
            }
            
            @Override
            public void setAugment(final ItemStack augment, final int slot) {
                super.setAugment(augment, slot);
                final int difference = RechargeHelper.getCharge(stack) - ItemThaumostaticHarness.getHarnessVisCapacity(stack);
                if (difference > 0) {
                    RechargeHelper.consumeCharge(stack, (EntityLivingBase)null, difference);
                }
            }
            
            @Override
            public ItemStack[] setAllAugments(final ItemStack[] augs) {
                final ItemStack[] ret = super.setAllAugments(augs);
                final int difference = RechargeHelper.getCharge(stack) - ItemThaumostaticHarness.getHarnessVisCapacity(stack);
                if (difference > 0) {
                    RechargeHelper.consumeCharge(stack, (EntityLivingBase)null, difference);
                }
                return ret;
            }
        }, new BaubleItem(BaubleType.BODY) {
            public void onEquipped(final ItemStack itemstack, final EntityLivingBase entity) {
                if (!entity.field_70170_p.field_72995_K && entity instanceof EntityPlayer) {
                    final EntityPlayer player = (EntityPlayer)entity;
                    final int cost = ItemThaumostaticHarness.getHarnessVisCost(itemstack, player);
                    final float speed = ItemThaumostaticHarness.getHarnessFlySpeed(itemstack, player);
                    if (RechargeHelper.getCharge(itemstack) >= cost) {
                        PlayerMovementAbilityManager.recordFlyState(player);
                        player.field_71075_bZ.field_75101_c = true;
                        if (player.field_70170_p.field_72995_K) {
                            player.field_71075_bZ.field_75096_f = speed;
                        }
                        player.func_71016_p();
                    }
                }
            }
            
            public void onWornTick(final ItemStack itemstack, final EntityLivingBase entity) {
                if (entity instanceof EntityPlayer) {
                    final EntityPlayer player = (EntityPlayer)entity;
                    final int cost = ItemThaumostaticHarness.getHarnessVisCost(itemstack, player);
                    if (player.field_71075_bZ.field_75100_b) {
                        int current = 0;
                        if (stack.func_77942_o() && stack.func_77978_p().func_150297_b("energyRemaining", 3)) {
                            current = stack.func_77978_p().func_74762_e("energyRemaining");
                        }
                        else if (!stack.func_77942_o()) {
                            stack.func_77982_d(new NBTTagCompound());
                        }
                        if (current > 0) {
                            --current;
                        }
                        if (current <= 0 && RechargeHelper.consumeCharge(stack, (EntityLivingBase)player, cost)) {
                            current = 60;
                        }
                        else if (current <= 0 && !player.field_70170_p.field_72995_K && !PlayerMovementAbilityManager.popAndApplyFlyState(player)) {
                            if (!player.func_184812_l_() && !player.func_175149_v()) {
                                player.field_71075_bZ.field_75101_c = false;
                                player.field_71075_bZ.field_75100_b = false;
                            }
                            player.field_71075_bZ.field_75096_f = 0.05f;
                            player.func_71016_p();
                        }
                        stack.func_77978_p().func_74768_a("energyRemaining", current);
                        if (player.field_71075_bZ.field_75100_b && player.func_70051_ag() && !ItemThaumostaticHarness.allowSprintFlying(stack, player)) {
                            player.func_70031_b(false);
                        }
                        if (player.field_71075_bZ.field_75100_b) {
                            ItemThaumostaticHarness.applyHarnessDrift(stack, player);
                        }
                    }
                    else if (!player.field_70170_p.field_72995_K && RechargeHelper.getCharge(itemstack) < cost) {
                        if (!PlayerMovementAbilityManager.popAndApplyFlyState(player)) {
                            if (!player.func_184812_l_() && !player.func_175149_v()) {
                                player.field_71075_bZ.field_75101_c = false;
                                player.field_71075_bZ.field_75100_b = false;
                            }
                            player.field_71075_bZ.field_75096_f = 0.05f;
                            player.func_71016_p();
                        }
                    }
                    else if (!player.field_70170_p.field_72995_K && !player.field_71075_bZ.field_75101_c) {
                        PlayerMovementAbilityManager.recordFlyState(player);
                        player.field_71075_bZ.field_75101_c = true;
                        player.field_71075_bZ.field_75096_f = ItemThaumostaticHarness.getHarnessFlySpeed(itemstack, player);
                        player.func_71016_p();
                    }
                }
            }
            
            public void onUnequipped(final ItemStack itemstack, final EntityLivingBase entity) {
                if (!entity.field_70170_p.field_72995_K && entity instanceof EntityPlayer) {
                    final EntityPlayer player = (EntityPlayer)entity;
                    if (!PlayerMovementAbilityManager.popAndApplyFlyState(player)) {
                        if (!player.func_184812_l_() && !player.func_175149_v()) {
                            player.field_71075_bZ.field_75101_c = false;
                            player.field_71075_bZ.field_75100_b = false;
                        }
                        player.field_71075_bZ.field_75096_f = 0.05f;
                        player.func_71016_p();
                    }
                }
            }
        });
        if (nbt != null && nbt.func_150297_b("Parent", 10)) {
            provider.deserializeNBT(nbt.func_74775_l("Parent"));
        }
        return (ICapabilityProvider)provider;
    }
    
    public int getMaxCharge(final ItemStack stack, final EntityLivingBase entity) {
        if (entity instanceof EntityPlayer && ((EntityPlayer)entity).field_71075_bZ.field_75100_b) {
            return RechargeHelper.getCharge(stack);
        }
        return getHarnessVisCapacity(stack);
    }
    
    public IRechargable.EnumChargeDisplay showInHud(final ItemStack arg0, final EntityLivingBase arg1) {
        return IRechargable.EnumChargeDisplay.PERIODIC;
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ARCANE;
    }
    
    @Optional.Method(modid = "botania")
    public boolean hasPhantomInk(final ItemStack stack) {
        return stack.func_77942_o() && stack.func_77978_p().func_74767_n("phantomInk");
    }
    
    @Optional.Method(modid = "botania")
    public void setPhantomInk(final ItemStack stack, final boolean ink) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74757_a("phantomInk", ink);
    }
    
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        final NBTTagCompound tag = new NBTTagCompound();
        if (stack.func_77942_o()) {
            final NBTTagCompound item = stack.func_77978_p().func_74737_b();
            if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT && !ThaumicAugmentation.proxy.isSingleplayer()) {
                item.func_82580_o("cap");
            }
            tag.func_74782_a("item", (NBTBase)item);
        }
        tag.func_74782_a("cap", (NBTBase)((AugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)).serializeNBT());
        return tag;
    }
    
    public void readNBTShareTag(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        if (nbt != null) {
            if (nbt.func_150297_b("cap", 10)) {
                ((AugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)).deserializeNBT(nbt.func_74775_l("cap"));
            }
            if (nbt.func_150297_b("item", 10)) {
                stack.func_77982_d(nbt.func_74775_l("item"));
            }
            else if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
                nbt.func_82580_o("cap");
                if (!nbt.func_82582_d()) {
                    stack.func_77982_d(nbt);
                }
            }
            if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT && !ThaumicAugmentation.proxy.isSingleplayer()) {
                if (!stack.func_77942_o()) {
                    stack.func_77982_d(new NBTTagCompound());
                }
                stack.func_77978_p().func_74782_a("cap", (NBTBase)nbt.func_74775_l("cap"));
            }
        }
    }
}
