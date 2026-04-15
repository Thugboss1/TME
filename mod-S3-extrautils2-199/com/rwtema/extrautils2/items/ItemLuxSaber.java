// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagInt;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.client.multiplayer.WorldClient;
import java.util.HashMap;
import java.util.Map;
import com.google.common.collect.Maps;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.rwtema.extrautils2.utils.client.GLStateAttributes;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderSpecificHandEvent;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.Collection;
import com.rwtema.extrautils2.transfernodes.FacingHelper;
import com.rwtema.extrautils2.backend.model.Box;
import com.rwtema.extrautils2.backend.model.MutableModel;
import com.rwtema.extrautils2.utils.MCTimer;
import net.minecraft.util.math.MathHelper;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.enchantment.EnchantmentDurability;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.GlStateManager;
import org.apache.commons.lang3.tuple.Pair;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import javax.vecmath.Matrix4f;
import java.util.EnumMap;
import com.rwtema.extrautils2.backend.model.Transforms;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.energy.IEnergyStorage;
import org.apache.commons.lang3.Validate;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import com.rwtema.extrautils2.blocks.LuxColors;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import java.util.WeakHashMap;
import java.util.UUID;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.backend.IXUItem;
import net.minecraft.item.ItemSword;

public class ItemLuxSaber extends ItemSword implements IXUItem
{
    public static final int ENERGY_PER_HIT = 200;
    public static final int NUM_HITS = 200;
    public static final float OFFSET = 0.05f;
    @Nonnull
    public static final Item.ToolMaterial material;
    public static final UUID UUID;
    final WeakHashMap<ItemStack, Float> stackMap;
    final ThreadLocal<Boolean> bladeOnly;
    @SideOnly(Side.CLIENT)
    ItemCameraTransforms.TransformType[] transformTypes;
    @SideOnly(Side.CLIENT)
    private TextureAtlasSprite blank;
    
