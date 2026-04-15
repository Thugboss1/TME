// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.genetics;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.genetics.IHousing;

class VirtualHousing implements IHousing
{
    private final EntityPlayer player;
    
    public VirtualHousing(final EntityPlayer player) {
        this.player = player;
    }
    
    public int getXCoord() {
        return (int)this.player.field_70165_t;
    }
    
    public int getYCoord() {
        return (int)this.player.field_70163_u;
    }
    
    public int getZCoord() {
        return (int)this.player.field_70161_v;
    }
    
    public EnumTemperature getTemperature() {
        return EnumTemperature.getFromValue(this.getBiome().func_185353_n());
    }
    
    public EnumHumidity getHumidity() {
        return EnumHumidity.getFromValue(this.getBiome().func_76727_i());
    }
    
    public World getWorld() {
        return this.player.field_70170_p;
    }
    
    public GameProfile getOwnerName() {
        return this.player.func_146103_bH();
    }
    
    public Biome getBiome() {
        return this.player.field_70170_p.func_180494_b(this.getCoordinates());
    }
    
    public BlockPos getCoordinates() {
        return new BlockPos(this.getXCoord(), this.getYCoord(), this.getZCoord());
    }
}
