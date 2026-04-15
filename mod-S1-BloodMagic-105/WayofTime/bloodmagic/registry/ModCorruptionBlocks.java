// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.registry;

import net.minecraft.block.Block;
import WayofTime.bloodmagic.inversion.CorruptionHandler;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.soul.EnumDemonWillType;

public class ModCorruptionBlocks
{
    public static void init() {
        for (final EnumDemonWillType type : EnumDemonWillType.values()) {
            CorruptionHandler.registerBlockCorruption(type, Blocks.field_150348_b, 0, RegistrarBloodMagicBlocks.DEMON_EXTRAS.func_176203_a(type.ordinal()));
            CorruptionHandler.registerBlockCorruption(type, (Block)Blocks.field_150349_c, 0, RegistrarBloodMagicBlocks.DEMON_EXTRAS.func_176203_a(type.ordinal()));
            CorruptionHandler.registerBlockCorruption(type, Blocks.field_150346_d, 0, RegistrarBloodMagicBlocks.DEMON_EXTRAS.func_176203_a(type.ordinal()));
        }
    }
}
