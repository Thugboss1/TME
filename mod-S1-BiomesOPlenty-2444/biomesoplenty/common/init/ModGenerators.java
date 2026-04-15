// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.init;

import biomesoplenty.common.world.generator.tree.GeneratorPalmTree;
import biomesoplenty.common.world.generator.tree.GeneratorMahoganyTree;
import biomesoplenty.common.world.generator.tree.GeneratorRedwoodTreeThin;
import biomesoplenty.common.world.generator.tree.GeneratorRedwoodTree;
import biomesoplenty.common.world.generator.GeneratorHive;
import biomesoplenty.common.world.generator.GeneratorSpike;
import biomesoplenty.common.world.generator.GeneratorCrystals;
import biomesoplenty.common.world.generator.GeneratorMixedLily;
import biomesoplenty.common.world.generator.GeneratorVines;
import biomesoplenty.common.world.generator.GeneratorBramble;
import biomesoplenty.common.world.generator.GeneratorColumns;
import biomesoplenty.common.world.generator.GeneratorLakes;
import biomesoplenty.common.world.generator.GeneratorBlobs;
import biomesoplenty.common.world.generator.GeneratorSplotches;
import biomesoplenty.common.world.generator.GeneratorSplatter;
import biomesoplenty.common.world.generator.GeneratorWaterside;
import biomesoplenty.common.world.generator.GeneratorBigFlower;
import biomesoplenty.common.world.generator.GeneratorBigMushroom;
import biomesoplenty.common.world.generator.GeneratorLogs;
import biomesoplenty.common.world.generator.GeneratorGrass;
import biomesoplenty.common.world.generator.GeneratorDoubleFlora;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.common.world.generator.tree.GeneratorProfileTree;
import biomesoplenty.common.world.generator.tree.GeneratorTaigaTree;
import biomesoplenty.common.world.generator.tree.GeneratorMangroveTree;
import biomesoplenty.common.world.generator.tree.GeneratorBayouTree;
import biomesoplenty.common.world.generator.tree.GeneratorMegaJungleTree;
import biomesoplenty.common.world.generator.tree.GeneratorBulbTree;
import biomesoplenty.common.world.generator.tree.GeneratorPineTree;
import biomesoplenty.common.world.generator.tree.GeneratorTwigletTree;
import biomesoplenty.common.world.generator.tree.GeneratorBush;
import biomesoplenty.common.world.generator.tree.GeneratorBigTree;
import biomesoplenty.common.world.generator.tree.GeneratorBasicTree;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import biomesoplenty.common.world.generator.GeneratorOreCluster;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.world.GeneratorRegistry;
import biomesoplenty.common.world.generator.GeneratorOreSingle;

public class ModGenerators
{
    public static void init() {
        GeneratorRegistry.registerGenerator("ore_single", GeneratorOreSingle.class, new GeneratorOreSingle.Builder());
        GeneratorRegistry.registerGenerator("ore_cluster", GeneratorOreCluster.class, new GeneratorOreCluster.Builder());
        GeneratorRegistry.registerGenerator("weighted", GeneratorWeighted.class, new GeneratorWeighted.Builder());
        GeneratorRegistry.registerGenerator("basic_tree", GeneratorBasicTree.class, new GeneratorBasicTree.Builder());
        GeneratorRegistry.registerGenerator("big_tree", GeneratorBigTree.class, new GeneratorBigTree.Builder());
        GeneratorRegistry.registerGenerator("bush", GeneratorBush.class, new GeneratorBush.Builder());
        GeneratorRegistry.registerGenerator("twiglet_tree", GeneratorTwigletTree.class, new GeneratorTwigletTree.Builder());
        GeneratorRegistry.registerGenerator("pine_tree", GeneratorPineTree.class, new GeneratorPineTree.Builder());
        GeneratorRegistry.registerGenerator("bulb_tree", GeneratorBulbTree.class, new GeneratorBulbTree.Builder());
        GeneratorRegistry.registerGenerator("mega_jungle_tree", GeneratorMegaJungleTree.class, new GeneratorMegaJungleTree.Builder());
        GeneratorRegistry.registerGenerator("bayou_tree", GeneratorBayouTree.class, new GeneratorBayouTree.Builder());
        GeneratorRegistry.registerGenerator("mangrove_tree", GeneratorMangroveTree.class, new GeneratorMangroveTree.Builder());
        GeneratorRegistry.registerGenerator("taiga_tree", GeneratorTaigaTree.class, new GeneratorTaigaTree.Builder());
        GeneratorRegistry.registerGenerator("profile_tree", GeneratorProfileTree.class, new GeneratorProfileTree.Builder());
        GeneratorRegistry.registerGenerator("flora", GeneratorFlora.class, new GeneratorFlora.Builder());
        GeneratorRegistry.registerGenerator("double_flora", GeneratorDoubleFlora.class, new GeneratorDoubleFlora.Builder());
        GeneratorRegistry.registerGenerator("grass", GeneratorGrass.class, new GeneratorGrass.Builder());
        GeneratorRegistry.registerGenerator("logs", GeneratorLogs.class, new GeneratorLogs.Builder());
        GeneratorRegistry.registerGenerator("big_mushrooms", GeneratorBigMushroom.class, new GeneratorBigMushroom.Builder());
        GeneratorRegistry.registerGenerator("big_flowers", GeneratorBigFlower.class, new GeneratorBigFlower.Builder());
        GeneratorRegistry.registerGenerator("waterside", GeneratorWaterside.class, new GeneratorWaterside.Builder());
        GeneratorRegistry.registerGenerator("splatter", GeneratorSplatter.class, new GeneratorSplatter.Builder());
        GeneratorRegistry.registerGenerator("splotches", GeneratorSplotches.class, new GeneratorSplotches.Builder());
        GeneratorRegistry.registerGenerator("blobs", GeneratorBlobs.class, new GeneratorBlobs.Builder());
        GeneratorRegistry.registerGenerator("lakes", GeneratorLakes.class, new GeneratorLakes.Builder());
        GeneratorRegistry.registerGenerator("columns", GeneratorColumns.class, new GeneratorColumns.Builder());
        GeneratorRegistry.registerGenerator("bramble", GeneratorBramble.class, new GeneratorBramble.Builder());
        GeneratorRegistry.registerGenerator("vines", GeneratorVines.class, new GeneratorVines.Builder());
        GeneratorRegistry.registerGenerator("mixed_lily", GeneratorMixedLily.class, new GeneratorMixedLily.Builder());
        GeneratorRegistry.registerGenerator("crystals", GeneratorCrystals.class, new GeneratorCrystals.Builder());
        GeneratorRegistry.registerGenerator("spike", GeneratorSpike.class, new GeneratorSpike.Builder());
        GeneratorRegistry.registerGenerator("hive", GeneratorHive.class, new GeneratorHive.Builder());
        GeneratorRegistry.registerGenerator("redwood_tree", GeneratorRedwoodTree.class, new GeneratorRedwoodTree.Builder());
        GeneratorRegistry.registerGenerator("redwood_tree_thin", GeneratorRedwoodTreeThin.class, new GeneratorRedwoodTreeThin.Builder());
        GeneratorRegistry.registerGenerator("mahogany_tree", GeneratorMahoganyTree.class, new GeneratorMahoganyTree.Builder());
        GeneratorRegistry.registerGenerator("palm_tree", GeneratorPalmTree.class, new GeneratorPalmTree.Builder());
    }
}
