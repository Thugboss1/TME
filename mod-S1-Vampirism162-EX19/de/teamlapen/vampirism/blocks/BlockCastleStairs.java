// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.SoundType;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockStairs;

public class BlockCastleStairs extends BlockStairs
{
    private static final String REGNAME_BASE = "castle_stairs_";
    
    public BlockCastleStairs(final BlockCastleBlock block, final BlockCastleBlock.EnumType type, final String name) {
        super(block.func_176223_P().func_177226_a((IProperty)BlockCastleBlock.VARIANT, (Comparable)type));
        this.func_149647_a(VampirismMod.creativeTab);
        this.setRegistryName("vampirism", "castle_stairs_" + name);
        this.func_149663_c("vampirism.castle_stairs_" + name);
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World player, final List<String> tooltip, final ITooltipFlag advanced) {
        super.func_190948_a(stack, player, (List)tooltip, advanced);
        tooltip.add("§o" + UtilLib.translate(ModBlocks.castle_block.func_149739_a() + (this.equals(ModBlocks.castle_stairs_dark_stone) ? ".no_spawn" : ".vampire_spawn")) + "§r");
    }
}
