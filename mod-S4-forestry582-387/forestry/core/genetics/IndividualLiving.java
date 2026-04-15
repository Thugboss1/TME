// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import net.minecraft.world.World;
import javax.annotation.Nullable;
import forestry.api.genetics.IGenome;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.genetics.IIndividualLiving;

public abstract class IndividualLiving extends Individual implements IIndividualLiving
{
    private int health;
    private int maxHealth;
    
    protected IndividualLiving() {
    }
    
    protected IndividualLiving(final int newHealth) {
        this.maxHealth = newHealth;
        this.health = newHealth;
    }
    
    protected IndividualLiving(final NBTTagCompound nbt) {
        super(nbt);
        this.health = nbt.func_74762_e("Health");
        this.maxHealth = nbt.func_74762_e("MaxH");
    }
    
    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.writeToNBT(nbttagcompound);
        nbttagcompound.func_74768_a("Health", this.health);
        nbttagcompound.func_74768_a("MaxH", this.maxHealth);
        final NBTTagCompound nbtGenome = new NBTTagCompound();
        this.getGenome().writeToNBT(nbtGenome);
        nbttagcompound.func_74782_a("Genome", (NBTBase)nbtGenome);
        if (this.getMate() != null) {
            final NBTTagCompound nbtMate = new NBTTagCompound();
            this.getMate().writeToNBT(nbtMate);
            nbttagcompound.func_74782_a("Mate", (NBTBase)nbtMate);
        }
        return nbttagcompound;
    }
    
    @Nullable
    @Override
    public abstract IGenome getMate();
    
    @Override
    public boolean isAlive() {
        return this.health > 0;
    }
    
    @Override
    public int getHealth() {
        return this.health;
    }
    
    @Override
    public final void setHealth(int health) {
        if (health < 0) {
            health = 0;
        }
        else if (health > this.getMaxHealth()) {
            health = this.getMaxHealth();
        }
        this.health = health;
    }
    
    @Override
    public int getMaxHealth() {
        return this.maxHealth;
    }
    
    @Override
    public void age(final World world, final float lifespanModifier) {
        if (lifespanModifier < 0.001f) {
            this.setHealth(0);
            return;
        }
        float ageModifier;
        for (ageModifier = 1.0f / lifespanModifier; ageModifier > 1.0f; --ageModifier) {
            this.decreaseHealth();
        }
        if (world.field_73012_v.nextFloat() < ageModifier) {
            this.decreaseHealth();
        }
    }
    
    private void decreaseHealth() {
        if (this.health > 0) {
            this.setHealth(this.health - 1);
        }
    }
}
