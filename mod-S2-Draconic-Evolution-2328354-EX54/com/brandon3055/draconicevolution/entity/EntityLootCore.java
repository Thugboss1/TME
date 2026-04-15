// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.entity;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.brandon3055.draconicevolution.network.PacketLootSync;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.MoverType;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.Map;
import com.brandon3055.brandonscore.inventory.InventoryDynamic;
import net.minecraft.entity.Entity;

public class EntityLootCore extends Entity
{
    private InventoryDynamic inventory;
    public double rotX;
    public double rotY;
    public int timeOffset;
    public int pickupDellay;
    public Map<ItemStack, Integer> displayMap;
    public boolean isLooking;
    public float lookAnimation;
    private int despawnTimer;
    private int lifespan;
    private boolean canDespawn;
    private List<EntityPlayerMP> trackingPlayers;
    
    public EntityLootCore(final World world) {
        super(world);
        this.inventory = new InventoryDynamic();
        this.rotX = 0.0;
        this.rotY = 0.0;
        this.timeOffset = 0;
        this.pickupDellay = 0;
        this.displayMap = new HashMap<ItemStack, Integer>();
        this.isLooking = false;
        this.lookAnimation = 0.0f;
        this.despawnTimer = 0;
        this.lifespan = 6000;
        this.canDespawn = true;
        this.trackingPlayers = new ArrayList<EntityPlayerMP>();
        this.func_70105_a(0.3f, 0.3f);
        this.rotX = world.field_73012_v.nextDouble();
        this.rotY = world.field_73012_v.nextDouble();
        this.timeOffset = world.field_73012_v.nextInt(1000);
    }
    
    public EntityLootCore(final World world, final InventoryDynamic inventory) {
        super(world);
        this.inventory = new InventoryDynamic();
        this.rotX = 0.0;
        this.rotY = 0.0;
        this.timeOffset = 0;
        this.pickupDellay = 0;
        this.displayMap = new HashMap<ItemStack, Integer>();
        this.isLooking = false;
        this.lookAnimation = 0.0f;
        this.despawnTimer = 0;
        this.lifespan = 6000;
        this.canDespawn = true;
        this.trackingPlayers = new ArrayList<EntityPlayerMP>();
        this.inventory = inventory;
        this.updateStored();
    }
    
    public boolean func_70067_L() {
        return true;
    }
    
    protected void func_70088_a() {
    }
    
    public void func_70071_h_() {
        if (this.field_70170_p.field_72995_K) {
            if (this.isLooking && this.lookAnimation < 1.0f) {
                this.lookAnimation += 0.05f;
            }
            else if (!this.isLooking && this.lookAnimation > 0.0f) {
                this.lookAnimation -= 0.05f;
            }
        }
        else if (this.canDespawn && this.despawnTimer++ > this.lifespan) {
            this.func_70106_y();
        }
        super.func_70071_h_();
    }
    
    public void func_70030_z() {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        if (!this.func_189652_ae()) {
            this.field_70181_x -= 0.03999999910593033;
        }
        this.field_70145_X = this.func_145771_j(this.field_70165_t, (this.func_174813_aQ().field_72338_b + this.func_174813_aQ().field_72337_e) / 2.0, this.field_70161_v);
        this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
        float f = 0.98f;
        if (this.field_70122_E) {
            f = this.field_70170_p.func_180495_p(new BlockPos(MathHelper.func_76128_c(this.field_70165_t), MathHelper.func_76128_c(this.func_174813_aQ().field_72338_b) - 1, MathHelper.func_76128_c(this.field_70161_v))).func_177230_c().field_149765_K * 0.98f;
        }
        this.field_70159_w *= f;
        this.field_70181_x *= 0.9800000190734863;
        this.field_70179_y *= f;
        super.func_70030_z();
    }
    
    public void func_70100_b_(final EntityPlayer player) {
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        this.despawnTimer = 0;
        if (this.pickupDellay > 0) {
            --this.pickupDellay;
            return;
        }
        if (this.inventory.xp > 0) {
            player.func_71023_q(this.inventory.xp);
            this.inventory.xp = 0;
        }
        boolean inserted = false;
        for (int i = this.inventory.func_70302_i_() - 1; i >= 0; --i) {
            final ItemStack stack = this.inventory.func_70301_a(i);
            if (!stack.func_190926_b()) {
                ItemStack copy = stack.func_77946_l();
                final EntityItem item = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, copy);
                item.field_145804_b = 0;
                item.func_70100_b_(player);
                copy = item.func_92059_d();
                if (item.field_70128_L || !ItemStack.func_77989_b(stack, copy)) {
                    if (item.field_70128_L || copy.func_190926_b()) {
                        this.inventory.func_70299_a(i, ItemStack.field_190927_a);
                        inserted = true;
                    }
                    else {
                        this.inventory.func_70299_a(i, copy);
                        inserted = (copy.func_190916_E() < stack.func_190916_E());
                    }
                }
            }
        }
        if (inserted) {
            this.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.2f, ((this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.7f + 1.0f) * 2.0f);
            this.updateStored();
        }
        this.pickupDellay = 10;
        if (this.inventory.func_70302_i_() == 1 && this.inventory.func_70301_a(0).func_190926_b()) {
            this.func_70106_y();
        }
    }
    
    private void updateStored() {
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        this.displayMap = new HashMap<ItemStack, Integer>();
        for (int i = 0; i < this.inventory.func_70302_i_(); ++i) {
            final ItemStack insert = this.inventory.func_70301_a(i);
            if (!insert.func_190926_b()) {
                boolean added = false;
                for (final ItemStack stack : this.displayMap.keySet()) {
                    if (insert.func_77969_a(stack) && ItemStack.func_77970_a(insert, stack)) {
                        added = true;
                        this.displayMap.put(stack, this.displayMap.get(stack) + insert.func_190916_E());
                        break;
                    }
                }
                if (!added) {
                    this.displayMap.put(insert, insert.func_190916_E());
                }
            }
        }
        for (final EntityPlayerMP playerMP : this.trackingPlayers) {
            DraconicEvolution.network.sendTo((IMessage)new PacketLootSync(this.func_145782_y(), this.displayMap), playerMP);
        }
    }
    
    public void func_184178_b(final EntityPlayerMP player) {
        this.trackingPlayers.add(player);
        DraconicEvolution.network.sendTo((IMessage)new PacketLootSync(this.func_145782_y(), this.displayMap), player);
        super.func_184178_b(player);
    }
    
    public void func_184203_c(final EntityPlayerMP player) {
        this.trackingPlayers.remove(player);
        super.func_184203_c(player);
    }
    
    protected void func_70037_a(final NBTTagCompound compound) {
        this.inventory.readFromNBT(compound);
        this.updateStored();
        this.despawnTimer = compound.func_74762_e("DespawnTimer");
        this.lifespan = compound.func_74762_e("Lifespan");
        this.canDespawn = compound.func_74767_n("CanDespawn");
    }
    
    protected void func_70014_b(final NBTTagCompound compound) {
        this.inventory.writeToNBT(compound);
        compound.func_74768_a("DespawnTimer", this.despawnTimer);
        compound.func_74768_a("Lifespan", this.lifespan);
        compound.func_74757_a("CanDespawn", this.canDespawn);
    }
}
