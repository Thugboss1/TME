// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items.tools;

import com.google.common.collect.Sets;
import net.minecraft.init.Blocks;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import com.google.common.collect.ImmutableSet;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.Set;
import net.minecraft.item.ItemTool;

public class ItemToolBase extends ItemTool
{
    protected static final Set<Block> PICKAXE_EFFECTIVE;
    protected static final Set<Block> AXE_EFFECTIVE;
    protected static final Set<Block> SHOVEL_EFFECTIVE;
    private final Set<String> toolClasses;
    private final String oreDict;
    
    protected ItemToolBase(final Item.ToolMaterial materialIn, final String name, final String toolclass, final String oreDict, final Set<Block> effectiveBlocksIn, final float attackDamageIn, final float attackSpeedIn) {
        super(attackDamageIn, attackSpeedIn, materialIn, (Set)effectiveBlocksIn);
        this.toolClasses = (Set<String>)ImmutableSet.of((Object)toolclass);
        this.oreDict = oreDict;
        this.func_77655_b("immersiveengineering." + name);
        this.func_77637_a(ImmersiveEngineering.creativeTab);
        IEContent.registeredIEItems.add((Item)this);
    }
    
    public int getHarvestLevel(final ItemStack stack, final String toolClass, @Nullable final EntityPlayer player, @Nullable final IBlockState blockState) {
        final int level = super.getHarvestLevel(stack, toolClass, player, blockState);
        if (level == -1 && this.toolClasses.contains(toolClass)) {
            return this.field_77862_b.func_77996_d();
        }
        return level;
    }
    
    public Set<String> getToolClasses(final ItemStack stack) {
        return this.toolClasses;
    }
    
    public boolean func_82789_a(final ItemStack itemToRepair, final ItemStack stack) {
        return this.oreDict != null && Utils.compareToOreName(stack, this.oreDict);
    }
    
    static {
        PICKAXE_EFFECTIVE = Sets.newHashSet((Object[])new Block[] { Blocks.field_150408_cc, Blocks.field_150365_q, Blocks.field_150347_e, Blocks.field_150319_E, Blocks.field_150484_ah, Blocks.field_150482_ag, (Block)Blocks.field_150334_T, Blocks.field_150318_D, Blocks.field_150340_R, Blocks.field_150352_o, Blocks.field_150432_aD, Blocks.field_150339_S, Blocks.field_150366_p, Blocks.field_150368_y, Blocks.field_150369_x, Blocks.field_150439_ay, Blocks.field_150341_Y, Blocks.field_150424_aL, Blocks.field_150403_cj, Blocks.field_150448_aq, Blocks.field_150450_ax, Blocks.field_150322_A, Blocks.field_180395_cM, Blocks.field_150348_b, (Block)Blocks.field_150333_U, Blocks.field_150430_aB, Blocks.field_150456_au });
        AXE_EFFECTIVE = Sets.newHashSet((Object[])new Block[] { Blocks.field_150344_f, Blocks.field_150342_X, Blocks.field_150364_r, Blocks.field_150363_s, (Block)Blocks.field_150486_ae, Blocks.field_150423_aK, Blocks.field_150428_aP, Blocks.field_150440_ba, Blocks.field_150468_ap, Blocks.field_150471_bO, Blocks.field_150452_aw });
        SHOVEL_EFFECTIVE = Sets.newHashSet((Object[])new Block[] { Blocks.field_150435_aG, Blocks.field_150346_d, Blocks.field_150458_ak, (Block)Blocks.field_150349_c, Blocks.field_150351_n, (Block)Blocks.field_150391_bh, (Block)Blocks.field_150354_m, Blocks.field_150433_aE, Blocks.field_150431_aC, Blocks.field_150425_aM, Blocks.field_185774_da, Blocks.field_192444_dS });
    }
}
