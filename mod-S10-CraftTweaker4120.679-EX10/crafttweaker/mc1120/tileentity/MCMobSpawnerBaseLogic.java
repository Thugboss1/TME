// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.tileentity;

import java.util.Objects;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IWorld;
import net.minecraft.nbt.NBTBase;
import crafttweaker.mc1120.data.NBTConverter;
import net.minecraft.nbt.NBTTagCompound;
import crafttweaker.api.data.IData;
import net.minecraft.util.ResourceLocation;
import crafttweaker.mc1120.entity.MCEntityDefinition;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import crafttweaker.api.entity.IEntityDefinition;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import crafttweaker.api.tileentity.IMobSpawnerBaseLogic;

public class MCMobSpawnerBaseLogic implements IMobSpawnerBaseLogic
{
    private final MobSpawnerBaseLogic mobSpawnerBaseLogic;
    
    public MCMobSpawnerBaseLogic(final MobSpawnerBaseLogic mobSpawnerBaseLogic) {
        this.mobSpawnerBaseLogic = mobSpawnerBaseLogic;
    }
    
    @Override
    public IEntityDefinition getEntityDefinition() {
        final ResourceLocation entityId = this.mobSpawnerBaseLogic.func_190895_g();
        if (entityId != null && ForgeRegistries.ENTITIES.containsKey(entityId)) {
            return new MCEntityDefinition((EntityEntry)ForgeRegistries.ENTITIES.getValue(entityId));
        }
        return null;
    }
    
    @Override
    public void setEntityDefinition(final IEntityDefinition entityDefinition) {
        final Object internal = entityDefinition.getInternal();
        if (internal instanceof EntityEntry) {
            this.mobSpawnerBaseLogic.func_190894_a(((EntityEntry)internal).delegate.name());
        }
    }
    
    @Override
    public void updateSpawner() {
        this.mobSpawnerBaseLogic.func_98278_g();
    }
    
    @Override
    public IData getNbtData() {
        return NBTConverter.from((NBTBase)this.mobSpawnerBaseLogic.func_189530_b(new NBTTagCompound()), true);
    }
    
    @Override
    public void setNbtData(final IData nbtData) {
        this.mobSpawnerBaseLogic.func_98270_a((NBTTagCompound)NBTConverter.from(nbtData));
    }
    
    @Override
    public void setDelayToMin() {
        this.mobSpawnerBaseLogic.func_98268_b(1);
    }
    
    @Override
    public IWorld getWorld() {
        return CraftTweakerMC.getIWorld(this.mobSpawnerBaseLogic.func_98271_a());
    }
    
    @Override
    public IBlockPos getBlockPos() {
        return CraftTweakerMC.getIBlockPos(this.mobSpawnerBaseLogic.func_177221_b());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCMobSpawnerBaseLogic that = (MCMobSpawnerBaseLogic)o;
        return Objects.equals(this.mobSpawnerBaseLogic, that.mobSpawnerBaseLogic);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.mobSpawnerBaseLogic);
    }
}
