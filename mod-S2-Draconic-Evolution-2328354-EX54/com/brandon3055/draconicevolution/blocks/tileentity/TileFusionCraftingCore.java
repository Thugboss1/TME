// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import com.brandon3055.brandonscore.client.particle.BCParticle;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import net.minecraft.client.audio.ISound;
import com.brandon3055.draconicevolution.client.sound.FusionRotationSound;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.data.MCDataInput;
import com.brandon3055.brandonscore.utils.FacingUtils;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.brandonscore.lib.Vec3D;
import java.util.Collection;
import com.google.common.collect.Lists;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.draconicevolution.lib.RecipeManager;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.handlers.DEEventHandler;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.client.render.effect.EffectTrackerFusionCrafting;
import java.util.LinkedList;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionRecipe;
import com.brandon3055.brandonscore.lib.datamanager.ManagedShort;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.draconicevolution.api.fusioncrafting.ICraftingInjector;
import java.util.List;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.util.ITickable;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionCraftingInventory;
import com.brandon3055.brandonscore.blocks.TileInventoryBase;

public class TileFusionCraftingCore extends TileInventoryBase implements IFusionCraftingInventory, ITickable, ISidedInventory
{
    public List<ICraftingInjector> pedestals;
    public final ManagedBool isCrafting;
    public final ManagedShort craftingStage;
    public IFusionRecipe activeRecipe;
    private int craftingSpeedBoost;
    @SideOnly(Side.CLIENT)
    public LinkedList<EffectTrackerFusionCrafting> effects;
    private double effectRotation;
    private boolean allLocked;
    private boolean halfCycle;
    
    public TileFusionCraftingCore() {
        this.pedestals = new ArrayList<ICraftingInjector>();
        this.isCrafting = (ManagedBool)this.register("isCrafting", (IManagedData)new ManagedBool(false)).saveToTile().syncViaTile().trigerUpdate().finish();
        this.craftingStage = (ManagedShort)this.register("craftingStage", (IManagedData)new ManagedShort(0)).syncViaTile().saveToTile().finish();
        this.activeRecipe = null;
        this.craftingSpeedBoost = 0;
        this.effectRotation = 0.0;
        this.allLocked = false;
        this.halfCycle = false;
        this.setInventorySize(2);
        this.setShouldRefreshOnBlockChange();
    }
    
