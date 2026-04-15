// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.blocks;

import net.minecraft.item.ItemBlock;
import forestry.cultivation.items.ItemBlockPlanter;
import java.util.HashSet;
import java.util.Set;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistryCultivation extends BlockRegistry
{
    private Set<BlockPlanter> planters;
    public final BlockPlanter arboretum;
    public final BlockPlanter farmCrops;
    public final BlockPlanter farmMushroom;
    public final BlockPlanter farmGourd;
    public final BlockPlanter farmNether;
    public final BlockPlanter farmEnder;
    public final BlockPlanter peatBog;
    
    public BlockRegistryCultivation() {
        this.planters = new HashSet<BlockPlanter>();
        this.registerBlock(this.arboretum = new BlockPlanter(BlockTypePlanter.ARBORETUM), new ItemBlockPlanter(this.arboretum), "arboretum");
        this.planters.add(this.arboretum);
        this.registerBlock(this.farmCrops = new BlockPlanter(BlockTypePlanter.FARM_CROPS), new ItemBlockPlanter(this.farmCrops), "farm_crops");
        this.planters.add(this.farmCrops);
        this.registerBlock(this.farmMushroom = new BlockPlanter(BlockTypePlanter.FARM_MUSHROOM), new ItemBlockPlanter(this.farmMushroom), "farm_mushroom");
        this.planters.add(this.farmMushroom);
        this.registerBlock(this.farmGourd = new BlockPlanter(BlockTypePlanter.FARM_GOURD), new ItemBlockPlanter(this.farmGourd), "farm_gourd");
        this.planters.add(this.farmGourd);
        this.registerBlock(this.farmNether = new BlockPlanter(BlockTypePlanter.FARM_NETHER), new ItemBlockPlanter(this.farmNether), "farm_nether");
        this.planters.add(this.farmNether);
        this.registerBlock(this.farmEnder = new BlockPlanter(BlockTypePlanter.FARM_ENDER), new ItemBlockPlanter(this.farmEnder), "farm_ender");
        this.planters.add(this.farmEnder);
        this.registerBlock(this.peatBog = new BlockPlanter(BlockTypePlanter.PEAT_POG), new ItemBlockPlanter(this.peatBog), "peat_bog");
        this.planters.add(this.peatBog);
    }
    
    public Set<BlockPlanter> getPlanters() {
        return this.planters;
    }
}
