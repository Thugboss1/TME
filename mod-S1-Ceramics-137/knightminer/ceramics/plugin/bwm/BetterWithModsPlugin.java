// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.plugin.bwm;

import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import knightminer.ceramics.Ceramics;
import knightminer.ceramics.blocks.BlockClayHard;

public class BetterWithModsPlugin
{
    public static void init() {
        for (final BlockClayHard.ClayTypeHard clay : BlockClayHard.ClayTypeHard.values()) {
            addKilnBlock(Ceramics.clayHard, clay.getMeta());
        }
    }
    
    private static void addKilnBlock(final Block block, final int meta) {
        if (block != null) {
            FMLInterModComms.sendMessage("betterwithmods", "registerKilnBlock", new ItemStack(block, 1, meta));
        }
    }
}
