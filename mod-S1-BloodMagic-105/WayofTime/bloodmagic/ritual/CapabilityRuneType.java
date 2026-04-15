// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual;

import java.util.concurrent.Callable;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityRuneType
{
    public static class RuneTypeStorage implements Capability.IStorage<IRitualStone.Tile>
    {
        public NBTBase writeNBT(final Capability<IRitualStone.Tile> capability, final IRitualStone.Tile instance, final EnumFacing side) {
            return (NBTBase)new NBTTagByte((byte)instance.getRuneType().ordinal());
        }
        
        public void readNBT(final Capability<IRitualStone.Tile> capability, final IRitualStone.Tile instance, final EnumFacing side, final NBTBase nbt) {
            instance.setRuneType(EnumRuneType.byMetadata(((NBTTagByte)nbt).func_150290_f()));
        }
    }
    
    public static class RuneTypeWrapper implements IRitualStone.Tile
    {
        private EnumRuneType type;
        
        public RuneTypeWrapper() {
            this.type = EnumRuneType.BLANK;
        }
        
        @Override
        public boolean isRuneType(final EnumRuneType runeType) {
            return this.type == runeType;
        }
        
        @Override
        public EnumRuneType getRuneType() {
            return this.type;
        }
        
        @Override
        public void setRuneType(final EnumRuneType runeType) {
            this.type = runeType;
        }
    }
    
    public static class Factory implements Callable<IRitualStone.Tile>
    {
        @Override
        public IRitualStone.Tile call() throws Exception {
            return new RuneTypeWrapper();
        }
    }
}
