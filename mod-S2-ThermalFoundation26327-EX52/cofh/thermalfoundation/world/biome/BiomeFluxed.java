// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.world.biome;

import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockFlower;
import net.minecraft.entity.passive.EntityDonkey;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.world.biome.Biome;

public class BiomeFluxed extends Biome
{
    public BiomeFluxed(final Biome.BiomeProperties properties) {
        super(properties);
        this.field_76760_I.field_76832_z = 0;
        this.field_76760_I.field_189870_A = 0.2f;
        this.field_76760_I.field_76802_A = 15;
        this.field_76760_I.field_76803_B = 15;
        this.field_76760_I.field_76799_E = 2;
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityHorse.class, 5, 2, 4));
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityDonkey.class, 1, 1, 2));
        this.flowers.clear();
        for (BlockFlower.EnumFlowerType type : BlockFlower.EnumFlowerType.values()) {
            if (type.func_176964_a() != BlockFlower.EnumFlowerColor.YELLOW) {
                if (type == BlockFlower.EnumFlowerType.BLUE_ORCHID) {
                    type = BlockFlower.EnumFlowerType.POPPY;
                }
                this.addFlower(Blocks.field_150328_O.func_176223_P().func_177226_a(Blocks.field_150328_O.func_176494_l(), (Comparable)type), 10);
            }
        }
    }
    
    public BlockFlower.EnumFlowerType func_180623_a(final Random rand, final BlockPos pos) {
        final double d0 = BiomeFluxed.field_180281_af.func_151601_a(pos.func_177958_n() / 200.0, pos.func_177952_p() / 200.0);
        if (d0 < -0.8) {
            final int j = rand.nextInt(5);
            switch (j) {
                case 0: {
                    return BlockFlower.EnumFlowerType.ORANGE_TULIP;
                }
                case 1: {
                    return BlockFlower.EnumFlowerType.RED_TULIP;
                }
                case 2: {
                    return BlockFlower.EnumFlowerType.PINK_TULIP;
                }
                default: {
                    return BlockFlower.EnumFlowerType.WHITE_TULIP;
                }
            }
        }
        else {
            if (rand.nextInt(3) > 0) {
                final int i = rand.nextInt(3);
                return (i == 0) ? BlockFlower.EnumFlowerType.POPPY : ((i == 1) ? BlockFlower.EnumFlowerType.HOUSTONIA : BlockFlower.EnumFlowerType.OXEYE_DAISY);
            }
            return BlockFlower.EnumFlowerType.DANDELION;
        }
    }
    
    public int getModdedBiomeGrassColor(final int original) {
        return -3141616;
    }
    
    public int getModdedBiomeFoliageColor(final int original) {
        return -3141616;
    }
}
