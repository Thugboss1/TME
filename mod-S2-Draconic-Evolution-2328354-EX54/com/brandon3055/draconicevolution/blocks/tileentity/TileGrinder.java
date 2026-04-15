// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import com.brandon3055.brandonscore.lib.EnergyHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.machines.Grinder;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import com.google.common.base.Predicate;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraftforge.common.util.FakePlayerFactory;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.world.WorldServer;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.common.util.FakePlayer;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import net.minecraft.util.ITickable;
import cofh.redstoneflux.api.IEnergyReceiver;
import com.brandon3055.brandonscore.blocks.TileEnergyInventoryBase;

public class TileGrinder extends TileEnergyInventoryBase implements IEnergyReceiver, ITickable
{
    public final ManagedBool active;
    public static FakePlayer fakePlayer;
    private AxisAlignedBB killBox;
    public boolean powered;
    private int coolDown;
    private static GrinderPredicate grinderPredicate;
    
    public TileGrinder() {
        this.active = (ManagedBool)this.register("active", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().trigerUpdate().finish();
        this.powered = false;
        this.coolDown = 0;
        this.setInventorySize(1);
        this.setEnergySyncMode().syncViaContainer();
        this.setCapacityAndTransfer(500000, 32000, 0);
        this.setShouldRefreshOnBlockChange();
    }
    
    public void func_73660_a() {
        super.update();
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.active.value = (this.getEnergyStored() > 0 && !this.powered);
        if (this.active.value) {
            this.updateGrinding();
        }
        if (this.getEnergyStored() < this.getMaxEnergyStored() && this.func_70301_a(0) != null) {
            this.energyStorage.receiveEnergy(this.extractEnergyFromItem(this.func_70301_a(0), this.energyStorage.receiveEnergy(32000, true), false), false);
        }
    }
    
    private void updateGrinding() {
        if (TileGrinder.fakePlayer == null) {
            TileGrinder.fakePlayer = FakePlayerFactory.get((WorldServer)this.field_145850_b, new GameProfile(UUID.fromString("5b5689b9-e43d-4282-a42a-dc916f3616b7"), "[Draconic-Evolution]"));
        }
        if (this.killBox == null) {
            this.updateKillBox();
        }
        final int eph = DEConfig.grinderEnergyPerHeart;
        if (this.getEnergyStored() < eph * 50) {
            return;
        }
        if (this.coolDown > 0) {
            --this.coolDown;
            return;
        }
        final EntityLivingBase target = this.findTarget();
        if (target == null) {
            this.coolDown = 100;
            return;
        }
        float health = target.func_110143_aJ();
        if (health < 5.0f) {
            health = 5.0f;
        }
        int cost = (int)(health * eph);
        boolean isConfirmedKill = false;
        if (cost > this.getEnergyStored()) {
            cost = this.getEnergyStored();
        }
        else {
            isConfirmedKill = true;
        }
        float damage = cost / (float)eph * 1.1f;
        final DamageSource source = DamageSource.func_76365_a((EntityPlayer)TileGrinder.fakePlayer);
        if (isConfirmedKill) {
            damage = Float.MAX_VALUE;
        }
        if (target.func_70097_a(source, damage)) {
            LogHelper.dev((Object)("Grinder: Dealt " + damage + " damage to entity: " + target));
            this.energyStorage.modifyEnergyStored(-cost);
            this.coolDown = 2;
        }
        else {
            LogHelper.dev((Object)("Grinder: Failed to deal damage to entity: " + EntityList.func_75621_b((Entity)target) + " Waiting 3 ticks..."));
            LogHelper.dev((Object)("Grinder: Blacklisted Entities: " + DEConfig.grinderBlacklist));
            this.coolDown = 3;
        }
        if (this.coolDown == 2) {
            final List<EntityXPOrb> xp = this.field_145850_b.func_72872_a((Class)EntityXPOrb.class, this.killBox.func_72314_b(4.0, 4.0, 4.0));
            for (final EntityXPOrb orb : xp) {
                if (orb.field_70531_b < 5400) {
                    orb.field_70531_b = 5700;
                }
            }
        }
    }
    
    private EntityLivingBase findTarget() {
        if (this.killBox == null) {
            return null;
        }
        final List<EntityLivingBase> entitiesInRange = this.field_145850_b.func_175647_a((Class)EntityLivingBase.class, this.killBox, (Predicate)TileGrinder.grinderPredicate);
        EntityLivingBase found = null;
        for (final EntityLivingBase livingBase : entitiesInRange) {
            if (livingBase.func_70089_S() && !this.isBlackListed(livingBase)) {
                found = livingBase;
                LogHelper.dev((Object)("Grinder: Found next target: " + livingBase));
                if (!found.func_190530_aW()) {
                    return found;
                }
                LogHelper.dev((Object)"Grinder: Target is invulnerable! searching for softer target...");
            }
        }
        return found;
    }
    
    private boolean isBlackListed(final EntityLivingBase livingBase) {
        if (DEConfig.grinderBlacklist.isEmpty()) {
            return false;
        }
        final ResourceLocation reg = EntityList.func_191301_a((Entity)livingBase);
        return reg != null && DEConfig.grinderBlacklist.contains(reg.toString());
    }
    
    public void updateKillBox() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)Grinder.FACING);
        LogHelper.dev((Object)("Update Kill Box: " + facing));
        BlockPos pos1 = this.field_174879_c.func_177982_a(-3, -3, -3);
        BlockPos pos2 = this.field_174879_c.func_177982_a(4, 4, 4);
        pos1 = pos1.func_177982_a(facing.func_82601_c() * 4, 0, facing.func_82599_e() * 4);
        pos2 = pos2.func_177982_a(facing.func_82601_c() * 4, 0, facing.func_82599_e() * 4);
        this.killBox = new AxisAlignedBB(pos1, pos2);
    }
    
    public AxisAlignedBB getKillBoxForRender() {
        if (this.killBox == null) {
            this.updateKillBox();
        }
        return this.killBox;
    }
    
    public void updateBlock() {
        super.updateBlock();
        this.updateKillBox();
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return true;
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        return super.receiveEnergy(from, maxReceive, simulate);
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return super.getEnergyStored();
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return super.getMaxEnergyStored();
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return EnergyHelper.canExtractEnergy(stack);
    }
    
    static {
        TileGrinder.grinderPredicate = new GrinderPredicate();
    }
    
    private static class GrinderPredicate implements Predicate<EntityLivingBase>
    {
        public boolean apply(final EntityLivingBase input) {
            return !(input instanceof EntityPlayer) && input.func_70089_S();
        }
    }
}
