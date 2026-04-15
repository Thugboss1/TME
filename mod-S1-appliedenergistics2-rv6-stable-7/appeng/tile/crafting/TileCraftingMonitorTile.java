// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.crafting;

import java.util.Optional;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import appeng.util.item.AEItemStack;
import io.netty.buffer.ByteBuf;
import appeng.api.util.AEColor;
import appeng.api.storage.data.IAEItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import appeng.api.implementations.tiles.IColorableTile;

public class TileCraftingMonitorTile extends TileCraftingTile implements IColorableTile
{
    @SideOnly(Side.CLIENT)
    private Integer dspList;
    @SideOnly(Side.CLIENT)
    private boolean updateList;
    private IAEItemStack dspPlay;
    private AEColor paintedColor;
    
    public TileCraftingMonitorTile() {
        this.paintedColor = AEColor.TRANSPARENT;
    }
    
    @Override
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        final AEColor oldPaintedColor = this.paintedColor;
        this.paintedColor = AEColor.values()[data.readByte()];
        final boolean hasItem = data.readBoolean();
        if (hasItem) {
            this.dspPlay = AEItemStack.fromPacket(data);
        }
        else {
            this.dspPlay = null;
        }
        this.setUpdateList(true);
        return oldPaintedColor != this.paintedColor || c;
    }
    
    @Override
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        data.writeByte(this.paintedColor.ordinal());
        if (this.dspPlay == null) {
            data.writeBoolean(false);
        }
        else {
            data.writeBoolean(true);
            this.dspPlay.writeToPacket(data);
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        if (data.func_74764_b("paintedColor")) {
            this.paintedColor = AEColor.values()[data.func_74771_c("paintedColor")];
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        data.func_74774_a("paintedColor", (byte)this.paintedColor.ordinal());
        return data;
    }
    
    @Override
    public boolean isAccelerator() {
        return false;
    }
    
    @Override
    public boolean isStatus() {
        return true;
    }
    
    public void setJob(final IAEItemStack is) {
        if (is == null != (this.dspPlay == null)) {
            this.dspPlay = ((is == null) ? null : is.copy());
            this.markForUpdate();
        }
        else if (is != null && this.dspPlay != null && is.getStackSize() != this.dspPlay.getStackSize()) {
            this.dspPlay = is.copy();
            this.markForUpdate();
        }
    }
    
    public IAEItemStack getJobProgress() {
        return this.dspPlay;
    }
    
    @Override
    public boolean requiresTESR() {
        return this.dspPlay != null;
    }
    
    @Override
    public AEColor getColor() {
        return this.paintedColor;
    }
    
    @Override
    public boolean recolourBlock(final EnumFacing side, final AEColor newPaintedColor, final EntityPlayer who) {
        if (this.paintedColor == newPaintedColor) {
            return false;
        }
        this.paintedColor = newPaintedColor;
        this.saveChanges();
        this.markForUpdate();
        return true;
    }
    
    public Integer getDisplayList() {
        return this.dspList;
    }
    
    public void setDisplayList(final Integer dspList) {
        this.dspList = dspList;
    }
    
    public boolean isUpdateList() {
        return this.updateList;
    }
    
    public void setUpdateList(final boolean updateList) {
        this.updateList = updateList;
    }
    
    @Override
    protected ItemStack getItemFromTile(final Object obj) {
        final Optional<ItemStack> is = AEApi.instance().definitions().blocks().craftingMonitor().maybeStack(1);
        return is.orElseGet(() -> super.getItemFromTile(obj));
    }
}
