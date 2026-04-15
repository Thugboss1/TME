// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.network;

import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;

public interface INetwork
{
    public interface GuiNBT extends ReceiveGuiNBT, SendGuiNBT
    {
    }
    
    public interface ReceiveGuiNBT
    {
        void receiveGuiNBTOnServer(final EntityPlayer p0, final String p1, final NBTTagCompound p2);
        
        @SideOnly(Side.CLIENT)
        void receiveGuiNBTOnClient(final EntityPlayer p0, final String p1, final NBTTagCompound p2);
    }
    
    public interface SendGuiNBT
    {
        void sendGuiNBTToClient(final Map<String, NBTTagCompound> p0);
    }
    
    public interface TilePacketSync
    {
        void syncToNBT(final NBTTagCompound p0);
        
        void syncFromNBT(final NBTTagCompound p0);
    }
}
