// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import java.util.Iterator;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.nbt.NBTBase;
import noppes.npcs.NBTTags;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import java.util.ArrayList;
import noppes.npcs.entity.EntityNPCInterface;
import java.util.List;

public class JobGuard extends JobInterface
{
    public List<String> targets;
    
    public JobGuard(final EntityNPCInterface npc) {
        super(npc);
        this.targets = new ArrayList<String>();
    }
    
    public boolean isEntityApplicable(final Entity entity) {
        return !(entity instanceof EntityPlayer) && !(entity instanceof EntityNPCInterface) && this.targets.contains("entity." + EntityList.func_75621_b(entity) + ".name");
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74782_a("GuardTargets", (NBTBase)NBTTags.nbtStringList(this.targets));
        return nbttagcompound;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        this.targets = NBTTags.getStringList(nbttagcompound.func_150295_c("GuardTargets", 10));
        if (nbttagcompound.func_74767_n("GuardAttackAnimals")) {
            for (final EntityEntry ent : ForgeRegistries.ENTITIES.getValues()) {
                final Class<? extends Entity> cl = ent.getEntityClass();
                final String name = "entity." + ent.getName() + ".name";
                if (EntityAnimal.class.isAssignableFrom(cl) && !this.targets.contains(name)) {
                    this.targets.add(name);
                }
            }
        }
        if (nbttagcompound.func_74767_n("GuardAttackMobs")) {
            for (final EntityEntry ent : ForgeRegistries.ENTITIES.getValues()) {
                final Class<? extends Entity> cl = ent.getEntityClass();
                final String name = "entity." + ent.getName() + ".name";
                if (EntityMob.class.isAssignableFrom(cl) && !EntityCreeper.class.isAssignableFrom(cl) && !this.targets.contains(name)) {
                    this.targets.add(name);
                }
            }
        }
        if (nbttagcompound.func_74767_n("GuardAttackCreepers")) {
            for (final EntityEntry ent : ForgeRegistries.ENTITIES.getValues()) {
                final Class<? extends Entity> cl = ent.getEntityClass();
                final String name = "entity." + ent.getName() + ".name";
                if (EntityCreeper.class.isAssignableFrom(cl) && !this.targets.contains(name)) {
                    this.targets.add(name);
                }
            }
        }
    }
}
