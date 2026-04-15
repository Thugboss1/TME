// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.biome;

import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.world.gen.VampirismWorldGen;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.world.gen.feature.WorldGenFlowers;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import de.teamlapen.vampirism.blocks.VampirismFlower;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockOldLog;
import net.minecraft.init.Blocks;
import de.teamlapen.vampirism.core.ModBlocks;
import de.teamlapen.vampirism.entity.vampire.EntityDummyBittenAnimal;
import de.teamlapen.vampirism.entity.EntityBlindingBat;
import de.teamlapen.vampirism.entity.vampire.EntityVampireBaron;
import de.teamlapen.vampirism.entity.vampire.EntityBasicVampire;
import de.teamlapen.vampirism.entity.EntityGhost;
import net.minecraft.world.gen.feature.WorldGenTrees;
import net.minecraft.world.biome.Biome;

public class BiomeGenVampireForest extends Biome
{
    public static final String name = "vampireForest";
    private WorldGenTrees worldGenTrees;
    private WorldGenVampireOrchid orchidGen;
    
    public BiomeGenVampireForest() {
        super(new Biome.BiomeProperties("vampireForest").func_185402_a(15607045).func_185398_c(0.1f).func_185400_d(0.025f));
        this.orchidGen = new WorldGenVampireOrchid();
        this.field_76762_K.clear();
        this.field_76761_J.clear();
        this.field_76755_L.clear();
        this.field_82914_M.clear();
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntityGhost.class, 3, 1, 1));
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntityBasicVampire.class, 7, 1, 3));
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntityVampireBaron.class, 2, 1, 1));
        this.field_82914_M.add(new Biome.SpawnListEntry((Class)EntityBlindingBat.class, 8, 2, 4));
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityDummyBittenAnimal.class, 15, 3, 6));
        this.field_76752_A = ModBlocks.cursed_earth.func_176223_P();
        this.field_76753_B = ModBlocks.cursed_earth.func_176223_P();
        this.field_76760_I.field_76832_z = 5;
        this.field_76760_I.field_76803_B = 4;
        this.field_76760_I.field_76804_C = 3;
        this.worldGenTrees = new WorldGenTrees(false, 4, Blocks.field_150364_r.func_176223_P().func_177226_a((IProperty)BlockOldLog.field_176301_b, (Comparable)BlockPlanks.EnumType.SPRUCE), Blocks.field_150362_t.func_176223_P().func_177226_a((IProperty)BlockOldLeaf.field_176239_P, (Comparable)BlockPlanks.EnumType.OAK), false);
    }
    
    public void addDefaultFlowers() {
        this.addFlower(ModBlocks.vampirism_flower.func_176223_P().func_177226_a((IProperty)VampirismFlower.TYPE, (Comparable)VampirismFlower.EnumFlowerType.ORCHID), 10);
    }
    
    public void func_180624_a(final World worldIn, final Random rand, final BlockPos pos) {
        this.field_76760_I.field_150514_p = this.orchidGen;
        super.func_180624_a(worldIn, rand, pos);
    }
    
    public int func_180625_c(final BlockPos pos) {
        return 1974047;
    }
    
    public int func_180627_b(final BlockPos pos) {
        return 1974047;
    }
    
    public WorldGenAbstractTree func_150567_a(final Random rand) {
        return (WorldGenAbstractTree)this.worldGenTrees;
    }
    
    public int func_76731_a(final float p_76731_1_) {
        return 10696257;
    }
    
    public int getWaterColorMultiplier() {
        return super.getWaterColorMultiplier();
    }
    
    private static class WorldGenVampireOrchid extends WorldGenFlowers
    {
        @GameRegistry.ObjectHolder("vampirism:vampirism_flower")
        private static VampirismFlower flower;
        private IBlockState state;
        
        private WorldGenVampireOrchid() {
            super(Blocks.field_150327_N, BlockFlower.EnumFlowerType.DANDELION);
            this.state = ModBlocks.vampirism_flower.func_176223_P().func_177226_a((IProperty)VampirismFlower.TYPE, (Comparable)VampirismFlower.EnumFlowerType.ORCHID);
        }
        
        public boolean func_180709_b(final World worldIn, final Random rand, final BlockPos position) {
            for (int i = 0; i < 64; ++i) {
                final BlockPos blockpos = position.func_177982_a(rand.nextInt(8) - rand.nextInt(8), rand.nextInt(4) - rand.nextInt(4), rand.nextInt(8) - rand.nextInt(8));
                if (worldIn.func_175623_d(blockpos) && (worldIn.field_73011_w.func_191066_m() || blockpos.func_177956_o() < 255) && WorldGenVampireOrchid.flower.func_180671_f(worldIn, blockpos, this.state)) {
                    if (VampirismWorldGen.debug) {
                        VampirismMod.log.i("vampireForest", "Placed vampire orchid in vampire forest at %s", blockpos);
                    }
                    worldIn.func_180501_a(blockpos, this.state, 2);
                }
            }
            return true;
        }
        
        static {
            WorldGenVampireOrchid.flower = null;
        }
    }
}
