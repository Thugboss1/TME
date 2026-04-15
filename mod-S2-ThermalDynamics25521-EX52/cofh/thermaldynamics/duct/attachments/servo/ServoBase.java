// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.servo;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.vec.Translation;
import codechicken.lib.render.pipeline.IVertexOperation;
import cofh.thermaldynamics.render.RenderDuct;
import codechicken.lib.vec.uv.IconTransformation;
import cofh.thermaldynamics.init.TDTextures;
import codechicken.lib.vec.Vector3;
import codechicken.lib.render.CCRenderState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.world.IBlockAccess;
import cofh.core.network.PacketBase;
import cofh.api.tileentity.IRedstoneControl;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import cofh.thermaldynamics.init.TDItems;
import net.minecraft.item.ItemStack;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.core.util.helpers.StringHelper;
import cofh.thermaldynamics.ThermalDynamics;
import net.minecraft.tileentity.TileEntity;
import cofh.thermaldynamics.duct.attachments.ConnectionBase;

public abstract class ServoBase extends ConnectionBase
{
    public static final String[] NAMES;
    static boolean[] redstoneControl;
    protected TileEntity myTile;
    
    public static void initialize() {
        final String category = "Attachment.Servo.";
        for (int i = 0; i < ServoBase.NAMES.length; ++i) {
            ServoBase.redstoneControl[i] = ThermalDynamics.CONFIG.get(category + StringHelper.titleCase(ServoBase.NAMES[i]), "RedstoneControl", ServoBase.redstoneControl[i]);
        }
    }
    
    public static boolean canAlterRS(final int type) {
        return ServoBase.redstoneControl[type % ServoBase.redstoneControl.length];
    }
    
    public ServoBase(final TileGrid tile, final byte side) {
        super(tile, side);
    }
    
    public ServoBase(final TileGrid tile, final byte side, final int type) {
        super(tile, side, type);
    }
    
    @Override
    public boolean isServo() {
        return true;
    }
    
    @Override
    public boolean isFilter() {
        return false;
    }
    
    @Override
    public boolean canSend() {
        return true;
    }
    
    @Override
    public String getName() {
        return "item.thermaldynamics.servo." + this.type + ".name";
    }
    
    @Override
    public boolean allowDuctConnection() {
        return false;
    }
    
    @Override
    public boolean canAlterRS() {
        return canAlterRS(this.type);
    }
    
    @Override
    public ItemStack getPickBlock() {
        return new ItemStack((Item)TDItems.itemServo, 1, this.type);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        super.readFromNBT(tag);
        this.isPowered = tag.func_74767_n("power");
        if (this.canAlterRS()) {
            this.rsMode = IRedstoneControl.ControlMode.values()[tag.func_74771_c("rsMode")];
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.func_74757_a("power", this.isPowered);
        if (this.canAlterRS()) {
            tag.func_74774_a("rsMode", (byte)this.rsMode.ordinal());
        }
    }
    
    @Override
    public void addDescriptionToPacket(final PacketBase packet) {
        super.addDescriptionToPacket(packet);
        packet.addBool(this.isPowered);
        if (this.canAlterRS()) {
            packet.addByte(this.rsMode.ordinal());
        }
    }
    
    @Override
    public void getDescriptionFromPacket(final PacketBase packet) {
        super.getDescriptionFromPacket(packet);
        this.isPowered = packet.getBool();
        if (this.canAlterRS()) {
            this.rsMode = IRedstoneControl.ControlMode.values()[packet.getByte()];
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean render(final IBlockAccess world, final BlockRenderLayer layer, final CCRenderState ccRenderState) {
        if (layer != BlockRenderLayer.CUTOUT) {
            return false;
        }
        final Translation trans = Vector3.fromTileCenter((TileEntity)this.baseTile).translation();
        final IconTransformation iconTrans = new IconTransformation(TDTextures.SERVO_BASE[this.stuffed][this.type]);
        RenderDuct.modelConnection[this.isPowered ? 1 : 2][this.side].render(ccRenderState, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)iconTrans });
        return true;
    }
    
    @Override
    public void writePortableData(final EntityPlayer player, final NBTTagCompound tag) {
        super.writePortableData(player, tag);
        tag.func_74778_a("DisplayType", "item.thermaldynamics.servo.0.name");
    }
    
    static {
        NAMES = new String[] { "basic", "hardened", "reinforced", "signalum", "resonant" };
        ServoBase.redstoneControl = new boolean[] { true, true, true, true, true };
    }
}
