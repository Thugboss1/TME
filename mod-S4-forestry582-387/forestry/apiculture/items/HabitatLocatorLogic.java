// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import net.minecraftforge.common.BiomeDictionary;
import forestry.core.network.IForestryPacketClient;
import forestry.core.utils.NetworkUtil;
import forestry.apiculture.network.packets.PacketHabitatBiomePointer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import forestry.apiculture.render.TextureHabitatLocator;
import java.util.Collection;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.apiculture.IBee;
import java.util.HashSet;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import java.util.Set;

public class HabitatLocatorLogic
{
    private static final int maxChecksPerTick = 100;
    private static final int maxSearchRadiusIterations = 500;
    private static final int spacing = 20;
    private static final int minBiomeRadius = 8;
    private static final Set<Biome> waterBiomes;
    private static final Set<Biome> netherBiomes;
    private static final Set<Biome> endBiomes;
    private Set<Biome> targetBiomes;
    private boolean biomeFound;
    private int searchRadiusIteration;
    private int searchAngleIteration;
    @Nullable
    private BlockPos searchCenter;
    
    public HabitatLocatorLogic() {
        this.targetBiomes = new HashSet<Biome>();
        this.biomeFound = false;
        this.searchRadiusIteration = 0;
        this.searchAngleIteration = 0;
    }
    
    public boolean isBiomeFound() {
        return this.biomeFound;
    }
    
    public Set<Biome> getTargetBiomes() {
        return this.targetBiomes;
    }
    
    public void startBiomeSearch(final IBee bee, final EntityPlayer player) {
        this.targetBiomes = new HashSet<Biome>(bee.getSuitableBiomes());
        this.searchAngleIteration = 0;
        this.searchRadiusIteration = 0;
        this.biomeFound = false;
        this.searchCenter = player.func_180425_c();
        final Biome currentBiome = player.field_70170_p.func_180494_b(this.searchCenter);
        removeInvalidBiomes(currentBiome, this.targetBiomes);
        if (player.field_70170_p.field_72995_K) {
            TextureHabitatLocator.getInstance().setTargetCoordinates(null);
        }
    }
    
    public void onUpdate(final World world, final Entity player) {
        if (world.field_72995_K) {
            return;
        }
        if (this.targetBiomes.isEmpty()) {
            return;
        }
        if (this.biomeFound && world.func_82737_E() % 20L != 0L) {
            return;
        }
        final BlockPos target = this.findNearestBiome(player, this.targetBiomes);
        if (target != null && player instanceof EntityPlayerMP) {
            NetworkUtil.sendToPlayer(new PacketHabitatBiomePointer(target), (EntityPlayer)player);
            this.biomeFound = true;
        }
    }
    
    @Nullable
    private BlockPos findNearestBiome(final Entity player, final Collection<Biome> biomesToSearch) {
        if (this.searchCenter == null) {
            return null;
        }
        final BlockPos playerPos = player.func_180425_c();
        BlockPos coordinates = getChunkCoordinates(playerPos, player.field_70170_p, biomesToSearch);
        if (coordinates != null) {
            this.searchAngleIteration = 0;
            this.searchRadiusIteration = 0;
            return playerPos;
        }
        final int radius = 20 * (this.searchRadiusIteration + 1);
        double angleSpacing = 2.0 * Math.asin(20.0 / (2.0 * radius));
        angleSpacing = 6.283185307179586 / Math.round(6.283185307179586 / angleSpacing);
        for (int i = 0; i < 100; ++i) {
            final double angle = angleSpacing * this.searchAngleIteration;
            if (angle > 6.283185307179586) {
                this.searchAngleIteration = 0;
                ++this.searchRadiusIteration;
                if (this.searchRadiusIteration > 500) {
                    this.searchAngleIteration = 0;
                    this.searchRadiusIteration = 0;
                    this.searchCenter = playerPos;
                }
                return null;
            }
            ++this.searchAngleIteration;
            final int xOffset = Math.round((float)(radius * Math.cos(angle)));
            final int zOffset = Math.round((float)(radius * Math.sin(angle)));
            final BlockPos pos = this.searchCenter.func_177982_a(xOffset, 0, zOffset);
            coordinates = getChunkCoordinates(pos, player.field_70170_p, biomesToSearch);
            if (coordinates != null) {
                this.searchAngleIteration = 0;
                this.searchRadiusIteration = 0;
                return coordinates;
            }
        }
        return null;
    }
    
    @Nullable
    private static BlockPos getChunkCoordinates(final BlockPos pos, final World world, final Collection<Biome> biomesToSearch) {
        Biome biome = world.func_180494_b(pos);
        if (!biomesToSearch.contains(biome)) {
            return null;
        }
        biome = world.func_180494_b(pos.func_177982_a(-8, 0, 0));
        if (!biomesToSearch.contains(biome)) {
            return null;
        }
        biome = world.func_180494_b(pos.func_177982_a(8, 0, 0));
        if (!biomesToSearch.contains(biome)) {
            return null;
        }
        biome = world.func_180494_b(pos.func_177982_a(0, 0, -8));
        if (!biomesToSearch.contains(biome)) {
            return null;
        }
        biome = world.func_180494_b(pos.func_177982_a(0, 0, 8));
        if (!biomesToSearch.contains(biome)) {
            return null;
        }
        return pos;
    }
    
    private static void removeInvalidBiomes(final Biome currentBiome, final Set<Biome> biomesToSearch) {
        biomesToSearch.removeAll(HabitatLocatorLogic.waterBiomes);
        if (BiomeDictionary.hasType(currentBiome, BiomeDictionary.Type.NETHER)) {
            biomesToSearch.retainAll(HabitatLocatorLogic.netherBiomes);
        }
        else {
            biomesToSearch.removeAll(HabitatLocatorLogic.netherBiomes);
        }
        if (BiomeDictionary.hasType(currentBiome, BiomeDictionary.Type.END)) {
            biomesToSearch.retainAll(HabitatLocatorLogic.endBiomes);
        }
        else {
            biomesToSearch.removeAll(HabitatLocatorLogic.endBiomes);
        }
    }
    
    static {
        waterBiomes = new HashSet<Biome>();
        netherBiomes = new HashSet<Biome>();
        endBiomes = new HashSet<Biome>();
        HabitatLocatorLogic.waterBiomes.addAll(BiomeDictionary.getBiomes(BiomeDictionary.Type.BEACH));
        HabitatLocatorLogic.waterBiomes.addAll(BiomeDictionary.getBiomes(BiomeDictionary.Type.OCEAN));
        HabitatLocatorLogic.waterBiomes.addAll(BiomeDictionary.getBiomes(BiomeDictionary.Type.RIVER));
        HabitatLocatorLogic.netherBiomes.addAll(BiomeDictionary.getBiomes(BiomeDictionary.Type.NETHER));
        HabitatLocatorLogic.endBiomes.addAll(BiomeDictionary.getBiomes(BiomeDictionary.Type.END));
    }
}
