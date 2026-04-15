// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles;

import com.zeitheron.thaumicadditions.inventory.container.ContainerCrystalCrusher;
import com.zeitheron.thaumicadditions.inventory.gui.GuiCrystalCrusher;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import java.util.Objects;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import thaumcraft.api.items.ItemsTC;
import com.zeitheron.thaumicadditions.api.fx.ParticleHelperTAR;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import thaumcraft.common.lib.events.EssentiaHandler;
import thaumcraft.api.aspects.Aspect;
import java.util.Random;
import com.zeitheron.hammercore.utils.FrictionRotator;
import com.zeitheron.hammercore.utils.inventory.InventoryDummy;
import net.minecraft.inventory.ISidedInventory;
import com.zeitheron.hammercore.tile.TileSyncableTickable;

public class TileCrystalCrusher extends TileSyncableTickable implements ISidedInventory
{
    public InventoryDummy inv;
    public int crushes;
    public int craftTime;
    public final FrictionRotator rotator;
    private final int[] slots;
    
    public TileCrystalCrusher() {
        this.inv = new InventoryDummy(2);
        this.rotator = new FrictionRotator();
        this.rotator.degree = new Random().nextFloat() * 360.0f;
        this.slots = new int[] { 0, 1 };
    }
    
    public void tick() {
        this.rotator.friction = 0.5f;
        if (this.field_145850_b.field_72995_K) {
            this.rotator.update();
        }
        if (this.field_145850_b.func_175687_A(this.field_174879_c) > 0) {
            return;
        }
        if (this.crushes <= 0 && EssentiaHandler.drainEssentia((TileEntity)this, Aspect.MECHANISM, (EnumFacing)null, 12, 1)) {
            this.crushes += 3;
        }
        if (this.canCraft()) {
            ++this.craftTime;
            if (this.field_145850_b.field_72995_K) {
                this.rotator.speedup(1.0f);
                ParticleHelperTAR.spawnItemCrack(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.1 + this.getRNG().nextFloat() * 0.8, this.field_174879_c.func_177956_o() + 0.25, this.field_174879_c.func_177952_p() + 0.1 + this.getRNG().nextFloat() * 0.8, (this.getRNG().nextFloat() - this.getRNG().nextFloat()) * 0.3, 0.0, (this.getRNG().nextFloat() - this.getRNG().nextFloat()) * 0.3, this.inv.func_70301_a(0));
            }
            if (!this.field_145850_b.field_72995_K && this.atTickRate(10)) {
                this.sendChangesToNearby();
            }
            if (!this.field_145850_b.field_72995_K && this.craftTime >= 100) {
                this.craft();
            }
        }
        else if (this.craftTime > 0) {
            --this.craftTime;
        }
    }
    
    public boolean canCraft() {
        final ItemStack in = this.inv.func_70301_a(0);
        final ItemStack out = this.inv.func_70301_a(1);
        return this.crushes > 0 && !in.func_190926_b() && in.func_77973_b() == ItemsTC.crystalEssence && (out.func_190926_b() || (out.func_77973_b() == ItemsTAR.SALT_ESSENCE && Objects.equals(in.func_77978_p(), out.func_77978_p())));
    }
    
    public void craft() {
        NBTTagCompound nbt = this.inv.func_70301_a(0).func_77978_p();
        if (nbt != null) {
            nbt = nbt.func_74737_b();
        }
        if (this.inv.func_70301_a(1).func_190926_b()) {
            this.inv.func_70301_a(0).func_190918_g(1);
            final ItemStack stack = new ItemStack((Item)ItemsTAR.SALT_ESSENCE);
            stack.func_77982_d(nbt);
            this.inv.func_70299_a(1, stack);
            --this.crushes;
        }
        else if (this.inv.func_70301_a(1).func_77973_b() == ItemsTAR.SALT_ESSENCE && Objects.equals(this.inv.func_70301_a(0).func_77978_p(), this.inv.func_70301_a(1).func_77978_p())) {
            this.inv.func_70301_a(0).func_190918_g(1);
            this.inv.func_70301_a(1).func_190917_f(1);
            --this.crushes;
        }
        this.craftTime = 0;
        this.sync();
    }
    
    public void writeNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("Fuel", this.crushes);
        nbt.func_74768_a("CraftTime", this.craftTime);
        nbt.func_74782_a("Items", (NBTBase)this.inv.writeToNBT(new NBTTagCompound()));
    }
    
    public void readNBT(final NBTTagCompound nbt) {
        this.crushes = nbt.func_74762_e("Fuel");
        this.craftTime = nbt.func_74762_e("CraftTime");
        this.inv.readFromNBT(nbt.func_74775_l("Items"));
    }
    
    public boolean hasGui() {
        return true;
    }
    
    public Object getClientGuiElement(final EntityPlayer player) {
        return new GuiCrystalCrusher(player, this);
    }
    
    public Object getServerGuiElement(final EntityPlayer player) {
        return new ContainerCrystalCrusher(player, this);
    }
    
    public int func_70302_i_() {
        return this.inv.func_70302_i_();
    }
    
    public boolean func_191420_l() {
        return this.inv.func_191420_l();
    }
    
    public ItemStack func_70301_a(final int index) {
        return this.inv.func_70301_a(index);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        return this.inv.func_70298_a(index, count);
    }
    
    public ItemStack func_70304_b(final int index) {
        return this.inv.func_70304_b(index);
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        this.inv.func_70299_a(index, stack);
    }
    
    public int func_70297_j_() {
        return this.inv.func_70297_j_();
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return this.inv.isUsableByPlayer(player, this.field_174879_c);
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return index == 0 && stack.func_77973_b() == ItemsTC.crystalEssence;
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public void func_174888_l() {
        this.inv.func_174888_l();
    }
    
    public String func_70005_c_() {
        return "";
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return this.slots;
    }
    
    public boolean func_180462_a(final int index, final ItemStack itemStackIn, final EnumFacing direction) {
        return this.func_94041_b(index, itemStackIn);
    }
    
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return index == 1;
    }
}
