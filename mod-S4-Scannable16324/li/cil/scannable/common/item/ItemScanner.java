// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.item;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.event.entity.PlaySoundAtEntityEvent;
import net.minecraftforge.common.MinecraftForge;
import li.cil.scannable.common.inventory.ItemHandlerScanner;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import java.util.Iterator;
import li.cil.scannable.common.init.Items;
import net.minecraftforge.common.capabilities.Capability;
import li.cil.scannable.common.capabilities.CapabilityScanResultProvider;
import li.cil.scannable.api.scanning.ScanResultProvider;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import li.cil.scannable.util.SoundManager;
import li.cil.scannable.client.ScanManager;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.text.ITextComponent;
import li.cil.scannable.common.config.Constants;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import li.cil.scannable.common.gui.GuiId;
import li.cil.scannable.common.Scannable;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import li.cil.scannable.common.config.Settings;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import li.cil.scannable.common.capabilities.CapabilityProviderItemScanner;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Optional;
import cofh.redstoneflux.api.IEnergyContainerItem;
import net.minecraft.item.Item;

@Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyContainerItem", modid = "redstoneflux")
public final class ItemScanner extends Item implements IEnergyContainerItem
{
    public ItemScanner() {
        this.func_77625_d(1);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return (ICapabilityProvider)new CapabilityProviderItemScanner(stack);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        super.func_150895_a(tab, (NonNullList)items);
        if (!this.func_194125_a(tab)) {
            return;
        }
        final ItemStack stack = new ItemStack((Item)this);
        final IEnergyStorage energyStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (energyStorage == null) {
            return;
        }
        energyStorage.receiveEnergy(energyStorage.getMaxEnergyStored(), false);
        items.add((Object)stack);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        super.func_77624_a(stack, world, (List)tooltip, flag);
        tooltip.add(I18n.func_135052_a("tooltip.scannable.scanner", new Object[0]));
        if (!Settings.useEnergy()) {
            return;
        }
        final IEnergyStorage energyStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (energyStorage == null) {
            return;
        }
        tooltip.add(I18n.func_135052_a("tooltip.scannable.scanner.energy", new Object[] { energyStorage.getEnergyStored(), energyStorage.getMaxEnergyStored() }));
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return Settings.useEnergy();
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        if (!Settings.useEnergy()) {
            return 0.0;
        }
        final IEnergyStorage energyStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (energyStorage == null) {
            return 1.0;
        }
        return 1.0f - energyStorage.getEnergyStored() / (float)energyStorage.getMaxEnergyStored();
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            player.openGui((Object)Scannable.instance, GuiId.SCANNER.id, world, hand.ordinal(), 0, 0);
        }
        else {
            final List<ItemStack> modules = new ArrayList<ItemStack>();
            if (!collectModules(stack, modules)) {
                if (world.field_72995_K) {
                    Minecraft.func_71410_x().field_71456_v.func_146158_b().func_146234_a((ITextComponent)new TextComponentTranslation("message.scannable.no_scan_modules", new Object[0]), Constants.CHAT_LINE_ID);
                }
                player.func_184811_cZ().func_185145_a((Item)this, 10);
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
            }
            if (!tryConsumeEnergy(player, stack, modules, true)) {
                if (world.field_72995_K) {
                    Minecraft.func_71410_x().field_71456_v.func_146158_b().func_146234_a((ITextComponent)new TextComponentTranslation("message.scannable.not_enough_energy", new Object[0]), Constants.CHAT_LINE_ID);
                }
                player.func_184811_cZ().func_185145_a((Item)this, 10);
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
            }
            player.func_184598_c(hand);
            if (world.field_72995_K) {
                ScanManager.INSTANCE.beginScan(player, modules);
                SoundManager.INSTANCE.playChargingSound();
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return oldStack.func_77973_b() != newStack.func_77973_b() || slotChanged;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 40;
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase entity, final int count) {
        if (entity.func_130014_f_().field_72995_K) {
            ScanManager.INSTANCE.updateScan((Entity)entity, false);
        }
    }
    
    public void func_77615_a(final ItemStack stack, final World world, final EntityLivingBase entity, final int timeLeft) {
        if (world.field_72995_K) {
            ScanManager.INSTANCE.cancelScan();
            SoundManager.INSTANCE.stopChargingSound();
        }
        super.func_77615_a(stack, world, entity, timeLeft);
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World world, final EntityLivingBase entity) {
        if (!(entity instanceof EntityPlayer)) {
            return stack;
        }
        if (world.field_72995_K) {
            SoundCanceler.cancelEquipSound();
        }
        final List<ItemStack> modules = new ArrayList<ItemStack>();
        if (!collectModules(stack, modules)) {
            return stack;
        }
        final boolean hasEnergy = tryConsumeEnergy((EntityPlayer)entity, stack, modules, false);
        if (world.field_72995_K) {
            SoundManager.INSTANCE.stopChargingSound();
            if (hasEnergy) {
                ScanManager.INSTANCE.updateScan((Entity)entity, true);
                SoundManager.INSTANCE.playActivateSound();
            }
            else {
                ScanManager.INSTANCE.cancelScan();
            }
        }
        final EntityPlayer player = (EntityPlayer)entity;
        player.func_184811_cZ().func_185145_a((Item)this, 40);
        return stack;
    }
    
    static int getModuleEnergyCost(final EntityPlayer player, final ItemStack module) {
        final ScanResultProvider provider = (ScanResultProvider)module.getCapability((Capability)CapabilityScanResultProvider.SCAN_RESULT_PROVIDER_CAPABILITY, (EnumFacing)null);
        if (provider != null) {
            return provider.getEnergyCost(player, module);
        }
        if (Items.isModuleRange(module)) {
            return Settings.getEnergyCostModuleRange();
        }
        return 0;
    }
    
    private static boolean tryConsumeEnergy(final EntityPlayer player, final ItemStack stack, final List<ItemStack> modules, final boolean simulate) {
        if (!Settings.useEnergy()) {
            return true;
        }
        if (player.func_184812_l_()) {
            return true;
        }
        final IEnergyStorage energyStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (energyStorage == null) {
            return false;
        }
        int totalCost = 0;
        for (final ItemStack module : modules) {
            totalCost += getModuleEnergyCost(player, module);
        }
        final int extracted = energyStorage.extractEnergy(totalCost, simulate);
        return extracted >= totalCost;
    }
    
    private static boolean collectModules(final ItemStack stack, final List<ItemStack> modules) {
        boolean hasProvider = false;
        final IItemHandler itemHandler = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        assert itemHandler instanceof ItemHandlerScanner;
        final IItemHandler activeModules = ((ItemHandlerScanner)itemHandler).getActiveModules();
        for (int slot = 0; slot < activeModules.getSlots(); ++slot) {
            final ItemStack module = activeModules.getStackInSlot(slot);
            if (!module.func_190926_b()) {
                modules.add(module);
                if (module.hasCapability((Capability)CapabilityScanResultProvider.SCAN_RESULT_PROVIDER_CAPABILITY, (EnumFacing)null)) {
                    hasProvider = true;
                }
            }
        }
        return hasProvider;
    }
    
    public int receiveEnergy(final ItemStack stack, final int maxReceive, final boolean simulate) {
        if (!Settings.useEnergy()) {
            return 0;
        }
        final IEnergyStorage energyStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (energyStorage == null) {
            return 0;
        }
        return energyStorage.receiveEnergy(maxReceive, simulate);
    }
    
    public int extractEnergy(final ItemStack stack, final int maxExtract, final boolean simulate) {
        if (!Settings.useEnergy()) {
            return 0;
        }
        final IEnergyStorage energyStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (energyStorage == null) {
            return 0;
        }
        return energyStorage.extractEnergy(maxExtract, simulate);
    }
    
    public int getEnergyStored(final ItemStack stack) {
        if (!Settings.useEnergy()) {
            return 0;
        }
        final IEnergyStorage energyStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (energyStorage == null) {
            return 0;
        }
        return energyStorage.getEnergyStored();
    }
    
    public int getMaxEnergyStored(final ItemStack stack) {
        if (!Settings.useEnergy()) {
            return 0;
        }
        final IEnergyStorage energyStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (energyStorage == null) {
            return 0;
        }
        return energyStorage.getMaxEnergyStored();
    }
    
    private enum SoundCanceler
    {
        INSTANCE;
        
        public static void cancelEquipSound() {
            Minecraft.func_71410_x().func_152344_a(() -> MinecraftForge.EVENT_BUS.register((Object)SoundCanceler.INSTANCE));
        }
        
        @SubscribeEvent
        public void onPlaySoundAtEntityEvent(final PlaySoundAtEntityEvent event) {
            if (event.getSound() == SoundEvents.field_187719_p) {
                event.setCanceled(true);
            }
            MinecraftForge.EVENT_BUS.unregister((Object)this);
        }
    }
}
