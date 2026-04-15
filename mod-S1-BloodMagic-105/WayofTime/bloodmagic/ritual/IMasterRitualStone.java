// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual;

import java.util.Map;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import java.util.UUID;

public interface IMasterRitualStone
{
    UUID getOwner();
    
    SoulNetwork getOwnerNetwork();
    
    boolean activateRitual(final ItemStack p0, final EntityPlayer p1, final Ritual p2);
    
    void performRitual(final World p0, final BlockPos p1);
    
    void stopRitual(final Ritual.BreakType p0);
    
    int getCooldown();
    
    void setCooldown(final int p0);
    
    boolean isActive();
    
    void setActive(final boolean p0);
    
    EnumFacing getDirection();
    
    boolean areTanksEmpty();
    
    int getRunningTime();
    
    World getWorldObj();
    
    BlockPos getBlockPos();
    
    String getNextBlockRange(final String p0);
    
    void provideInformationOfRitualToPlayer(final EntityPlayer p0);
    
    void provideInformationOfRangeToPlayer(final EntityPlayer p0, final String p1);
    
    void provideInformationOfWillConfigToPlayer(final EntityPlayer p0, final List<EnumDemonWillType> p1);
    
    void setActiveWillConfig(final EntityPlayer p0, final List<EnumDemonWillType> p1);
    
    EnumReaderBoundaries setBlockRangeByBounds(final EntityPlayer p0, final String p1, final BlockPos p2, final BlockPos p3);
    
    List<EnumDemonWillType> getActiveWillConfig();
    
    default SoulTicket ticket(final int amount) {
        return SoulTicket.block(this.getWorldObj(), this.getBlockPos(), amount);
    }
    
    AreaDescriptor getBlockRange(final String p0);
    
    void addBlockRanges(final Map<String, AreaDescriptor> p0);
    
    void addBlockRange(final String p0, final AreaDescriptor p1);
    
    void setBlockRanges(final Map<String, AreaDescriptor> p0);
    
    void setBlockRange(final String p0, final AreaDescriptor p1);
    
    Ritual getCurrentRitual();
}
