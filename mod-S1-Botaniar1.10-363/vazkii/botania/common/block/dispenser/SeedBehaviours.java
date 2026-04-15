// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.dispenser;

import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.block.BlockDispenser;

public class SeedBehaviours
{
    public static void init() {
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151014_N, (Object)new BehaviourSeeds(Blocks.field_150464_aj));
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151174_bG, (Object)new BehaviourSeeds(Blocks.field_150469_bN));
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151172_bF, (Object)new BehaviourSeeds(Blocks.field_150459_bM));
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151075_bm, (Object)new BehaviourSeeds(Blocks.field_150388_bm));
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151080_bb, (Object)new BehaviourSeeds(Blocks.field_150393_bb));
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151081_bc, (Object)new BehaviourSeeds(Blocks.field_150394_bc));
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_185163_cU, (Object)new BehaviourSeeds(Blocks.field_185773_cZ));
        BlockDispenser.field_149943_a.func_82595_a((Object)Item.func_150898_a(Blocks.field_185766_cS), (Object)new BehaviourSeeds(Blocks.field_185766_cS));
        BlockDispenser.field_149943_a.func_82595_a((Object)Items.field_151100_aR, (Object)new BehaviourCocoaBeans((IBehaviorDispenseItem)BlockDispenser.field_149943_a.func_82594_a((Object)Items.field_151100_aR)));
    }
}
