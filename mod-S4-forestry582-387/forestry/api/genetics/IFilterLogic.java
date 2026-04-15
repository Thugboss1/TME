// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.WorldServer;
import javax.annotation.Nullable;
import java.util.Collection;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.network.PacketBuffer;
import forestry.api.core.INbtReadable;
import forestry.api.core.INbtWritable;

public interface IFilterLogic extends INbtWritable, INbtReadable
{
    void writeGuiData(final PacketBuffer p0);
    
    @SideOnly(Side.CLIENT)
    void readGuiData(final PacketBuffer p0);
    
    Collection<EnumFacing> getValidDirections(final ItemStack p0, final EnumFacing p1);
    
    boolean isValid(final ItemStack p0, final EnumFacing p1);
    
    boolean isValid(final EnumFacing p0, final ItemStack p1, final IFilterData p2);
    
    boolean isValidAllelePair(final EnumFacing p0, final String p1, final String p2);
    
    IFilterRuleType getRule(final EnumFacing p0);
    
    boolean setRule(final EnumFacing p0, final IFilterRuleType p1);
    
    @Nullable
    IAllele getGenomeFilter(final EnumFacing p0, final int p1, final boolean p2);
    
    boolean setGenomeFilter(final EnumFacing p0, final int p1, final boolean p2, @Nullable final IAllele p3);
    
    void sendToServer(final EnumFacing p0, final int p1, final boolean p2, @Nullable final IAllele p3);
    
    void sendToServer(final EnumFacing p0, final IFilterRuleType p1);
    
    INetworkHandler getNetworkHandler();
    
    public interface INetworkHandler
    {
        void sendToPlayers(final IFilterLogic p0, final WorldServer p1, final EntityPlayer p2);
    }
}
