// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.net;

import java.util.function.Supplier;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.Botania;
import tk.zeitheron.botanicadds.blocks.tiles.TileGaiaPlate;
import net.minecraft.util.math.Vec3i;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import com.zeitheron.hammercore.net.IPacket;

public class PacketGaiaPlateEffect implements IPacket
{
    public BlockPos pos;
    
    public void setPos(final BlockPos pos) {
        this.pos = pos;
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74772_a("Pos", this.pos.func_177986_g());
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.pos = BlockPos.func_177969_a(nbt.func_74763_f("Pos"));
    }
    
    public IPacket executeOnClient(final PacketContext net) {
        final TileEntity te = Minecraft.func_71410_x().field_71441_e.func_175625_s(new BlockPos((Vec3i)this.pos));
        if (te instanceof TileGaiaPlate && ((TileGaiaPlate)te).maxMana != 0) {
            final int ticks = (int)(100.0 * (((TileGaiaPlate)te).getCurrentMana() / (double)((TileGaiaPlate)te).maxMana));
            final int totalSpiritCount = 3;
            final double tickIncrement = 360.0 / totalSpiritCount;
            final int speed = 5;
            double wticks = ticks * speed - tickIncrement;
            final double r = Math.sin((ticks - 100) / 10.0) * 2.0;
            final double g = Math.sin(wticks * 3.141592653589793 / 180.0 * 0.55);
            for (int i = 0; i < totalSpiritCount; ++i) {
                final double x = this.pos.func_177958_n() + Math.sin(wticks * 3.141592653589793 / 180.0) * r + 0.5;
                final double y = this.pos.func_177956_o() + 0.25 + Math.abs(r) * 0.7;
                final double z = this.pos.func_177952_p() + Math.cos(wticks * 3.141592653589793 / 180.0) * r + 0.5;
                wticks += tickIncrement;
                final float[] colorsfx = { 0.0f, ticks / 100.0f, 1.0f - ticks / 100.0f };
                Botania.proxy.wispFX(x, y, z, colorsfx[0], colorsfx[1], colorsfx[2], 0.85f, (float)g * 0.05f, 0.25f);
                Botania.proxy.wispFX(x, y, z, colorsfx[0], colorsfx[1], colorsfx[2], (float)Math.random() * 0.1f + 0.1f, (float)(Math.random() - 0.5) * 0.05f, (float)(Math.random() - 0.5) * 0.05f, (float)(Math.random() - 0.5) * 0.05f, 0.9f);
                if (ticks == 100) {
                    for (int j = 0; j < 15; ++j) {
                        Botania.proxy.wispFX(this.pos.func_177958_n() + 0.5, this.pos.func_177956_o() + 0.5, this.pos.func_177956_o() + 0.5, colorsfx[0], colorsfx[1], colorsfx[2], (float)Math.random() * 0.15f + 0.15f, (float)(Math.random() - 0.5) * 0.125f, (float)(Math.random() - 0.5) * 0.125f, (float)(Math.random() - 0.5) * 0.125f);
                    }
                }
            }
        }
        return null;
    }
    
    static {
        IPacket.handle((Class)PacketGaiaPlateEffect.class, (Supplier)PacketGaiaPlateEffect::new);
    }
}
