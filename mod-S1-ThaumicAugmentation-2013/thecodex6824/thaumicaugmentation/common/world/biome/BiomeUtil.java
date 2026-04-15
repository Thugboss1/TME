// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.biome;

import thecodex6824.thaumicaugmentation.common.integration.IntegrationJEID;
import thecodex6824.thaumicaugmentation.common.integration.IntegrationAuraControl;
import java.util.List;
import thaumcraft.api.aspects.Aspect;
import net.minecraftforge.common.BiomeDictionary;
import thaumcraft.common.world.aura.AuraHandler;
import net.minecraft.util.math.MathHelper;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.util.EnumFacing;
import thaumcraft.common.world.biomes.BiomeHandler;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.io.ObjectOutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.PacketBiomeUpdate;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.common.integration.IntegrationHandler;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.common.util.TriConsumer;

public final class BiomeUtil
{
    private static final TriConsumer<World, BlockPos, Biome> JEID_SET_BIOME;
    private static final TriConsumer<World, Integer, Integer> AURACONTROL_HANDLE_AURA;
    
    private BiomeUtil() {
    }
    
    private static <A, B, C> void invoke(final TriConsumer<A, B, C> consumer, final A a, final B b, final C c) {
        consumer.accept(a, b, c);
    }
    
    public static void setBiome(final World world, final BlockPos pos, final Biome newBiome) {
        if (IntegrationHandler.isIntegrationPresent("jeid")) {
            BiomeUtil.JEID_SET_BIOME.accept(world, pos, newBiome);
        }
        else {
            final Chunk chunk = world.func_175726_f(pos);
            final byte[] array = chunk.func_76605_m();
            array[(pos.func_177952_p() & 0xF) << 4 | (pos.func_177958_n() & 0xF)] = (byte)Biome.func_185362_a(newBiome);
            if (!world.field_72995_K) {
                world.func_175646_b(pos, (TileEntity)null);
                final NetworkRegistry.TargetPoint point = new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 64.0);
                TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketBiomeUpdate(pos.func_177958_n(), pos.func_177952_p(), Biome.func_185362_a(newBiome)), point);
            }
            else {
                world.func_72975_g(pos.func_177958_n(), pos.func_177952_p(), 0, 255);
            }
        }
    }
    
    public static void resetBiome(final World world, final BlockPos pos) {
        final Biome[] biomeArray = world.func_72959_q().func_76937_a((Biome[])null, (pos.func_177958_n() >> 2) - 2, (pos.func_177952_p() >> 2) - 2, 1, 1);
        if (biomeArray != null && biomeArray.length > 0) {
            final Biome biome = biomeArray[0];
            if (biome != null) {
                setBiome(world, pos, biome);
            }
        }
    }
    
    public static Biome getNaturalBiome(final World world, final BlockPos pos, @Nullable final Biome fallback) {
        final Biome[] biomeArray = world.func_72959_q().func_76937_a((Biome[])null, (pos.func_177958_n() >> 2) - 2, (pos.func_177952_p() >> 2) - 2, 1, 1);
        if (biomeArray != null && biomeArray.length > 0) {
            final Biome biome = biomeArray[0];
            if (biome != null) {
                return biome;
            }
        }
        return fallback;
    }
    
    public static boolean areBiomesSame(final World world, final BlockPos pos, final Biome first) {
        return world.func_180494_b(pos) == first;
    }
    
    public static boolean isNaturalBiomePresent(final World world, final BlockPos pos) {
        final Biome natural = getNaturalBiome(world, pos, null);
        return natural != null && natural == world.func_180494_b(pos);
    }
    
    private static Random copyRand(final Random rand) {
        try (final ByteArrayOutputStream out = new ByteArrayOutputStream();
             final ObjectOutputStream oos = new ObjectOutputStream(out)) {
            oos.writeObject(rand);
            oos.close();
            try (final ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(out.toByteArray()))) {
                return (Random)in.readObject();
            }
        }
        catch (final Exception ex) {
            ThaumicAugmentation.getLogger().error("Failed to copy random for generateNewAura");
            throw new RuntimeException(ex);
        }
    }
    
    public static boolean generateNewAura(final World world, final BlockPos pos, final boolean preserveFlux) {
        final Biome biome = world.func_180494_b(pos);
        if (BiomeHandler.getBiomeBlacklist(Biome.func_185362_a(biome)) != -1) {
            return false;
        }
        float life = BiomeHandler.getBiomeAuraModifier(biome);
        for (final EnumFacing face : EnumFacing.field_176754_o) {
            final Biome b = world.func_180494_b(pos.func_177967_a(face, 16));
            life += BiomeHandler.getBiomeAuraModifier(b);
        }
        life /= 5.0f;
        final int target = AuraHelper.getAuraBase(world, pos);
        final float flux = AuraHelper.getFlux(world, pos);
        final float vis = AuraHelper.getVis(world, pos);
        Random chunkRandom = new Random(world.func_72905_C());
        final long xSeed = chunkRandom.nextLong() >> 3;
        final long zSeed = chunkRandom.nextLong() >> 3;
        chunkRandom.setSeed(xSeed * (pos.func_177958_n() >> 16) + zSeed * (pos.func_177952_p() >> 16) ^ world.func_72905_C());
        for (int i = 0; i < 8; ++i) {
            chunkRandom.nextInt();
        }
        Random copy = copyRand(chunkRandom);
        boolean solutionFound = false;
        for (int j = 0; j < 32768; ++j) {
            final double g = chunkRandom.nextGaussian();
            if (MathHelper.func_76125_a((int)(short)((float)(1.0 + g * 0.10000000149011612) * life * 500.0f), 0, 500) == target) {
                solutionFound = true;
                break;
            }
            chunkRandom = copy;
            chunkRandom.nextBoolean();
            copy = copyRand(chunkRandom);
        }
        final Chunk chunk = world.func_175726_f(pos);
        AuraHandler.generateAura(chunk, copy);
        chunk.func_76630_e();
        if (IntegrationHandler.isIntegrationPresent("auracontrol")) {
            BiomeUtil.AURACONTROL_HANDLE_AURA.accept(world, pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
            solutionFound = true;
        }
        final float applyVis = Math.min(Math.min(vis, AuraHelper.getVis(world, pos)), (float)AuraHelper.getAuraBase(world, pos));
        AuraHelper.drainVis(world, pos, AuraHelper.getVis(world, pos) - applyVis, false);
        if (preserveFlux) {
            AuraHelper.polluteAura(world, pos, flux, false);
        }
        return solutionFound;
    }
    
    public static Aspect getAspectForType(final BiomeDictionary.Type type, final Aspect fallback) {
        final List stuff = BiomeHandler.biomeInfo.get(type);
        if (stuff != null && stuff.size() >= 2) {
            final Object thing = stuff.get(1);
            if (thing instanceof Aspect) {
                return (Aspect)thing;
            }
        }
        return fallback;
    }
    
    static {
        JEID_SET_BIOME = ((world, pos, biome) -> invoke((w, p, b) -> ((IntegrationJEID)IntegrationHandler.getIntegration("jeid")).setBiomeJEID(w, p, b), world, pos, biome));
        AURACONTROL_HANDLE_AURA = ((world, chunkX, chunkZ) -> invoke((w, x, z) -> ((IntegrationAuraControl)IntegrationHandler.getIntegration("auracontrol")).handleAura(w, x, z), world, chunkX, chunkZ));
    }
}
