// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import com.rwtema.extrautils2.gui.backend.WidgetClickMCButtonChoices;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.power.IPower;
import com.rwtema.extrautils2.power.PowerManager;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerUpgrades;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.transfernodes.Upgrade;
import java.util.EnumSet;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraft.util.ITickable;

public abstract class TileAdvInteractor extends TilePower implements ITickable, IDynamicHandler
{
    public static final EnumSet<Upgrade> SPEED;
    public NBTSerializable.NBTEnum<RedstoneState> redstone_state;
    public NBTSerializable.Int pulses;
    public NBTSerializable.Int cooldown;
    public SingleStackHandlerUpgrades upgrades;
    public NBTSerializable.NBTBoolean powered;
    
    public TileAdvInteractor() {
        this.redstone_state = this.registerNBT("redstone", new NBTSerializable.NBTEnum<RedstoneState>(RedstoneState.OPERATE_ALWAYS));
        this.pulses = this.registerNBT("pulses", new NBTSerializable.Int());
        this.cooldown = this.registerNBT("cooldown", new NBTSerializable.Int());
        this.upgrades = this.registerNBT("upgrades", new SingleStackHandlerUpgrades((EnumSet)TileAdvInteractor.SPEED) {
            @Override
            protected void onContentsChanged() {
                TileAdvInteractor.this.func_70296_d();
                PowerManager.instance.markDirty(TileAdvInteractor.this);
            }
        });
        this.powered = this.registerNBT("powered", new NBTSerializable.NBTBoolean());
    }
    
    public static WidgetClickMCButtonChoices<RedstoneState> getRSWidget(final int x, final int y, @Nonnull final NBTSerializable.NBTEnum<RedstoneState> redstone_state, @Nullable final NBTSerializable.Int pulses) {
        final WidgetClickMCButtonChoices<RedstoneState> button = new WidgetClickMCButtonChoices<RedstoneState>(x, y) {
            @Override
            protected void onSelectedServer(final RedstoneState marker) {
                redstone_state.value = marker;
                if (pulses != null) {
                    pulses.value = 0;
                }
            }
            
            @Override
            public RedstoneState getSelectedValue() {
                return redstone_state.value;
            }
        };
        button.addChoice(RedstoneState.OPERATE_ALWAYS, new ItemStack(Items.field_151016_H), Lang.translate("Always On")).addChoice(RedstoneState.OPERATE_REDSTONE_ON, new ItemStack(Items.field_151137_ax), Lang.translate("Redstone On")).addChoice(RedstoneState.OPERATE_REDSTONE_OFF, new ItemStack(Blocks.field_150429_aA), Lang.translate("Redstone Off"));
        if (pulses != null) {
            button.addChoice(RedstoneState.OPERATE_REDSTONE_PULSE, new ItemStack(Items.field_151107_aW), Lang.translate("Redstone Pulse"));
        }
        return button;
    }
    
    protected abstract Iterable<ItemStack> getDropHandler();
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (!this.active) {
            return;
        }
        if (!this.preOperate()) {
            return;
        }
        if (this.cooldown.value > 0) {
            final NBTSerializable.Int cooldown = this.cooldown;
            cooldown.value -= 1 + this.upgrades.getLevel(Upgrade.SPEED);
            if (this.cooldown.value > 0) {
                return;
            }
        }
        switch (this.redstone_state.value) {
            case OPERATE_REDSTONE_ON: {
                if (!this.powered.value) {
                    return;
                }
                break;
            }
            case OPERATE_REDSTONE_OFF: {
                if (this.powered.value) {
                    return;
                }
                break;
            }
            case OPERATE_REDSTONE_PULSE: {
                if (this.pulses.value == 0) {
                    return;
                }
                final NBTSerializable.Int pulses = this.pulses;
                --pulses.value;
                break;
            }
        }
        while (this.cooldown.value <= 0) {
            final NBTSerializable.Int cooldown2 = this.cooldown;
            cooldown2.value += 20;
            if (!this.operate()) {
                continue;
            }
        }
    }
    
    public boolean preOperate() {
        return true;
    }
    
    protected abstract boolean operate();
    
    public void onNeighborBlockChange(final World worldIn, final BlockPos pos, final IBlockState state, final Block neighborBlock) {
        final boolean wasPowered = this.powered.value;
        final boolean newPower = worldIn.func_175687_A(pos) > 0;
        if (newPower != wasPowered && (this.powered.value = newPower) && this.redstone_state.value == RedstoneState.OPERATE_REDSTONE_PULSE) {
            final NBTSerializable.Int pulses = this.pulses;
            ++pulses.value;
        }
    }
    
    public float getPower() {
        final int level = this.upgrades.getLevel(Upgrade.SPEED);
        if (level == 0) {
            return Float.NaN;
        }
        return Upgrade.SPEED.getPowerUse(level);
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    static {
        SPEED = EnumSet.of(Upgrade.SPEED);
    }
}
