// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.tiles;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;

public class TileCandle extends TileEntity
{
    private int colour;
    private boolean lit;
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 0, this.func_189517_E_());
    }
    
    @SideOnly(Side.CLIENT)
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        super.onDataPacket(net, pkt);
        final NBTTagCompound nbt = pkt.func_148857_g();
        this.handleUpdateTag(nbt);
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189517_E_();
        return this.func_189515_b(tag);
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        this.func_145839_a(tag);
    }
    
    public void onPacketUpdate(final int colour, final boolean isLit) {
        this.colour = colour;
        this.lit = isLit;
    }
    
    public void func_145839_a(final NBTTagCompound tagRoot) {
        super.func_145839_a(tagRoot);
        this.colour = tagRoot.func_74762_e("colour");
        this.lit = tagRoot.func_74767_n("lit");
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound tagRoot) {
        tagRoot = super.func_189515_b(tagRoot);
        tagRoot.func_74768_a("colour", this.colour);
        tagRoot.func_74757_a("lit", this.lit);
        return tagRoot;
    }
    
    public boolean isLit() {
        return this.lit;
    }
    
    public void setLit(final boolean lit) {
        this.lit = lit;
    }
    
    public int getColour() {
        return this.colour;
    }
    
    public void setColour(final int value) {
        this.colour = value;
    }
    
    public void addColour(final int colour2) {
        final int[] myColour = fromIntColour(this.colour);
        final int[] addColour = fromIntColour(colour2);
        this.colour = toIntColour((addColour[0] + myColour[0]) / 2, (addColour[0] + myColour[0]) / 2, (addColour[2] + myColour[2]) / 2);
    }
    
    private static int[] fromIntColour(final int value) {
        final int[] cs = { (value & 0xFF0000) >> 16, (value & 0xFF00) >> 8, value & 0xFF };
        return cs;
    }
    
    private static int toIntColour(final int r, final int g, final int b) {
        return r << 16 | g << 8 | b;
    }
}