    public void func_73660_a() {
        super.update();
        if (this.field_145850_b.field_72995_K) {
            this.updateEffects();
            return;
        }
        if (this.isCrafting.value) {
            if (DEEventHandler.serverTicks % 10 == 0) {
                this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), true);
            }
            for (final ICraftingInjector pedestal : this.pedestals) {
                if (((TileEntity)pedestal).func_145837_r()) {
                    this.invalidateCrafting();
                    return;
                }
            }
            if (this.activeRecipe == null || !this.activeRecipe.matches(this, this.field_145850_b, this.field_174879_c) || this.activeRecipe.canCraft(this, this.field_145850_b, this.field_174879_c) == null || !this.activeRecipe.canCraft(this, this.field_145850_b, this.field_174879_c).equals("true")) {
                this.invalidateCrafting();
                return;
            }
            long totalCharge = 0L;
            for (final ICraftingInjector pedestal2 : this.pedestals) {
                if (pedestal2.getStackInPedestal().func_190926_b()) {
                    continue;
                }
                totalCharge += pedestal2.getInjectorCharge();
            }
            final long averageCharge = totalCharge / this.activeRecipe.getRecipeIngredients().size();
            final double percentage = averageCharge / (double)this.activeRecipe.getIngredientEnergyCost();
            if (percentage <= 1.0 && this.craftingStage.value < 1000) {
                this.craftingStage.value = (short)(percentage * 1000.0);
                if (this.craftingStage.value == 0 && percentage > 0.0) {
                    this.craftingStage.value = 1;
                }
            }
            else if (this.craftingStage.value < 2000) {
                final ManagedShort craftingStage = this.craftingStage;
                craftingStage.value += (short)(2 + this.craftingSpeedBoost);
            }
            else if (this.craftingStage.value >= 2000) {
                this.activeRecipe.craft(this, this.field_145850_b, this.field_174879_c);
                for (final ICraftingInjector pedestal3 : this.pedestals) {
                    pedestal3.onCraft();
                }
                this.isCrafting.value = false;
                this.updateBlock();
            }
        }
        else if (this.craftingStage.value > 0) {
            this.craftingStage.value = 0;
        }
    }
    
    public void attemptStartCrafting() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.updateInjectors();
        this.activeRecipe = RecipeManager.FUSION_REGISTRY.findRecipe(this, this.field_145850_b, this.field_174879_c);
        if (this.activeRecipe != null && this.activeRecipe.canCraft(this, this.field_145850_b, this.field_174879_c).equals("true")) {
            int minTier = 3;
            for (final ICraftingInjector pedestal : this.pedestals) {
                if (!pedestal.getStackInPedestal().func_190926_b() && pedestal.getPedestalTier() < minTier) {
                    minTier = pedestal.getPedestalTier();
                }
                this.craftingSpeedBoost = ((minTier == 0) ? 0 : ((minTier == 1) ? 1 : ((minTier == 2) ? 3 : ((minTier == 3) ? 5 : 0))));
            }
            this.isCrafting.value = true;
        }
        else {
            this.activeRecipe = null;
        }
    }
    
    private void invalidateCrafting() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.isCrafting.value = false;
        this.activeRecipe = null;
        this.craftingStage.value = 0;
        this.pedestals.clear();
        this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), true);
    }
    
    public void updateInjectors() {
        if (this.isCrafting.value) {
            return;
        }
        this.pedestals.clear();
        final int range = 16;
        final List<BlockPos> positions = new ArrayList<BlockPos>();
        positions.addAll(Lists.newArrayList(BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-range, -1, -1), this.field_174879_c.func_177982_a(range, 1, 1))));
        positions.addAll(Lists.newArrayList(BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-1, -range, -1), this.field_174879_c.func_177982_a(1, range, 1))));
        positions.addAll(Lists.newArrayList(BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-1, -1, -range), this.field_174879_c.func_177982_a(1, 1, range))));
        for (final BlockPos checkPos : positions) {
            final TileEntity tile = this.field_145850_b.func_175625_s(checkPos);
            if (tile instanceof ICraftingInjector) {
                final ICraftingInjector pedestal = (ICraftingInjector)tile;
                final Vec3D dirVec = new Vec3D(tile.func_174877_v()).subtract(this.field_174879_c);
                final double dist = Utils.getDistanceAtoB(new Vec3D(tile.func_174877_v()), new Vec3D(this.field_174879_c));
                if (dist < 2.0 || EnumFacing.func_176737_a((float)(int)dirVec.x, (float)(int)dirVec.y, (float)(int)dirVec.z) != pedestal.getDirection().func_176734_d() || !pedestal.setCraftingInventory(this)) {
                    continue;
                }
                final BlockPos pPos = tile.func_174877_v();
                final EnumFacing facing = pedestal.getDirection();
                final List<BlockPos> checkList = Lists.newArrayList(BlockPos.func_177980_a(pPos.func_177972_a(facing), pPos.func_177967_a(facing, FacingUtils.destanceInDirection(pPos, this.field_174879_c, facing) - 1)));
                boolean obstructed = false;
                for (final BlockPos bp : checkList) {
                    if (!this.field_145850_b.func_175623_d(bp) && (this.field_145850_b.func_180495_p(bp).func_185917_h() || this.field_145850_b.func_175625_s(bp) instanceof ICraftingInjector)) {
                        obstructed = true;
                        break;
                    }
                }
                if (!obstructed) {
                    this.pedestals.add(pedestal);
                }
                else {
                    pedestal.setCraftingInventory(null);
                }
            }
        }
    }
    
    public boolean craftingInProgress() {
        return this.isCrafting.value;
    }
    
    public void receivePacketFromClient(final MCDataInput data, final EntityPlayerMP client, final int id) {
        this.attemptStartCrafting();
    }
    
    public long getIngredientEnergyCost() {
        if (this.activeRecipe == null) {
            return 0L;
        }
        return this.activeRecipe.getIngredientEnergyCost();
    }
    
    public int getCraftingStage() {
        return this.craftingStage.value;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        super.func_70299_a(index, stack);
        this.updateBlock();
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack ret = super.func_70298_a(index, count);
        this.updateBlock();
        return ret;
    }
    
    public ItemStack getStackInCore(final int slot) {
        return this.func_70301_a(slot);
    }
    
    public void setStackInCore(final int slot, final ItemStack stack) {
        this.func_70299_a(slot, stack);
    }
    
    public List<ICraftingInjector> getInjectors() {
        return this.pedestals;
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return new int[] { 0, 1 };
    }
    
    public boolean func_180462_a(final int index, final ItemStack itemStackIn, final EnumFacing direction) {
        return index == 0;
    }
    
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return index == 1;
    }
    
    @SideOnly(Side.CLIENT)
    public void initializeEffects() {
        this.pedestals.clear();
        final int range = 16;
        final List<BlockPos> positions = new ArrayList<BlockPos>();
        positions.addAll(Lists.newArrayList(BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-range, -1, -1), this.field_174879_c.func_177982_a(range, 1, 1))));
        positions.addAll(Lists.newArrayList(BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-1, -range, -1), this.field_174879_c.func_177982_a(1, range, 1))));
        positions.addAll(Lists.newArrayList(BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-1, -1, -range), this.field_174879_c.func_177982_a(1, 1, range))));
        for (final BlockPos checkPos : positions) {
            final TileEntity tile = this.field_145850_b.func_175625_s(checkPos);
            if (tile instanceof ICraftingInjector) {
                final ICraftingInjector pedestal = (ICraftingInjector)tile;
                final Vec3D dirVec = new Vec3D(tile.func_174877_v()).subtract(this.field_174879_c);
                final double dist = Utils.getDistanceAtoB(new Vec3D(tile.func_174877_v()), new Vec3D(this.field_174879_c));
                if (dist < 2.0 || EnumFacing.func_176737_a((float)(int)dirVec.x, (float)(int)dirVec.y, (float)(int)dirVec.z) != pedestal.getDirection().func_176734_d() || !pedestal.setCraftingInventory(this)) {
                    continue;
                }
                final BlockPos pPos = tile.func_174877_v();
                final EnumFacing facing = pedestal.getDirection();
                final List<BlockPos> checkList = Lists.newArrayList(BlockPos.func_177980_a(pPos.func_177972_a(facing), pPos.func_177967_a(facing, FacingUtils.destanceInDirection(pPos, this.field_174879_c, facing) - 1)));
                boolean obstructed = false;
                for (final BlockPos bp : checkList) {
                    if (!this.field_145850_b.func_175623_d(bp) && (this.field_145850_b.func_180495_p(bp).func_185917_h() || this.field_145850_b.func_175625_s(bp) instanceof ICraftingInjector)) {
                        obstructed = true;
                        break;
                    }
                }
                if (!obstructed) {
                    this.pedestals.add(pedestal);
                }
                else {
                    pedestal.setCraftingInventory(null);
                }
            }
        }
        this.activeRecipe = RecipeManager.FUSION_REGISTRY.findRecipe(this, this.field_145850_b, this.field_174879_c);
        if (this.activeRecipe == null) {
            this.effects = null;
            return;
        }
        this.effects = new LinkedList<EffectTrackerFusionCrafting>();
        for (final ICraftingInjector pedestal2 : this.pedestals) {
            if (pedestal2.getStackInPedestal().func_190926_b()) {
                continue;
            }
            pedestal2.setCraftingInventory(this);
            final Vec3D spawn = new Vec3D(((TileEntity)pedestal2).func_174877_v());
            spawn.add(0.5 + pedestal2.getDirection().func_82601_c() * 0.45, 0.5 + pedestal2.getDirection().func_96559_d() * 0.45, 0.5 + pedestal2.getDirection().func_82599_e() * 0.45);
            this.effects.add(new EffectTrackerFusionCrafting(this.field_145850_b, spawn, new Vec3D(this.field_174879_c), this, this.activeRecipe.getRecipeIngredients().size()));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void updateEffects() {
        if (this.effects == null) {
            if (this.isCrafting.value) {
                this.initializeEffects();
                this.effectRotation = 0.0;
                this.allLocked = false;
            }
            return;
        }
        double distFromCore = 1.2;
        if (this.getCraftingStage() > 1600) {
            distFromCore *= 1.0 - (this.getCraftingStage() - 1600) / 400.0;
        }
        if (this.allLocked) {
            this.effectRotation -= Math.min((this.getCraftingStage() - 1100.0) / 900.0 * 0.8, 0.5);
            if (this.effectRotation > 0.0) {
                this.effectRotation = 0.0;
            }
        }
        int index = 0;
        final int count = this.effects.size();
        boolean flag = true;
        final boolean isMoving = this.getCraftingStage() > 1000;
        for (final EffectTrackerFusionCrafting effect : this.effects) {
            effect.onUpdate(isMoving);
            if (!effect.positionLocked) {
                flag = false;
            }
            if (isMoving) {
                effect.scale = 0.7f + (float)(distFromCore / 1.2) * 0.3f;
                final EffectTrackerFusionCrafting effectTrackerFusionCrafting = effect;
                final EffectTrackerFusionCrafting effectTrackerFusionCrafting2 = effect;
                final float n = (float)(distFromCore - 0.2);
                effectTrackerFusionCrafting2.blue = n;
                effectTrackerFusionCrafting.green = n;
                effect.red = 1.0f - (float)(distFromCore - 0.2);
            }
            final double indexPos = index / (double)count;
            final double offset = indexPos * 6.283185307179586;
            final double offsetX = Math.sin(this.effectRotation + offset) * distFromCore;
            final double offsetZ = Math.cos(this.effectRotation + offset) * distFromCore;
            final double mix = this.effectRotation / 5.0;
            final double xAdditive = offsetX * Math.sin(-mix);
            final double zAdditive = offsetZ * Math.cos(-mix);
            final double offsetY = (xAdditive + zAdditive) * 0.2 * (distFromCore / 1.2);
            effect.circlePosition.set(this.field_174879_c.func_177958_n() + 0.5 + offsetX, this.field_174879_c.func_177956_o() + 0.5 + offsetY, this.field_174879_c.func_177952_p() + 0.5 + offsetZ);
            ++index;
        }
        final SoundHandler soundManager = FMLClientHandler.instance().getClient().func_147118_V();
        if (!this.allLocked && flag) {
            soundManager.func_147682_a((ISound)new FusionRotationSound(this));
        }
        this.allLocked = flag;
        if (!this.isCrafting.value) {
            for (int i = 0; i < 100; ++i) {
                BCEffectHandler.spawnFXDirect(DEParticles.DE_SHEET, (BCParticle)new EffectTrackerFusionCrafting.SubParticle(this.field_145850_b, new Vec3D(this.field_174879_c).add(0.5, 0.5, 0.5)));
            }
            this.field_145850_b.func_184134_a(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, DESoundHandler.fusionComplete, SoundCategory.BLOCKS, 2.0f, 1.0f, false);
            this.effects = null;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void renderEffects(final float partialTicks) {
        if (this.effects != null) {
            ResourceHelperDE.bindTexture("textures/blocks/fusion_crafting/fusion_particle.png");
            final Tessellator tessellator = Tessellator.func_178181_a();
            GlStateManager.func_179147_l();
            GlStateManager.func_179140_f();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179092_a(516, 0.0f);
            for (final EffectTrackerFusionCrafting effect : this.effects) {
                effect.renderEffect(tessellator, partialTicks);
            }
            GlStateManager.func_179084_k();
            GlStateManager.func_179145_e();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179092_a(516, 0.1f);
        }
    }
    
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB(this.field_174879_c.func_177982_a(-16, -16, -16), this.field_174879_c.func_177982_a(17, 17, 17));
    }
    
    public boolean shouldRenderInPass(final int pass) {
        return true;
    }
    
    public int getComparatorOutput() {
        this.updateInjectors();
        if (!this.getStackInCore(1).func_190926_b()) {
            return 15;
        }
        if (this.craftingStage.value > 0) {
            return (int)Math.max(1.0, this.craftingStage.value / 2000.0 * 15.0);
        }
        final IFusionRecipe recipe = RecipeManager.FUSION_REGISTRY.findRecipe(this, this.field_145850_b, this.field_174879_c);
        if (recipe != null && recipe.canCraft(this, this.field_145850_b, this.field_174879_c).equals("true")) {
            return 1;
        }
        return 0;
    }
}
