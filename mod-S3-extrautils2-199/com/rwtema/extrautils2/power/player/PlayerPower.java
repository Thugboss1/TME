// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power.player;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.world.World;
import com.rwtema.extrautils2.power.Freq;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.power.IWorldPowerMultiplier;
import com.rwtema.extrautils2.power.IPower;

public abstract class PlayerPower implements IPower, IWorldPowerMultiplier
{
    public final int freq;
    public final int dimension;
    @Nonnull
    private final EntityPlayer player;
    public int cooldown;
    public boolean invalid;
    
    public PlayerPower(@Nonnull final EntityPlayer player) {
        this.cooldown = 20;
        this.player = player;
        if (player instanceof EntityPlayerMP) {
            this.freq = Freq.getBasePlayerFreq((EntityPlayerMP)player);
        }
        else {
            this.freq = 0;
        }
        this.dimension = player.field_70170_p.field_73011_w.getDimension();
    }
    
    @Override
    public boolean isLoaded() {
        return true;
    }
    
    @Override
    public IWorldPowerMultiplier getMultiplier() {
        return this;
    }
    
    @Override
    public int frequency() {
        return this.freq;
    }
    
    @Override
    public World world() {
        return null;
    }
    
    @Override
    public float multiplier(final World world) {
        final EntityPlayerMP playerMP = this.getPlayerMP();
        if (this.invalid || !FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181057_v().contains(playerMP)) {
            return 0.0f;
        }
        return this.power((EntityPlayer)playerMP);
    }
    
    @Nonnull
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    @Nonnull
    public EntityPlayerMP getPlayerMP() {
        return (EntityPlayerMP)this.player;
    }
    
    public abstract float power(final EntityPlayer p0);
    
    @Override
    public final float getPower() {
        return 1.0f;
    }
    
    public void onAdd() {
    }
    
    public void onRemove() {
    }
    
    public void update(final boolean selected, final ItemStack params) {
    }
    
    public boolean shouldOveride(final EntityPlayer player, final PlayerPower other) {
        return false;
    }
    
    public void tick() {
    }
    
    public void onAddClient() {
    }
    
    public void onRemoveClient() {
    }
    
    public void tickClient() {
    }
    
    @Nullable
    @Override
    public BlockPos getLocation() {
        return null;
    }
    
    public boolean shouldSustain(final ItemStack stack) {
        return true;
    }
}
