// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import thaumcraft.client.fx.ParticleEngine;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import thaumcraft.client.fx.particles.FXVisSparkle;
import thaumcraft.client.fx.FXDispatcher;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zeitheron.thaumicadditions.inventory.container.ContainerGrowthChamber;
import com.zeitheron.thaumicadditions.inventory.gui.GuiGrowthChamber;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.utils.ItemStackUtil;
import com.zeitheron.hammercore.utils.InterItemStack;
import net.minecraft.item.ItemStack;
import thaumcraft.api.items.ItemsTC;
import com.zeitheron.thaumicadditions.net.PacketBlockEvent;
import thaumcraft.api.ThaumcraftApiHelper;
import net.minecraft.util.EnumFacing;
import thaumcraft.api.aura.AuraHelper;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import thaumcraft.api.aspects.Aspect;
import com.zeitheron.hammercore.utils.inventory.InventoryDummy;
import com.zeitheron.hammercore.tile.ITileDroppable;
import thaumcraft.api.aspects.IAspectContainer;
import thaumcraft.api.aspects.IEssentiaTransport;
import com.zeitheron.hammercore.tile.TileSyncableTickable;

public class TileGrowthChamber extends TileSyncableTickable implements IEssentiaTransport, IAspectContainer, ITileDroppable
{
    public static final float MAX_AURA_DRAIN = 20.0f;
    public final InventoryDummy growthInventory;
    public Aspect slotAspect;
    public int amount;
    public int capacity;
    public float toDrainAura;
    
    public TileGrowthChamber() {
        this.growthInventory = new InventoryDummy(2);
        this.growthInventory.validSlots = ((index, stack) -> index == 0 && stack.func_77973_b() == BlocksTAR.CRYSTAL_BLOCK.getItemBlock());
        this.capacity = 6;
        this.toDrainAura = 20.0f;
    }
    
