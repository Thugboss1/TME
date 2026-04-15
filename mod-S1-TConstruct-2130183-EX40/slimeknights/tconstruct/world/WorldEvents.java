// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.world;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import slimeknights.tconstruct.world.worldgen.SlimeIslandGenerator;
import slimeknights.tconstruct.world.worldgen.MagmaSlimeIslandGenerator;
import net.minecraft.entity.EnumCreatureType;
import net.minecraftforge.event.world.WorldEvent;
import slimeknights.tconstruct.world.entity.EntityBlueSlime;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.world.biome.Biome;

public class WorldEvents
{
    Biome.SpawnListEntry magmaSlimeSpawn;
    Biome.SpawnListEntry blueSlimeSpawn;
    
    public WorldEvents() {
        this.magmaSlimeSpawn = new Biome.SpawnListEntry((Class)EntityMagmaCube.class, 150, 4, 6);
        this.blueSlimeSpawn = new Biome.SpawnListEntry((Class)EntityBlueSlime.class, 15, 2, 4);
    }
    
    @SubscribeEvent
    public void extraSlimeSpawn(final WorldEvent.PotentialSpawns event) {
        if (event.getType() == EnumCreatureType.MONSTER) {
            if (MagmaSlimeIslandGenerator.INSTANCE.isSlimeIslandAt(event.getWorld(), event.getPos().func_177979_c(3))) {
                event.getList().clear();
                event.getList().add(this.magmaSlimeSpawn);
            }
            if (SlimeIslandGenerator.INSTANCE.isSlimeIslandAt(event.getWorld(), event.getPos().func_177979_c(3))) {
                event.getList().clear();
                event.getList().add(this.blueSlimeSpawn);
            }
        }
    }
}
