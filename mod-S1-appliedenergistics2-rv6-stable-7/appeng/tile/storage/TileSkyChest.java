// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.storage;

import net.minecraft.item.ItemStack;
import appeng.util.inv.InvOperation;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.IItemHandler;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import appeng.util.inv.IAEAppEngInventory;
import appeng.tile.inventory.AppEngInternalInventory;
import net.minecraft.util.ITickable;
import appeng.tile.AEBaseInvTile;

public class TileSkyChest extends AEBaseInvTile implements ITickable
{
    private final AppEngInternalInventory inv;
    private int numPlayersUsing;
    private long lastEvent;
    private float lidAngle;
    private float prevLidAngle;
    
    public TileSkyChest() {
        this.inv = new AppEngInternalInventory(this, 36);
    }
    
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        data.writeBoolean(this.getPlayerOpen() > 0);
    }
    
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        final int wasOpen = this.getPlayerOpen();
        this.setPlayerOpen(data.readBoolean() ? 1 : 0);
        if (wasOpen != this.getPlayerOpen()) {
            this.setLastEvent(System.currentTimeMillis());
        }
        return c;
    }
    
    public boolean requiresTESR() {
        return true;
    }
    
    public boolean canRenderBreaking() {
        return true;
    }
    
    @Override
    public IItemHandler getInternalInventory() {
        return (IItemHandler)this.inv;
    }
    
    public void openInventory(final EntityPlayer player) {
        if (!player.func_175149_v()) {
            this.setPlayerOpen(this.getPlayerOpen() + 1);
            this.field_145850_b.func_175641_c(this.field_174879_c, this.func_145838_q(), 1, this.numPlayersUsing);
            this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), true);
            this.field_145850_b.func_175685_c(this.field_174879_c.func_177977_b(), this.func_145838_q(), true);
            if (this.getPlayerOpen() == 1) {
                this.func_145831_w().func_184148_a(player, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, SoundEvents.field_187657_V, SoundCategory.BLOCKS, 0.5f, this.func_145831_w().field_73012_v.nextFloat() * 0.1f + 0.9f);
                this.markForUpdate();
            }
        }
    }
    
    public void closeInventory(final EntityPlayer player) {
        if (!player.func_175149_v()) {
            this.setPlayerOpen(this.getPlayerOpen() - 1);
            this.field_145850_b.func_175641_c(this.field_174879_c, this.func_145838_q(), 1, this.numPlayersUsing);
            this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), true);
            this.field_145850_b.func_175685_c(this.field_174879_c.func_177977_b(), this.func_145838_q(), true);
            if (this.getPlayerOpen() < 0) {
                this.setPlayerOpen(0);
            }
            if (this.getPlayerOpen() == 0) {
                this.func_145831_w().func_184148_a(player, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, SoundEvents.field_187651_T, SoundCategory.BLOCKS, 0.5f, this.func_145831_w().field_73012_v.nextFloat() * 0.1f + 0.9f);
                this.markForUpdate();
            }
        }
    }
    
    public void func_73660_a() {
        final int i = this.field_174879_c.func_177958_n();
        final int j = this.field_174879_c.func_177956_o();
        final int k = this.field_174879_c.func_177952_p();
        this.prevLidAngle = this.lidAngle;
        final float f1 = 0.1f;
        if ((this.numPlayersUsing == 0 && this.lidAngle > 0.0f) || (this.numPlayersUsing > 0 && this.lidAngle < 1.0f)) {
            final float f2 = this.lidAngle;
            if (this.numPlayersUsing > 0) {
                this.lidAngle += 0.1f;
            }
            else {
                this.lidAngle -= 0.1f;
            }
            if (this.lidAngle > 1.0f) {
                this.lidAngle = 1.0f;
            }
            final float f3 = 0.5f;
            if (this.lidAngle < 0.0f) {
                this.lidAngle = 0.0f;
            }
        }
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
    }
    
    public float getLidAngle() {
        return this.lidAngle;
    }
    
    public void setLidAngle(final float lidAngle) {
        this.lidAngle = lidAngle;
    }
    
    public float getPrevLidAngle() {
        return this.prevLidAngle;
    }
    
    public void setPrevLidAngle(final float prevLidAngle) {
        this.prevLidAngle = prevLidAngle;
    }
    
    public int getPlayerOpen() {
        return this.numPlayersUsing;
    }
    
    private void setPlayerOpen(final int playerOpen) {
        this.numPlayersUsing = playerOpen;
    }
    
    public long getLastEvent() {
        return this.lastEvent;
    }
    
    private void setLastEvent(final long lastEvent) {
        this.lastEvent = lastEvent;
    }
}
