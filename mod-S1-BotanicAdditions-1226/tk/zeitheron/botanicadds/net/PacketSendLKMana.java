// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.net;

import java.util.function.Supplier;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import tk.zeitheron.botanicadds.utils.ILastManaAknowledgedTile;
import com.zeitheron.hammercore.net.IPacket;

public class PacketSendLKMana implements IPacket
{
    int mana;
    long pos;
    
    public PacketSendLKMana(final ILastManaAknowledgedTile tile) {
        this.mana = tile.getCurrentMana();
        this.pos = tile.pos().func_177986_g();
    }
    
    public PacketSendLKMana() {
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("m", this.mana);
        nbt.func_74772_a("p", this.pos);
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.mana = nbt.func_74762_e("m");
        this.pos = nbt.func_74763_f("p");
    }
    
    @SideOnly(Side.CLIENT)
    public IPacket executeOnClient(final PacketContext net) {
        final ILastManaAknowledgedTile t = (ILastManaAknowledgedTile)WorldUtil.cast((Object)Minecraft.func_71410_x().field_71441_e.func_175625_s(BlockPos.func_177969_a(this.pos)), (Class)ILastManaAknowledgedTile.class);
        if (t != null) {
            t.setLastKnownMana(this.mana);
        }
        return null;
    }
    
    static {
        IPacket.handle((Class)PacketSendLKMana.class, (Supplier)PacketSendLKMana::new);
    }
}
