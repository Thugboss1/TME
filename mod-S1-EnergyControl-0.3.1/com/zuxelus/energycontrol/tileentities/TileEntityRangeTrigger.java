// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import com.zuxelus.energycontrol.items.ItemUpgrade;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.api.CardState;
import com.zuxelus.energycontrol.api.ICardReader;
import com.zuxelus.energycontrol.items.cards.ItemCardReader;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockHorizontal;
import com.zuxelus.energycontrol.blocks.RangeTrigger;
import com.zuxelus.energycontrol.EnergyControlConfig;
import com.zuxelus.zlib.tileentities.ITilePacketHandler;
import com.zuxelus.zlib.containers.slots.ISlotItemFilter;
import net.minecraft.util.ITickable;
import com.zuxelus.zlib.tileentities.TileEntityInventory;

public class TileEntityRangeTrigger extends TileEntityInventory implements ITickable, ISlotItemFilter, ITilePacketHandler
{
    public static final int SLOT_CARD = 0;
    public static final int SLOT_UPGRADE = 1;
    private static final int STATE_UNKNOWN = 0;
    private static final int STATE_PASSIVE = 1;
    private static final int STATE_ACTIVE = 2;
    protected int updateTicker;
    protected int tickRate;
    protected boolean init;
    private int status;
    private boolean poweredBlock;
    private boolean invertRedstone;
    public long levelStart;
    public long levelEnd;
    
    public TileEntityRangeTrigger() {
        super("tile.range_trigger.name");
        this.init = false;
        this.tickRate = EnergyControlConfig.rangeTriggerRefreshPeriod;
        this.updateTicker = this.tickRate;
        this.status = -1;
        this.invertRedstone = false;
        this.levelStart = 0L;
        this.levelEnd = 40000L;
    }
    
    public boolean getInvertRedstone() {
        return this.invertRedstone;
    }
    
    public void setInvertRedstone(final boolean value) {
        final boolean old = this.invertRedstone;
        this.invertRedstone = value;
        if (!this.field_145850_b.field_72995_K && this.invertRedstone != old) {
            this.notifyBlockUpdate();
        }
    }
    
    public void setStatus(final int value) {
        final int old = this.status;
        this.status = value;
        if (!this.field_145850_b.field_72995_K && this.status != old) {
            final IBlockState iblockstate = this.field_145850_b.func_180495_p(this.field_174879_c);
            final Block block = iblockstate.func_177230_c();
            if (block instanceof RangeTrigger) {
                final IBlockState newState = block.func_176223_P().func_177226_a((IProperty)BlockHorizontal.field_185512_D, iblockstate.func_177229_b((IProperty)BlockHorizontal.field_185512_D)).func_177226_a((IProperty)RangeTrigger.STATE, (Comparable)RangeTrigger.EnumState.getState(this.status));
                this.field_145850_b.func_180501_a(this.field_174879_c, newState, 3);
            }
            this.notifyBlockUpdate();
        }
    }
    
    public void setLevelStart(final long start) {
        if (!this.field_145850_b.field_72995_K && this.levelStart != start) {
            this.notifyBlockUpdate();
        }
        this.levelStart = start;
    }
    
    public void setLevelEnd(final long end) {
        if (!this.field_145850_b.field_72995_K && this.levelEnd != end) {
            this.notifyBlockUpdate();
        }
        this.levelEnd = end;
    }
    
    public int getStatus() {
        return this.status;
    }
    
    public boolean getPowered() {
        return this.poweredBlock;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.updateTicker-- > 0) {
                return;
            }
            this.updateTicker = this.tickRate;
            this.func_70296_d();
        }
    }
    
    public void onServerMessageReceived(final NBTTagCompound tag) {
        if (!tag.func_74764_b("type")) {
            return;
        }
        switch (tag.func_74762_e("type")) {
            case 1: {
                if (tag.func_74764_b("value")) {
                    this.setLevelStart(tag.func_74763_f("value"));
                    break;
                }
                break;
            }
            case 2: {
                if (tag.func_74764_b("value")) {
                    this.setInvertRedstone(tag.func_74762_e("value") == 1);
                    break;
                }
                break;
            }
            case 3: {
                if (tag.func_74764_b("value")) {
                    this.setLevelEnd(tag.func_74763_f("value"));
                    break;
                }
                break;
            }
        }
    }
    
    public void onClientMessageReceived(final NBTTagCompound tag) {
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 0, this.func_189517_E_());
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.readProperties(pkt.func_148857_g());
    }
    
    public NBTTagCompound func_189517_E_() {
        NBTTagCompound tag = super.func_189517_E_();
        tag = this.writeProperties(tag);
        tag.func_74757_a("poweredBlock", this.poweredBlock);
        return tag;
    }
    
    @Override
    protected void readProperties(final NBTTagCompound tag) {
        super.readProperties(tag);
        this.invertRedstone = tag.func_74767_n("invert");
        this.levelStart = tag.func_74763_f("levelStart");
        this.levelEnd = tag.func_74763_f("levelEnd");
        if (tag.func_74764_b("poweredBlock")) {
            this.poweredBlock = tag.func_74767_n("poweredBlock");
        }
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.readProperties(tag);
    }
    
    @Override
    protected NBTTagCompound writeProperties(NBTTagCompound tag) {
        tag = super.writeProperties(tag);
        tag.func_74757_a("invert", this.invertRedstone);
        tag.func_74772_a("levelStart", this.levelStart);
        tag.func_74772_a("levelEnd", this.levelEnd);
        return tag;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        return this.writeProperties(super.func_189515_b(tag));
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return oldState.func_177230_c() != newSate.func_177230_c();
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K) {
            return;
        }
        int status = 0;
        final ItemStack card = this.func_70301_a(0);
        if (ItemCardMain.isCard(card)) {
            final ItemCardReader reader = new ItemCardReader(card);
            final CardState state = ItemCardMain.updateCardNBT(card, this.field_145850_b, this.field_174879_c, reader, this.func_70301_a(1));
            if (state == CardState.OK) {
                double cur = 0.0;
                if (reader.hasField("energy")) {
                    cur = reader.getDouble("energy");
                }
                else if (reader.hasField("amount")) {
                    cur = reader.getDouble("amount");
                }
                status = ((cur > Math.max(this.levelStart, this.levelEnd) || cur < Math.min(this.levelStart, this.levelEnd)) ? 2 : 1);
            }
            else {
                status = 0;
            }
        }
        this.setStatus(status);
    }
    
    public void notifyBlockUpdate() {
        final IBlockState iblockstate = this.field_145850_b.func_180495_p(this.field_174879_c);
        final Block block = iblockstate.func_177230_c();
        if (!(block instanceof RangeTrigger)) {
            return;
        }
        final boolean newValue = this.status >= 1 && this.status == 1 != this.invertRedstone;
        if (this.poweredBlock != newValue) {
            this.poweredBlock = newValue;
            this.field_145850_b.func_175685_c(this.field_174879_c, block, false);
        }
        this.field_145850_b.func_184138_a(this.field_174879_c, iblockstate, iblockstate, 2);
    }
    
    public int func_70302_i_() {
        return 2;
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return this.isItemValid(index, stack);
    }
    
    public boolean isItemValid(final int slotIndex, final ItemStack stack) {
        if (slotIndex == 0) {
            return ItemCardMain.isCard(stack);
        }
        return stack.func_77973_b() instanceof ItemUpgrade && stack.func_77952_i() == 0;
    }
}
