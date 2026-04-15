// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.lib;

import com.google.common.collect.Lists;
import java.util.Iterator;
import cpw.mods.ironchest.common.util.BehaviorDispenseIronShulkerBox;
import net.minecraft.block.BlockDispenser;
import cpw.mods.ironchest.common.core.IronChestBlocks;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import java.util.List;

public class BlockLists
{
    public static final List<Block> SHULKER_BLOCKS;
    public static final List<ItemBlock> SHULKER_ITEM_BLOCKS;
    public static final List<Block> VANILLA_SHULKER_BLOCKS;
    public static final List<EnumDyeColor> VANILLA_SHULKER_COLORS;
    
    public static void createVanillaShulkerBlockList() {
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190977_dl);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190978_dm);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190979_dn);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190980_do);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190981_dp);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190982_dq);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190983_dr);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190984_ds);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190985_dt);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190986_du);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190987_dv);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190988_dw);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190989_dx);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190990_dy);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190991_dz);
        BlockLists.VANILLA_SHULKER_BLOCKS.add(Blocks.field_190975_dA);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.WHITE);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.ORANGE);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.MAGENTA);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.LIGHT_BLUE);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.YELLOW);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.LIME);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.PINK);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.GRAY);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.SILVER);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.CYAN);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.PURPLE);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.BLUE);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.BROWN);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.GREEN);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.RED);
        BlockLists.VANILLA_SHULKER_COLORS.add(EnumDyeColor.BLACK);
    }
    
    public static void createIronShulkerBlockList() {
        createVanillaShulkerBlockList();
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxWhiteBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxOrangeBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxMagentaBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxLightBlueBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxYellowBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxLimeBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxPinkBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxGrayBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxSilverBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxCyanBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxPurpleBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxBlueBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxBrownBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxGreenBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxRedBlock);
        BlockLists.SHULKER_BLOCKS.add(IronChestBlocks.ironShulkerBoxBlackBlock);
    }
    
    public static void createShulkerItemList() {
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxWhiteItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxOrangeItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxMagentaItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxLightBlueItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxYellowItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxLimeItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxPinkItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxGrayItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxSilverItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxCyanItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxPurpleItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxBlueItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxBrownItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxGreenItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxRedItemBlock);
        BlockLists.SHULKER_ITEM_BLOCKS.add(IronChestBlocks.ironShulkerBoxBlackItemBlock);
        registerBlockBehavior();
    }
    
    public static void registerBlockBehavior() {
        for (final ItemBlock block : BlockLists.SHULKER_ITEM_BLOCKS) {
            BlockDispenser.field_149943_a.func_82595_a((Object)block, (Object)new BehaviorDispenseIronShulkerBox());
        }
    }
    
    static {
        SHULKER_BLOCKS = Lists.newArrayList();
        SHULKER_ITEM_BLOCKS = Lists.newArrayList();
        VANILLA_SHULKER_BLOCKS = Lists.newArrayList();
        VANILLA_SHULKER_COLORS = Lists.newArrayList();
    }
}