    public ItemLuxSaber() {
        super(ItemLuxSaber.material);
        this.stackMap = new WeakHashMap<ItemStack, Float>();
        this.bladeOnly = ThreadLocal.withInitial(() -> false);
        this.func_77656_e(0);
        this.func_77625_d(1);
        this.func_77627_a(true);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < LuxColors.values().length; ++i) {
                items.add((Object)new ItemStack((Item)this, 1, i));
                final ItemStack stack = new ItemStack((Item)this, 1, i);
                final XUItemEnergyStorage xuItemEnergyStorage = (XUItemEnergyStorage)Validate.notNull(stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null));
                xuItemEnergyStorage.setEnergyStored(xuItemEnergyStorage.getMaxEnergyStored());
                items.add((Object)stack);
            }
        }
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        final NBTTagCompound tagCompound = stack.func_77978_p();
        if (tagCompound != null) {
            final IEnergyStorage storage = (IEnergyStorage)Validate.notNull(stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null));
            return 1.0 - storage.getEnergyStored() / (double)storage.getMaxEnergyStored();
        }
        return super.getDurabilityForDisplay(stack);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return true;
    }
    
    public int getRGBDurabilityForDisplay(@Nonnull final ItemStack stack) {
        return LuxColors.values()[stack.func_77960_j() % LuxColors.values().length].color;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerTextures() {
        this.transformTypes = new ItemCameraTransforms.TransformType[] { ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND };
        Textures.register("luxsaber", "blank");
    }
    
    @SideOnly(Side.CLIENT)
    public IBakedModel createModel(final int metadata) {
        final EnumMap<ItemCameraTransforms.TransformType, Matrix4f> enumMap = new EnumMap<ItemCameraTransforms.TransformType, Matrix4f>(Transforms.blockTransforms);
        for (final ItemCameraTransforms.TransformType type : ItemCameraTransforms.TransformType.values()) {
            final Matrix4f matrix4f = Transforms.itemTransforms.get(type);
            if (matrix4f != null) {
                enumMap.put(type, matrix4f);
            }
        }
        return (IBakedModel)new PassthruModelItem((IXUItem)this, () -> new PassthruModelItem.ModelLayer(enumMap) {
            final /* synthetic */ int val$metadata;
            
            @Override
            public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
                if (ItemLuxSaber.this.bladeOnly.get()) {
                    if (this.val$metadata == LuxColors.BLACK.ordinal()) {
                        GlStateManager.func_179090_x();
                        GlStateManager.func_187428_a(GlStateManager.SourceFactor.ONE_MINUS_DST_COLOR, GlStateManager.DestFactor.ZERO, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                    }
                    else {
                        GlStateManager.func_179140_f();
                        GlStateManager.func_187428_a(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                    }
                }
                return super.handlePerspective(cameraTransformType);
            }
        });
    }
    
    @SideOnly(Side.CLIENT)
    public void postTextureRegister() {
        this.blank = Textures.getSprite("blank");
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getBaseTexture() {
        return this.blank;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean renderAsTool() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void clearCaches() {
        this.blank = null;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean allowOverride() {
        return false;
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, @Nonnull final EntityLivingBase attacker) {
        final int i = EnchantmentHelper.func_77506_a(Enchantments.field_185307_s, stack);
        if (!EnchantmentDurability.func_92097_a(stack, i, target.func_70681_au())) {
            final XUItemEnergyStorage capability = (XUItemEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            if (capability == null) {
                throw new IllegalStateException();
            }
            capability.setEnergyStored(Math.max(0, capability.getEnergyStored() - 200));
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final IEnergyStorage storage = (IEnergyStorage)Validate.notNull(stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null));
        tooltip.add(String.format("%s RF / %s RF", StringHelper.format(storage.getEnergyStored()), StringHelper.format(storage.getMaxEnergyStored())));
    }
    
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return (ICapabilityProvider)new XUItemEnergyStorage(stack, 40000, 200, 0);
    }
    
    @Nonnull
    public Multimap<String, AttributeModifier> getAttributeModifiers(@Nonnull final EntityEquipmentSlot slot, final ItemStack stack) {
        final IEnergyStorage capability = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (slot != EntityEquipmentSlot.MAINHAND) {
            return (Multimap<String, AttributeModifier>)HashMultimap.create();
        }
        Multimap<String, AttributeModifier> itemAttributeModifiers;
        if (capability == null || capability.getEnergyStored() <= 0) {
            itemAttributeModifiers = (Multimap<String, AttributeModifier>)HashMultimap.create();
        }
        else {
            itemAttributeModifiers = (Multimap<String, AttributeModifier>)this.func_111205_h(slot);
        }
        itemAttributeModifiers.put((Object)EntityPlayer.REACH_DISTANCE.func_111108_a(), (Object)new AttributeModifier(ItemLuxSaber.UUID, "Long Swipe", 3.0, 0));
        return itemAttributeModifiers;
    }
    
    @SideOnly(Side.CLIENT)
    public void addQuads(final PassthruModelItem.ModelLayer model, final ItemStack stack, final World world, final EntityLivingBase entity) {
        final float[] saberHiltBottom = { 12.0f, 13.5f, 14.0f, 15.5f };
        final float[] saberHiltTop = { 14.0f, 13.5f, 16.0f, 15.5f };
        final float[] saberHiltA = { 12.0f, 3.5f, 14.0f, 7.5f };
        final float[] saberHiltB = { 12.5f, 1.5f, 14.0f, 3.5f };
        final float[] saberHiltC = { 12.0f, 0.0f, 14.0f, 1.5f };
        final float[] saberHiltC2 = { 12.0f, 0.5f, 14.0f, 1.5f };
        final boolean renderBladeOnly = this.bladeOnly.get();
        if (!renderBladeOnly) {
            model.clear();
            final BoxModel standard = new BoxModel();
            standard.addBox(0.375f, 0.0f, 0.375f, 0.625f, 0.5f, 0.625f).setTextureBounds(new float[][] { saberHiltBottom, saberHiltTop, saberHiltA, saberHiltA, saberHiltA, saberHiltA });
            standard.addBox(0.40625f, 0.5f, 0.40625f, 0.59375f, 0.75f, 0.59375f).setTextureBounds(new float[][] { saberHiltBottom, saberHiltTop, saberHiltB, saberHiltB, saberHiltB, saberHiltB }).setInvisible(3);
            standard.addBox(0.375f, 0.75f, 0.375f, 0.625f, 0.9375f, 0.625f).setTextureBounds(new float[][] { saberHiltBottom, saberHiltTop, saberHiltC, saberHiltC, saberHiltC, saberHiltC });
            standard.setTexture("luxsaber");
            model.addBoxModel(standard);
        }
        float v = MathHelper.func_76131_a((float)this.stackMap.getOrDefault(stack, 0.0f), 0.0f, 1.0f);
        if (v > 0.0f) {
            v = Math.min(1.0f, v + MCTimer.renderPartialTickTime * 0.05f);
            final int color = stack.func_77960_j();
            final float[] saberGlowSide = { (color * 4 + 0.0f) / 2.0f, 15.5f, (color * 4 + 4.0f) / 2.0f, 16.0f };
            final float[] saberGlowTop = { (color * 4 + 0.0f) / 2.0f, 13.5f, (color * 4 + 4.0f) / 2.0f, 15.5f };
            final float[] saberSide = { (color * 3 + 0.0f) / 2.0f, (1.0f - v) * 24.0f / 2.0f, (color * 3 + 3.0f) / 2.0f, 12.0f };
            final float[] saberTop = { (color * 3 + 0.0f) / 2.0f, 12.0f, (color * 3 + 3.0f) / 2.0f, 13.5f };
            final BoxModel litSaber = new BoxModel();
            if (!renderBladeOnly) {
                litSaber.addBox(0.375f, 0.0f, 0.375f, 0.625f, 0.5f, 0.625f).setTextureBounds(new float[][] { saberHiltBottom, saberHiltTop, saberHiltA, saberHiltA, saberHiltA, saberHiltA });
                litSaber.addBox(0.40625f, 0.5f, 0.40625f, 0.59375f, 0.75f, 0.59375f).setTextureBounds(new float[][] { saberHiltBottom, saberHiltTop, saberHiltB, saberHiltB, saberHiltB, saberHiltB }).setInvisible(3);
                litSaber.addBox(0.375f, 0.75f, 0.375f, 0.625f, 0.875f, 0.625f).setTextureBounds(new float[][] { saberHiltBottom, saberHiltTop, saberHiltC2, saberHiltC2, saberHiltC2, saberHiltC2 }).setInvisible(2);
                litSaber.addBox(0.375f, 0.875f, 0.375f, 0.625f, 0.9375f, 0.625f).setTextureBounds(new float[][] { saberGlowTop, saberGlowTop, saberGlowSide, saberGlowSide, saberGlowSide, saberGlowSide }).setInvisible(2);
            }
            float v2 = Math.min(v * 1.2f, 1.0f) * 0.5f;
            final float v3 = 3.0f;
            litSaber.addBox(0.5f - v2 * 1.5f / 16.0f, 0.9375f, 0.5f - v2 * 1.5f / 16.0f, 0.5f + v2 * 1.5f / 16.0f, 0.9375f + v * v3, 0.5f + v2 * 1.5f / 16.0f).setTextureBounds(new float[][] { saberTop, saberTop, saberSide, saberSide, saberSide, saberSide }).setInvisible(1);
            v2 = Math.min(v * 1.2f, 1.0f);
            litSaber.addBox(0.5f - v2 * 1.5f / 16.0f, 0.9375f, 0.5f - v2 * 1.5f / 16.0f, 0.5f + v2 * 1.5f / 16.0f, 0.9375f + v * (v3 + 0.1f), 0.5f + v2 * 1.5f / 16.0f).setTextureBounds(new float[][] { saberTop, saberTop, saberSide, saberSide, saberSide, saberSide }).setInvisible(1);
            litSaber.setTexture("luxsaber");
            final ItemCameraTransforms.TransformType[] array;
            final ItemCameraTransforms.TransformType[] transformTypes = array = (renderBladeOnly ? new ItemCameraTransforms.TransformType[] { ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND } : new ItemCameraTransforms.TransformType[] { ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND });
            for (final ItemCameraTransforms.TransformType type : array) {
                final Pair<? extends IBakedModel, Matrix4f> pair = model.transformMap.get(type);
                final IBakedModel key = (IBakedModel)pair.getKey();
                if (key == model) {
                    final MutableModel mutableModel = new MutableModel(Transforms.itemToolsTransforms);
                    model.transformMap.put(type, (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)mutableModel, pair.getRight()));
                }
            }
            for (final ItemCameraTransforms.TransformType type : transformTypes) {
                final MutableModel key2 = (MutableModel)model.transformMap.get(type).getKey();
                key2.clear();
                for (final Box box : litSaber) {
                    for (final EnumFacing facing : FacingHelper.facingPlusNull) {
                        final List<BakedQuad> quads = box.getQuads(facing);
                        if (quads != null) {
                            key2.generalQuads.addAll(quads);
                        }
                    }
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public int getMaxMetadata() {
        return LuxColors.values().length - 1;
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void overrideRendering(final RenderSpecificHandEvent event) {
        final ItemStack itemStack = event.getItemStack();
        if (itemStack.func_77973_b() == this) {
            Minecraft.func_71410_x().func_175597_ag().func_187457_a((AbstractClientPlayer)Minecraft.func_71410_x().field_71439_g, event.getPartialTicks(), event.getInterpolatedPitch(), event.getHand(), event.getSwingProgress(), event.getItemStack(), event.getEquipProgress());
            final GLStateAttributes states = GLStateAttributes.loadStates();
            this.bladeOnly.set(true);
            Minecraft.func_71410_x().func_175597_ag().func_187457_a((AbstractClientPlayer)Minecraft.func_71410_x().field_71439_g, event.getPartialTicks(), event.getInterpolatedPitch(), event.getHand(), event.getSwingProgress(), event.getItemStack(), event.getEquipProgress());
            this.bladeOnly.set(false);
            states.restore();
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void run(final TickEvent.ClientTickEvent event) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc.func_147113_T()) {
            return;
        }
        final HashMap<ItemStack, Float> prevMap = Maps.newHashMap((Map)this.stackMap);
        this.stackMap.clear();
        final WorldClient world = mc.field_71441_e;
        if (world == null) {
            return;
        }
        for (final EntityPlayer player : world.func_175644_a((Class)EntityPlayer.class, s -> true)) {
            for (final ItemStack stack : player.func_184214_aD()) {
                if (stack.func_77973_b() == this) {
                    final double durabilityForDisplay = 1.0 - this.getDurabilityForDisplay(stack);
                    if (durabilityForDisplay == 0.0) {
                        continue;
                    }
                    this.stackMap.put(stack, Math.min(prevMap.getOrDefault(stack, 0.0f) + 0.05f, 1.0f));
                }
            }
        }
    }
    
    static {
        material = (Item.ToolMaterial)Validate.notNull((Object)EnumHelper.addToolMaterial("LuxSaber", 6, 2048, 5.0f, 7.0f, 15));
        UUID = java.util.UUID.fromString("8126703D-7BDC-4E0A-98C6-C8FD511FE3A8");
    }
    
    public static class XUItemEnergyStorage implements IEnergyStorage, ICapabilityProvider
    {
        protected final ItemStack stack;
        protected int capacity;
        protected int maxReceive;
        protected int maxExtract;
        
        public XUItemEnergyStorage(final ItemStack stack, final int capacity, final int maxReceive, final int maxExtract) {
            this.stack = stack;
            this.capacity = capacity;
            this.maxReceive = maxReceive;
            this.maxExtract = maxExtract;
        }
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            if (!this.canReceive()) {
                return 0;
            }
            final int energyReceived = Math.min(this.capacity - this.getEnergyStored(), Math.min(this.maxReceive, maxReceive));
            if (!simulate) {
                this.setEnergyStored(this.getEnergyStored() + energyReceived);
            }
            return energyReceived;
        }
        
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            if (!this.canExtract()) {
                return 0;
            }
            final int energyExtracted = Math.min(this.getEnergyStored(), Math.min(this.maxExtract, maxExtract));
            if (!simulate) {
                this.setEnergyStored(this.getEnergyStored() - energyExtracted);
            }
            return energyExtracted;
        }
        
        public int getEnergyStored() {
            final NBTTagCompound tagCompound = this.stack.func_77978_p();
            return (tagCompound == null) ? 0 : tagCompound.func_74762_e("Energy");
        }
        
        private void setEnergyStored(final int energy) {
            this.stack.func_77983_a("Energy", (NBTBase)new NBTTagInt(energy));
        }
        
        public int getMaxEnergyStored() {
            return this.capacity;
        }
        
        public boolean canExtract() {
            return this.maxExtract > 0;
        }
        
        public boolean canReceive() {
            return this.maxReceive > 0;
        }
        
        public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == CapabilityEnergy.ENERGY;
        }
        
        @Nullable
        public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
            return (T)((capability == CapabilityEnergy.ENERGY) ? CapabilityEnergy.ENERGY.cast((Object)this) : null);
        }
    }
}
