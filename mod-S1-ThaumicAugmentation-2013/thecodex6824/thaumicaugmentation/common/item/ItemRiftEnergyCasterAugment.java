// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.Item;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import net.minecraft.nbt.NBTBase;
import thecodex6824.thaumicaugmentation.common.capability.provider.CapabilityProviderAugmentRiftEnergyStorage;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusStorage;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.List;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thecodex6824.thaumicaugmentation.api.entity.IDimensionalFracture;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import thecodex6824.thaumicaugmentation.api.TASounds;
import thecodex6824.thaumicaugmentation.common.tile.TileEldritchLock;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusAPI;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import thecodex6824.thaumicaugmentation.api.impetus.IImpetusStorage;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.util.FocusWrapper;
import thaumcraft.api.casters.ICaster;
import thecodex6824.thaumicaugmentation.api.augment.Augment;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemRiftEnergyCasterAugment extends ItemTABase
{
    public ItemRiftEnergyCasterAugment() {
        super(new String[0]);
        this.func_77625_d(1);
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ELDRITCH;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        final CapabilityProviderAugmentRiftEnergyStorage storage = new CapabilityProviderAugmentRiftEnergyStorage(new Augment() {
            private boolean syncNeeded;
            
            @Override
            public boolean canBeAppliedToItem(final ItemStack augmentable) {
                return augmentable.func_77973_b() instanceof ICaster;
            }
            
            @Override
            public boolean isCompatible(final ItemStack otherAugment) {
                return stack.func_77973_b() != otherAugment.func_77973_b();
            }
            
            @Override
            public boolean onCastPre(final ItemStack caster, final FocusWrapper focusPackage, final Entity user) {
                final IImpetusStorage energy = (IImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                if (energy != null && energy.extractEnergy(10L, true) == 10L) {
                    focusPackage.setFocusPower(focusPackage.getFocusPower() * TAConfig.impetusConductorFactor.getValue().floatValue());
                }
                return false;
            }
            
            @Override
            public boolean onTick(final Entity user) {
                if (!user.func_130014_f_().field_72995_K && user.func_130014_f_().func_82737_E() % 20L == 0L) {
                    final IImpetusStorage stackStorage = (IImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                    if (stackStorage != null && stackStorage.canReceive() && stackStorage.getEnergyStored() < stackStorage.getMaxEnergyStored()) {
                        this.syncNeeded = ImpetusAPI.drainNearbyEnergyIntoStorage(user.func_130014_f_(), stackStorage, user.func_174813_aQ().func_72314_b((double)(user.field_70130_N * 2.0f), (double)user.field_70131_O, (double)(user.field_70130_N * 2.0f)), user.func_174791_d().func_72441_c(0.0, (double)(user.field_70131_O / 2.0f), 0.0));
                        if (stackStorage.getEnergyStored() == stackStorage.getMaxEnergyStored()) {
                            user.func_130014_f_().func_184133_a((EntityPlayer)null, user.func_180425_c(), SoundsTC.runicShieldEffect, SoundCategory.PLAYERS, 0.5f + user.func_130014_f_().field_73012_v.nextFloat() / 5.0f, 0.75f + user.func_130014_f_().field_73012_v.nextFloat() / 2.0f);
                        }
                    }
                }
                return false;
            }
            
            @Override
            public boolean onInteractBlock(final Entity user, final ItemStack used, final BlockPos target, final EnumFacing face, final EnumHand hand) {
                final World world = user.func_130014_f_();
                if (!world.field_72995_K && world.func_180495_p(target).func_177230_c() == TABlocks.ELDRITCH_LOCK_IMPETUS) {
                    final TileEntity tile = world.func_175625_s(target);
                    final IImpetusStorage stackStorage = (IImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                    if (tile instanceof TileEldritchLock && ImpetusAPI.tryExtractFully(stackStorage, 30L, user)) {
                        ((TileEldritchLock)tile).open();
                        world.func_184133_a((EntityPlayer)null, target, TASounds.RIFT_ENERGY_ZAP, SoundCategory.BLOCKS, 1.0f, 1.0f);
                        for (int i = 0; i < 4; ++i) {
                            ImpetusAPI.createImpetusParticles(world, user.func_174791_d().func_72441_c(0.0, (double)(user.field_70131_O / 2.0f), 0.0), new Vec3d((Vec3i)target));
                        }
                    }
                }
                return false;
            }
            
            @Override
            public boolean onInteractEntity(final Entity user, final ItemStack used, final Entity target, final EnumHand hand) {
                if (!user.func_130014_f_().field_72995_K && target instanceof IDimensionalFracture) {
                    final IDimensionalFracture fracture = (IDimensionalFracture)target;
                    if (!fracture.isOpening() && !fracture.isOpen()) {
                        final IImpetusStorage stackStorage = (IImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                        if (ImpetusAPI.tryExtractFully(stackStorage, 15L, user)) {
                            fracture.open();
                            target.func_184185_a(TASounds.RIFT_ENERGY_ZAP, 0.5f + target.func_130014_f_().field_73012_v.nextFloat() / 5.0f, 0.75f + target.func_130014_f_().field_73012_v.nextFloat() / 2.0f);
                            for (int i = 0; i < 3; ++i) {
                                TANetwork.INSTANCE.sendToAllAround((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.VOID_STREAKS, new double[] { user.field_70165_t, user.field_70163_u + user.field_70131_O / 2.0f, user.field_70161_v, target.field_70165_t, target.field_70163_u + target.field_70131_O / 2.0f, target.field_70161_v, 0.07999999821186066 }), new NetworkRegistry.TargetPoint(user.func_130014_f_().field_73011_w.getDimension(), user.field_70165_t, user.field_70163_u, user.field_70161_v, 64.0));
                            }
                            this.syncNeeded = true;
                        }
                    }
                }
                return false;
            }
            
            @Override
            public boolean shouldSync() {
                final boolean sync = this.syncNeeded;
                this.syncNeeded = false;
                return sync;
            }
            
            @Override
            public boolean hasAdditionalAugmentTooltip() {
                return true;
            }
            
            @Override
            public void appendAdditionalAugmentTooltip(final List<String> tooltip) {
                final IImpetusStorage energy = (IImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                if (energy != null) {
                    tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.stored_energy", new Object[] { ImpetusAPI.getSuggestedChatColorForDescriptor(energy) + new TextComponentTranslation(ImpetusAPI.getEnergyAmountDescriptor(energy), new Object[0]).func_150254_d() }).func_150254_d());
                }
            }
        }, new ImpetusStorage(300L, 15L));
        if (nbt != null && nbt.func_150297_b("Parent", 10)) {
            storage.deserializeNBT(nbt.func_74775_l("Parent"));
        }
        return (ICapabilityProvider)storage;
    }
    
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        final NBTTagCompound tag = new NBTTagCompound();
        if (stack.func_77942_o()) {
            tag.func_74782_a("item", (NBTBase)stack.func_77978_p().func_74737_b());
        }
        tag.func_74782_a("cap", (NBTBase)new NBTTagCompound());
        tag.func_74775_l("cap").func_74782_a("augment", (NBTBase)((Augment)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null)).serializeNBT());
        tag.func_74775_l("cap").func_74782_a("energy", (NBTBase)((ImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null)).serializeNBT());
        return tag;
    }
    
    public void readNBTShareTag(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        if (nbt != null) {
            if (nbt.func_150297_b("cap", 10)) {
                ((Augment)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null)).deserializeNBT(nbt.func_74775_l("cap").func_74775_l("augment"));
                ((ImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null)).deserializeNBT(nbt.func_74775_l("cap").func_74775_l("energy"));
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
    
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == TAItems.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            final ItemStack empty = new ItemStack((Item)this);
            items.add((Object)empty);
            final ItemStack full = new ItemStack((Item)this);
            final IImpetusStorage energy = (IImpetusStorage)full.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
            while (energy.getEnergyStored() < energy.getMaxEnergyStored()) {
                energy.receiveEnergy(energy.getMaxEnergyStored(), false);
            }
            if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT && !ThaumicAugmentation.proxy.isSingleplayer()) {
                if (!full.func_77942_o()) {
                    full.func_77982_d(new NBTTagCompound());
                }
                full.func_77978_p().func_74782_a("cap", (NBTBase)new NBTTagCompound());
                full.func_77978_p().func_74775_l("cap").func_74782_a("augment", (NBTBase)((Augment)full.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null)).serializeNBT());
                full.func_77978_p().func_74775_l("cap").func_74782_a("energy", (NBTBase)((ImpetusStorage)energy).serializeNBT());
            }
            items.add((Object)full);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        final IImpetusStorage energy = (IImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
        if (energy != null) {
            tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.stored_energy", new Object[] { ImpetusAPI.getSuggestedChatColorForDescriptor(energy) + new TextComponentTranslation(ImpetusAPI.getEnergyAmountDescriptor(energy), new Object[0]).func_150254_d() }).func_150254_d());
        }
    }
}