    public void tick() {
        if (!this.growthInventory.func_70301_a(1).func_190926_b() && this.growthInventory.func_70301_a(1).func_190916_E() >= this.growthInventory.func_70301_a(1).func_77976_d()) {
            return;
        }
        if (!this.growthInventory.func_70301_a(0).func_190926_b() && this.growthInventory.func_70301_a(0).func_77973_b() == BlocksTAR.CRYSTAL_BLOCK.getItemBlock()) {
            this.slotAspect = AspectUtil.getAspectFromCrystalBlockStack(this.growthInventory.func_70301_a(0));
        }
        else {
            this.slotAspect = null;
        }
        if (this.slotAspect == null) {
            if (this.amount > 0) {
                AuraHelper.polluteAura(this.field_145850_b, this.field_174879_c, (float)this.amount, true);
                this.amount = 0;
                this.sendChangesToNearby();
            }
            if (20.0f - this.toDrainAura > 0.0f) {
                AuraHelper.addVis(this.field_145850_b, this.field_174879_c, 20.0f - this.toDrainAura);
                this.toDrainAura = 20.0f;
            }
            return;
        }
        if (!this.field_145850_b.field_72995_K) {
            for (final EnumFacing rf : EnumFacing.field_82609_l) {
                final IEssentiaTransport l = (IEssentiaTransport)ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, rf.func_176734_d());
                if (l != null && l.canOutputTo(rf)) {
                    final Aspect lasp = l.getEssentiaType(rf);
                    if (lasp == this.slotAspect) {
                        final int amt = this.capacity - this.amount;
                        final int taken;
                        if (amt > 0 && (taken = l.takeEssentia(lasp, amt, rf)) > 0) {
                            this.amount += taken;
                            this.sendChangesToNearby();
                        }
                    }
                }
            }
        }
        if (this.canCraft()) {
            this.toDrainAura -= AuraHelper.drainVis(this.field_145850_b, this.field_174879_c, 0.016666668f, false);
            if (this.atTickRate(5) && !this.field_145850_b.field_72995_K) {
                this.sendChangesToNearby();
            }
            if (this.atTickRate(10) && !this.field_145850_b.field_72995_K) {
                PacketBlockEvent.performBlockEvent(this.field_145850_b, this.field_174879_c, 1, 0);
            }
            if (this.toDrainAura <= 0.0f) {
                this.craft();
                --this.amount;
                this.toDrainAura += 20.0f;
            }
        }
    }
    
    public boolean canCraft() {
        return (this.growthInventory.func_70301_a(1).func_190926_b() || this.growthInventory.func_70301_a(1).func_190916_E() < this.growthInventory.func_70301_a(1).func_77976_d()) && (!this.growthInventory.func_70301_a(0).func_190926_b() && this.growthInventory.func_70301_a(0).func_77973_b() == BlocksTAR.CRYSTAL_BLOCK.getItemBlock() && this.slotAspect != null) && this.amount > 0;
    }
    
    public void craft() {
        if (this.growthInventory.func_70301_a(1).func_190926_b()) {
            final ItemStack is = AspectUtil.crystalEssence(AspectUtil.getAspectFromCrystalBlockStack(this.growthInventory.func_70301_a(0)));
            is.func_190920_e(1);
            this.growthInventory.func_70299_a(1, is);
        }
        else if (!this.growthInventory.func_70301_a(1).func_190926_b() && this.growthInventory.func_70301_a(1).func_77973_b() == ItemsTC.crystalEssence) {
            final ItemStack is = this.growthInventory.func_70301_a(1);
            if (is.func_190916_E() + 1 <= is.func_77976_d()) {
                is.func_190917_f(1);
            }
        }
    }
    
    public static boolean itemsEqual(final ItemStack a, final ItemStack b) {
        return !InterItemStack.isStackNull(a) && !InterItemStack.isStackNull(b) && a.func_77973_b() == b.func_77973_b() && a.func_77952_i() == b.func_77952_i() && ItemStackUtil.tagsEqual(a.func_77978_p(), b.func_77978_p());
    }
    
    public boolean doDrainAura(final float vis) {
        final float drained = AuraHelper.drainVis(this.field_145850_b, this.field_174879_c, vis, true);
        if (drained >= vis) {
            AuraHelper.drainVis(this.field_145850_b, this.field_174879_c, vis, false);
            return true;
        }
        return false;
    }
    
    public void writeNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("Items", (NBTBase)this.growthInventory.writeToNBT(new NBTTagCompound()));
        nbt.func_74776_a("Aura", this.toDrainAura);
        nbt.func_74768_a("Amount", this.amount);
    }
    
    public void readNBT(final NBTTagCompound nbt) {
        this.growthInventory.readFromNBT(nbt.func_74775_l("Items"));
        this.toDrainAura = nbt.func_74760_g("Aura");
        this.amount = nbt.func_74762_e("Amount");
    }
    
    public boolean hasGui() {
        return true;
    }
    
    public Object getClientGuiElement(final EntityPlayer player) {
        return new GuiGrowthChamber(player, this);
    }
    
    public Object getServerGuiElement(final EntityPlayer player) {
        return new ContainerGrowthChamber(player, this);
    }
    
    public void createDrop(final EntityPlayer player, final World world, final BlockPos pos) {
        this.growthInventory.drop(world, pos);
        if (!world.field_72995_K) {
            AuraHelper.polluteAura(world, pos, (float)this.amount, true);
        }
    }
    
    public AspectList getAspects() {
        final AspectList al = new AspectList();
        if (this.slotAspect != null) {
            al.add(this.slotAspect, this.amount);
        }
        return al;
    }
    
    public void setAspects(final AspectList var1) {
        if (this.slotAspect != null) {
            this.amount = var1.getAmount(this.slotAspect);
            this.sendChangesToNearby();
        }
    }
    
    public boolean doesContainerAccept(final Aspect var1) {
        return this.slotAspect != null && this.slotAspect == var1;
    }
    
    public int addToContainer(final Aspect var1, final int var2) {
        if (this.slotAspect != null && this.slotAspect == var1) {
            final int ma = Math.min(var2, this.capacity - this.amount);
            this.amount += ma;
            this.sendChangesToNearby();
            return ma;
        }
        return 0;
    }
    
    public boolean takeFromContainer(final Aspect var1, final int var2) {
        return false;
    }
    
    public boolean takeFromContainer(final AspectList var1) {
        return false;
    }
    
    public boolean doesContainerContainAmount(final Aspect var1, final int var2) {
        return this.slotAspect != null && this.slotAspect == var1 && this.amount >= var2;
    }
    
    public boolean doesContainerContain(final AspectList var1) {
        return this.slotAspect != null && this.amount >= var1.getAmount(this.slotAspect);
    }
    
    public int containerContains(final Aspect var1) {
        return (this.slotAspect != null && this.slotAspect == var1) ? this.amount : 0;
    }
    
    public boolean isConnectable(final EnumFacing var1) {
        return this.canInputFrom(var1);
    }
    
    public boolean canInputFrom(final EnumFacing var1) {
        return true;
    }
    
    public boolean canOutputTo(final EnumFacing var1) {
        return false;
    }
    
    public void setSuction(final Aspect var1, final int var2) {
    }
    
    public Aspect getSuctionType(final EnumFacing var1) {
        return (this.canInputFrom(var1) && this.slotAspect != null) ? this.slotAspect : null;
    }
    
    public int getSuctionAmount(final EnumFacing f) {
        return this.canInputFrom(f) ? 128 : 0;
    }
    
    public int takeEssentia(final Aspect var1, final int var2, final EnumFacing var3) {
        return 0;
    }
    
    public int addEssentia(final Aspect var1, final int var2, final EnumFacing var3) {
        return (this.slotAspect != null) ? this.addToContainer(var1, var2) : 0;
    }
    
    public Aspect getEssentiaType(final EnumFacing var1) {
        return this.canInputFrom(var1) ? this.slotAspect : null;
    }
    
    public int getEssentiaAmount(final EnumFacing var1) {
        return this.canInputFrom(var1) ? this.amount : 0;
    }
    
    public int getMinimumSuction() {
        return 0;
    }
    
    public boolean func_145842_c(final int id, final int type) {
        final int rays = 2;
        if (id == 1 && this.field_145850_b.field_72995_K) {
            for (int i = 0; i < rays; ++i) {
                final float deg = this.ticksExisted * 12 + i * (360.0f / rays);
                final float rad = (float)Math.toRadians(deg);
                final float sin = (float)Math.sin(rad);
                final float cos = (float)Math.cos(rad);
                this.visSparkle(this.field_174879_c.func_177958_n() + 0.5f + cos * this.getRNG().nextFloat() * 6.0f, this.field_174879_c.func_177956_o() + 1.5f + this.getRNG().nextFloat() * 4.0f, this.field_174879_c.func_177952_p() + 0.5f + sin * this.getRNG().nextFloat() * 6.0f, this.field_174879_c.func_177958_n() + cos * 0.3f + 0.5f, this.field_174879_c.func_177956_o() + 0.5f, this.field_174879_c.func_177952_p() + sin * 0.3f + 0.5f, Aspect.AURA.getColor());
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void visSparkle(final float x, final float y, final float z, final float x2, final float y2, final float z2, final int color) {
        final FXVisSparkle fb = new FXVisSparkle(FXDispatcher.INSTANCE.getWorld(), (double)x, (double)y, (double)z, (double)x2, (double)y2, (double)z2);
        fb.func_70538_b(ColorHelper.getRed(color), ColorHelper.getGreen(color), ColorHelper.getBlue(color));
        ParticleEngine.addEffect(FXDispatcher.INSTANCE.getWorld(), (Particle)fb);
    }
}
