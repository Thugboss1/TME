// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import net.minecraft.nbt.NBTBase;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraftforge.oredict.OreDictionary;
import thaumcraft.api.items.ItemsTC;
import thecodex6824.thaumicaugmentation.common.capability.provider.CapabilityProviderHarness;
import thaumcraft.api.items.RechargeHelper;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.common.event.AugmentEventHandler;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.cap.BaubleItem;
import baubles.api.BaubleType;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import thecodex6824.thaumicaugmentation.api.augment.builder.IElytraHarnessAugment;
import thecodex6824.thaumicaugmentation.api.augment.AugmentableItem;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Optional;
import vazkii.botania.api.item.IPhantomInkable;
import thaumcraft.api.items.IRechargable;
import thecodex6824.thaumicaugmentation.common.item.trait.IElytraCompat;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

@Optional.Interface(iface = "vazkii.botania.api.item.IPhantomInkable", modid = "botania")
public class ItemElytraHarness extends ItemTABase implements IElytraCompat, IRechargable, IPhantomInkable
{
    protected static final int VIS_MAX = 50;
    
    public ItemElytraHarness() {
        super(new String[0]);
        this.func_77625_d(1);
        this.func_77627_a(true);
        this.func_77656_e(221);
    }
    
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        final CapabilityProviderHarness provider = new CapabilityProviderHarness(new AugmentableItem(2) {
            @Override
            public boolean isAugmentAcceptable(final ItemStack augment, final int slot) {
                if (!(augment.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null) instanceof IElytraHarnessAugment)) {
                    return false;
                }
                if (((IElytraHarnessAugment)augment.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null)).isCosmetic()) {
                    for (final ItemStack stack : this.getAllAugments()) {
                        if (!stack.func_190926_b()) {
                            final IAugment aug = (IAugment)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
                            if (aug instanceof IElytraHarnessAugment && ((IElytraHarnessAugment)aug).isCosmetic()) {
                                return false;
                            }
                        }
                    }
                }
                else {
                    for (final ItemStack stack : this.getAllAugments()) {
                        if (!stack.func_190926_b()) {
                            final IAugment aug = (IAugment)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
                            if (aug instanceof IElytraHarnessAugment && !((IElytraHarnessAugment)aug).isCosmetic()) {
                                return false;
                            }
                        }
                    }
                }
                return true;
            }
        }, new BaubleItem(BaubleType.BODY) {
            protected boolean sync;
            
            public void onEquipped(final ItemStack itemstack, final EntityLivingBase player) {
                AugmentEventHandler.onEquipmentChange(player);
                this.sync = true;
            }
            
            public void onUnequipped(final ItemStack itemstack, final EntityLivingBase player) {
                AugmentEventHandler.onEquipmentChange(player);
            }
            
            public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
                if (!entity.field_70170_p.field_72995_K) {
                    if (!(entity instanceof EntityPlayer) || (!((EntityPlayer)entity).func_184812_l_() && (entity.field_184629_bo + 1) % 20 == 0)) {
                        if (RechargeHelper.getCharge(stack) > 0) {
                            RechargeHelper.consumeCharge(stack, entity, 1);
                        }
                        else if (stack.func_77952_i() < stack.func_77958_k() - 1) {
                            stack.func_77972_a(1, entity);
                            this.sync = true;
                        }
                    }
                    if (entity.field_70173_aa % 60 == 0 && entity.field_70122_E && stack.func_77952_i() > 0) {
                        stack.func_77964_b(stack.func_77952_i() - 1);
                        this.sync = true;
                    }
                }
            }
            
            public boolean willAutoSync(final ItemStack itemstack, final EntityLivingBase player) {
                final boolean res = this.sync;
                this.sync = false;
                return res;
            }
        });
        if (nbt != null && nbt.func_150297_b("Parent", 10)) {
            provider.deserializeNBT(nbt.func_74775_l("Parent"));
        }
        return (ICapabilityProvider)provider;
    }
    
    public int getMaxCharge(final ItemStack stack, final EntityLivingBase entity) {
        if (entity != null && !entity.field_70122_E) {
            return RechargeHelper.getCharge(stack);
        }
        return 50;
    }
    
    public IRechargable.EnumChargeDisplay showInHud(final ItemStack arg0, final EntityLivingBase arg1) {
        return IRechargable.EnumChargeDisplay.PERIODIC;
    }
    
    @Override
    public boolean allowElytraFlight(final EntityPlayer wearer, final ItemStack stack) {
        return RechargeHelper.getCharge(stack) > 0 || stack.func_77952_i() < stack.func_77958_k() - 1;
    }
    
    public boolean func_82789_a(final ItemStack toRepair, final ItemStack repair) {
        return toRepair.func_77952_i() > 0 && !repair.func_190926_b() && OreDictionary.itemMatches(new ItemStack(ItemsTC.ingots, 1, 1), repair, false);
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
            tag.func_74782_a("item", (NBTBase)stack.func_77978_p().func_74737_b());
        }
        tag.func_74782_a("cap", (NBTBase)((AugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)).serializeNBT());
        return tag;
    }
    
    public void readNBTShareTag(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        if (nbt != null) {
            ((AugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)).deserializeNBT(nbt.func_74775_l("cap"));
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
