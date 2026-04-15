// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.nbt.NBTBase;
import thecodex6824.thaumicaugmentation.api.util.RaytraceHelper;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thecodex6824.thaumicaugmentation.common.network.PacketImpulseBeam;
import net.minecraft.util.SoundCategory;
import thecodex6824.thaumicaugmentation.api.TASounds;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusAPI;
import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import thecodex6824.thaumicaugmentation.api.impetus.IImpetusStorage;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import thecodex6824.thaumicaugmentation.common.capability.provider.CapabilityProviderImpulseCannon;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusStorage;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import thecodex6824.thaumicaugmentation.api.augment.builder.IImpulseCannonAugment;
import thecodex6824.thaumicaugmentation.api.augment.AugmentableItem;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemImpulseCannon extends ItemTABase
{
    public ItemImpulseCannon() {
        super(new String[0]);
        this.func_77625_d(1);
        this.func_77627_a(true);
        this.func_185043_a(new ResourceLocation("thaumicaugmentation", "arm"), (IItemPropertyGetter)new IItemPropertyGetter() {
            public float func_185085_a(final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                if (entity != null) {
                    if (entity.func_184614_ca().equals(stack) && entity.func_184592_cb().func_190926_b()) {
                        return 1.0f;
                    }
                    if (entity.func_184592_cb().equals(stack) && entity.func_184614_ca().func_190926_b()) {
                        return 1.0f;
                    }
                }
                return 0.0f;
            }
        });
    }
    
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        final CapabilityProviderImpulseCannon provider = new CapabilityProviderImpulseCannon(new AugmentableItem(1) {
            @Override
            public boolean isAugmentAcceptable(final ItemStack augment, final int slot) {
                return augment.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null) instanceof IImpulseCannonAugment;
            }
        }, new ImpetusStorage(1000L, 100L, 1000L));
        if (nbt != null && nbt.func_150297_b("Parent", 10)) {
            provider.deserializeNBT(nbt.func_74775_l("Parent"));
        }
        return (ICapabilityProvider)provider;
    }
    
    @Nullable
    protected IImpulseCannonAugment getAugment(final ItemStack stack) {
        final IAugmentableItem augments = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
        if (augments != null && augments.isAugmented()) {
            final IAugment aug = (IAugment)augments.getAugment(0).getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            if (aug instanceof IImpulseCannonAugment) {
                return (IImpulseCannonAugment)aug;
            }
        }
        return null;
    }
    
    public boolean canContinueUsing(final ItemStack oldStack, final ItemStack newStack) {
        return ItemStack.func_179545_c(oldStack, newStack);
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return slotChanged || !ItemStack.func_179545_c(oldStack, newStack);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final IImpetusStorage buffer = (IImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
        final IImpulseCannonAugment aug = this.getAugment(stack);
        if (!world.field_72995_K) {
            if (aug != null && !aug.isTickable((EntityLivingBase)player) && buffer != null) {
                final long cost = aug.getImpetusCostPerUsage((EntityLivingBase)player);
                if (ImpetusAPI.tryExtractFully(buffer, cost, (Entity)player)) {
                    aug.onCannonUsage((EntityLivingBase)player);
                    return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
                }
            }
            else if (((aug != null && aug.isTickable((EntityLivingBase)player)) || aug == null) && buffer != null) {
                final long cost = (aug != null) ? aug.getImpetusCostPerTick((EntityLivingBase)player, -1) : TAConfig.cannonBeamCost.getValue();
                if (buffer.canExtract() && buffer.getEnergyStored() >= cost) {
                    player.func_184598_c(hand);
                    if (aug == null) {
                        final Random rand = player.func_70681_au();
                        player.func_130014_f_().func_184133_a((EntityPlayer)null, new BlockPos(player.func_174824_e(1.0f)), TASounds.IMPULSE_CANNON_BEAM_START, SoundCategory.PLAYERS, 1.0f, (rand.nextFloat() - rand.nextFloat()) / 4.0f + 1.0f);
                        final PacketImpulseBeam packet = new PacketImpulseBeam(player.func_145782_y(), false);
                        TANetwork.INSTANCE.sendToAllTracking((IMessage)packet, (Entity)player);
                        if (player instanceof EntityPlayerMP) {
                            TANetwork.INSTANCE.sendTo((IMessage)packet, (EntityPlayerMP)player);
                        }
                    }
                    return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
                }
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase player, final int count) {
        final IImpetusStorage buffer = (IImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
        final IImpulseCannonAugment aug = this.getAugment(stack);
        if (!player.func_130014_f_().field_72995_K) {
            if (aug != null && buffer != null) {
                if (ImpetusAPI.tryExtractFully(buffer, aug.getImpetusCostPerTick(player, count), (Entity)player)) {
                    aug.onCannonTick(player, count);
                }
                else {
                    player.func_184597_cx();
                    aug.onStopCannonTick(player, count);
                }
            }
            else if (buffer != null) {
                if (ImpetusAPI.tryExtractFully(buffer, TAConfig.cannonBeamCost.getValue(), (Entity)player)) {
                    final Entity e = RaytraceHelper.raytraceEntity(player, TAConfig.cannonBeamRange.getValue());
                    if (e != null) {
                        ImpetusAPI.causeImpetusDamage((Entity)player, e, TAConfig.cannonBeamDamage.getValue());
                    }
                    if (player.field_70173_aa % 20 == 0) {
                        final PacketImpulseBeam packet = new PacketImpulseBeam(player.func_145782_y(), false);
                        TANetwork.INSTANCE.sendToAllTracking((IMessage)packet, (Entity)player);
                        if (player instanceof EntityPlayerMP) {
                            TANetwork.INSTANCE.sendTo((IMessage)packet, (EntityPlayerMP)player);
                        }
                    }
                }
                else {
                    player.func_184597_cx();
                    final Random rand = player.func_70681_au();
                    player.func_130014_f_().func_184133_a((EntityPlayer)null, new BlockPos(player.func_174824_e(1.0f)), TASounds.IMPULSE_CANNON_BEAM_END, SoundCategory.PLAYERS, 1.0f, (rand.nextFloat() - rand.nextFloat()) / 4.0f + 1.0f);
                    final PacketImpulseBeam packet = new PacketImpulseBeam(player.func_145782_y(), true);
                    TANetwork.INSTANCE.sendToAllTracking((IMessage)packet, (Entity)player);
                    if (player instanceof EntityPlayerMP) {
                        TANetwork.INSTANCE.sendTo((IMessage)packet, (EntityPlayerMP)player);
                    }
                }
            }
        }
    }
    
    public void func_77615_a(final ItemStack stack, final World world, final EntityLivingBase entity, final int timeLeft) {
        if (!world.field_72995_K) {
            final IImpulseCannonAugment aug = this.getAugment(stack);
            if (aug == null) {
                final Random rand = entity.func_70681_au();
                entity.func_130014_f_().func_184133_a((EntityPlayer)null, new BlockPos(entity.func_174824_e(1.0f)), TASounds.IMPULSE_CANNON_BEAM_END, SoundCategory.PLAYERS, (rand.nextFloat() - rand.nextFloat()) / 2.0f + 0.5f, (rand.nextFloat() - rand.nextFloat()) / 4.0f + 1.0f);
                final PacketImpulseBeam packet = new PacketImpulseBeam(entity.func_145782_y(), true);
                TANetwork.INSTANCE.sendToAllTracking((IMessage)packet, (Entity)entity);
                if (entity instanceof EntityPlayerMP) {
                    TANetwork.INSTANCE.sendTo((IMessage)packet, (EntityPlayerMP)entity);
                }
            }
            else if (aug.isTickable(entity)) {
                aug.onStopCannonTick(entity, timeLeft);
            }
        }
    }
    
    public int func_77626_a(final ItemStack stack) {
        final IImpulseCannonAugment aug = this.getAugment(stack);
        if (aug != null) {
            return aug.getMaxUsageDuration();
        }
        return 72000;
    }
    
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        final NBTTagCompound tag = new NBTTagCompound();
        if (stack.func_77942_o()) {
            tag.func_74782_a("item", (NBTBase)stack.func_77978_p().func_74737_b());
        }
        tag.func_74782_a("cap", (NBTBase)new NBTTagCompound());
        tag.func_74775_l("cap").func_74782_a("augmentable", (NBTBase)((AugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)).serializeNBT());
        tag.func_74775_l("cap").func_74782_a("energy", (NBTBase)((ImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null)).serializeNBT());
        return tag;
    }
    
    public void readNBTShareTag(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        if (nbt != null) {
            if (nbt.func_150297_b("cap", 10)) {
                ((AugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)).deserializeNBT(nbt.func_74775_l("cap").func_74775_l("augmentable"));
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
    
    public boolean func_77662_d() {
        return true;
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ELDRITCH;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        final IImpetusStorage energy = (IImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
        if (energy != null) {
            tooltip.add(new TextComponentTranslation("thaumicaugmentation.text.stored_energy", new Object[] { ImpetusAPI.getSuggestedChatColorForDescriptor(energy) + new TextComponentTranslation(ImpetusAPI.getEnergyAmountDescriptor(energy), new Object[0]).func_150254_d() }).func_150254_d());
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        final ModelResourceLocation LENS_BEAM = new ModelResourceLocation("thaumicaugmentation:impulse_cannon_beam", "inventory");
        final ModelResourceLocation LENS_RAILGUN = new ModelResourceLocation("thaumicaugmentation:impulse_cannon_railgun", "inventory");
        final ModelResourceLocation LENS_BURST = new ModelResourceLocation("thaumicaugmentation:impulse_cannon_burst", "inventory");
        ModelLoader.setCustomMeshDefinition((Item)this, (ItemMeshDefinition)new ItemMeshDefinition() {
            public ModelResourceLocation func_178113_a(final ItemStack stack) {
                final IAugmentableItem augments = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                if (augments != null && augments.isAugmented()) {
                    final IAugment aug = (IAugment)augments.getAugment(0).getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
                    if (aug instanceof IImpulseCannonAugment) {
                        switch (((IImpulseCannonAugment)aug).getLensModel()) {
                            case RAILGUN: {
                                return LENS_RAILGUN;
                            }
                            case BURST: {
                                return LENS_BURST;
                            }
                            default: {
                                return LENS_BEAM;
                            }
                        }
                    }
                }
                return LENS_BEAM;
            }
        });
        ModelLoader.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)LENS_BEAM, (ResourceLocation)LENS_RAILGUN, (ResourceLocation)LENS_BURST });
    }
}
