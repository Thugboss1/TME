// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IFilterRuleType;
import forestry.api.genetics.IFilterData;
import java.util.Collections;
import java.util.Collection;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import forestry.api.genetics.IFilterLogic;

public final class FakeFilterLogic implements IFilterLogic
{
    public static final FakeFilterLogic INSTANCE;
    
    private FakeFilterLogic() {
    }
    
    @Override
    public void writeGuiData(final PacketBuffer data) {
    }
    
    @Override
    public void readGuiData(final PacketBuffer data) {
    }
    
    @Override
    public Collection<EnumFacing> getValidDirections(final ItemStack itemStack, final EnumFacing from) {
        return (Collection<EnumFacing>)Collections.emptySet();
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack, final EnumFacing facing) {
        return false;
    }
    
    @Override
    public boolean isValid(final EnumFacing facing, final ItemStack itemStack, final IFilterData filterData) {
        return false;
    }
    
    @Override
    public boolean isValidAllelePair(final EnumFacing orientation, final String activeUID, final String inactiveUID) {
        return false;
    }
    
    @Override
    public IFilterRuleType getRule(final EnumFacing facing) {
        return DefaultFilterRuleType.CLOSED;
    }
    
    @Override
    public boolean setRule(final EnumFacing facing, final IFilterRuleType rule) {
        return false;
    }
    
    @Nullable
    @Override
    public IAllele getGenomeFilter(final EnumFacing facing, final int index, final boolean active) {
        return null;
    }
    
    @Override
    public boolean setGenomeFilter(final EnumFacing facing, final int index, final boolean active, @Nullable final IAllele allele) {
        return false;
    }
    
    @Override
    public void sendToServer(final EnumFacing facing, final int index, final boolean active, @Nullable final IAllele allele) {
    }
    
    @Override
    public INetworkHandler getNetworkHandler() {
        return (l, s, p) -> {};
    }
    
    @Override
    public void sendToServer(final EnumFacing facing, final IFilterRuleType rule) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        return nbt;
    }
    
    static {
        INSTANCE = new FakeFilterLogic();
    }
}
