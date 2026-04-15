// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.player;

import java.util.Objects;
import net.minecraft.nbt.NBTBase;
import crafttweaker.mc1120.data.NBTConverter;
import net.minecraft.nbt.NBTTagCompound;
import crafttweaker.api.data.IData;
import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.api.player.IPlayer;
import net.minecraft.util.FoodStats;
import crafttweaker.api.player.IFoodStats;

public class MCFoodStats implements IFoodStats
{
    private final FoodStats foodStats;
    
    public MCFoodStats(final FoodStats foodStats) {
        this.foodStats = foodStats;
    }
    
    @Override
    public void addStats(final int foodValue, final float saturationLevel) {
        this.foodStats.func_75122_a(foodValue, saturationLevel);
    }
    
    @Override
    public void onUpdate(final IPlayer player) {
        this.foodStats.func_75118_a((EntityPlayer)player.getInternal());
    }
    
    @Override
    public IData asNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        this.foodStats.func_75117_b(tag);
        return NBTConverter.from((NBTBase)tag, true);
    }
    
    @Override
    public int getFoodLevel() {
        return this.foodStats.func_75116_a();
    }
    
    @Override
    public void setFootLevel(final int foodLevel) {
        this.foodStats.func_75114_a(foodLevel);
    }
    
    @Override
    public boolean needFood() {
        return this.foodStats.func_75121_c();
    }
    
    @Override
    public void addExhaustion(final float exhaustion) {
        this.foodStats.func_75113_a(exhaustion);
    }
    
    @Override
    public float getSaturationLevel() {
        return this.foodStats.func_75115_e();
    }
    
    @Override
    public void setSaturationLevel(final float saturationLevel) {
        this.foodStats.func_75113_a(saturationLevel - this.getSaturationLevel());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCFoodStats that = (MCFoodStats)o;
        return Objects.equals(this.foodStats, that.foodStats);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.foodStats);
    }
}
