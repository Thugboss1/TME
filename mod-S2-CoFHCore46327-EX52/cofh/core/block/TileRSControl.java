// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.block;

import net.minecraft.util.SoundEvent;
import cofh.core.audio.SoundTile;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.audio.ISound;
import cofh.core.util.helpers.ServerHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.util.helpers.SoundHelper;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTBase;
import cofh.core.network.PacketCore;
import cofh.core.util.helpers.RedstoneControlHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.audio.ISoundSource;
import cofh.api.tileentity.IRedstoneControl;

public abstract class TileRSControl extends TileNameable implements IRedstoneControl, ISoundSource
{
    public boolean isActive;
    public boolean wasActive;
    protected int powerLevel;
    protected boolean isPowered;
    protected boolean wasPowered;
    protected ControlMode rsMode;
    
    public TileRSControl() {
        this.rsMode = ControlMode.DISABLED;
    }
    
    @Override
    protected boolean readPortableTagInternal(final EntityPlayer player, final NBTTagCompound tag) {
        this.rsMode = RedstoneControlHelper.getControlFromNBT(tag);
        return true;
    }
    
    @Override
    protected boolean writePortableTagInternal(final EntityPlayer player, final NBTTagCompound tag) {
        RedstoneControlHelper.setItemStackTagRS(tag, this);
        return true;
    }
    
    @Override
    public void blockPlaced() {
        this.onNeighborBlockChange();
    }
    
    @Override
    public void onNeighborBlockChange() {
        this.wasPowered = this.isPowered;
        this.powerLevel = this.field_145850_b.func_175687_A(this.field_174879_c);
        this.isPowered = (this.powerLevel > 0);
        if (this.wasPowered != this.isPowered && this.sendRedstoneUpdates()) {
            PacketCore.sendRSPowerUpdatePacketToClients(this, this.field_145850_b, this.field_174879_c);
            this.onRedstoneUpdate();
        }
    }
    
    public void onRedstoneUpdate() {
    }
    
    protected boolean sendRedstoneUpdates() {
        return false;
    }
    
    public final boolean redstoneControlOrDisable() {
        return this.rsMode.isDisabled() || this.isPowered == this.rsMode.getState();
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.isActive = nbt.func_74767_n("Active");
        final NBTTagCompound rsTag = nbt.func_74775_l("RS");
        this.isPowered = rsTag.func_74767_n("Power");
        this.powerLevel = rsTag.func_74771_c("Level");
        this.rsMode = ControlMode.values()[rsTag.func_74771_c("Mode")];
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74757_a("Active", this.isActive);
        final NBTTagCompound rsTag = new NBTTagCompound();
        rsTag.func_74757_a("Power", this.isPowered);
        rsTag.func_74774_a("Level", (byte)this.powerLevel);
        rsTag.func_74774_a("Mode", (byte)this.rsMode.ordinal());
        nbt.func_74782_a("RS", (NBTBase)rsTag);
        return nbt;
    }
    
    @Override
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addBool(this.isPowered);
        payload.addByte(this.rsMode.ordinal());
        payload.addBool(this.isActive);
        return payload;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.isPowered = payload.getBool();
        this.rsMode = ControlMode.values()[payload.getByte()];
        final boolean curActive = this.isActive;
        this.isActive = payload.getBool();
        if (!curActive && this.isActive && this.getSoundEvent() != null) {
            SoundHelper.playSound(this.getSound());
        }
    }
    
    @Override
    public final void setPowered(final boolean isPowered) {
        this.wasPowered = this.isPowered;
        this.isPowered = isPowered;
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            this.callBlockUpdate();
        }
    }
    
    @Override
    public final boolean isPowered() {
        return this.isPowered;
    }
    
    @Override
    public final boolean setControl(final ControlMode control) {
        this.rsMode = control;
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            PacketCore.sendRSConfigUpdatePacketToServer(this, this.field_174879_c);
        }
        else {
            this.onRedstoneUpdate();
        }
        return true;
    }
    
    @Override
    public final ControlMode getControl() {
        return this.rsMode;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ISound getSound() {
        return (ISound)new SoundTile(this, this.getSoundEvent(), this.getVolume(), 1.0f, true, 0, new Vec3d((Vec3i)this.field_174879_c).func_72441_c(0.5, 0.5, 0.5));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldPlaySound() {
        return !this.field_145846_f && this.isActive;
    }
    
    protected float getVolume() {
        return 1.0f;
    }
    
    protected SoundEvent getSoundEvent() {
        return null;
    }
}
