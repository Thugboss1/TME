// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import net.minecraft.init.Blocks;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemBlock;
import forestry.core.items.ItemBlockForestry;
import net.minecraft.item.ItemStack;
import net.minecraft.block.BlockStairs;

public class BlockRegistryCore extends BlockRegistry
{
    public final BlockCore analyzer;
    public final BlockCore escritoire;
    public final BlockBogEarth bogEarth;
    public final BlockHumus humus;
    public final BlockResourceOre resources;
    public final BlockAshBrick ashBrick;
    public final BlockStairs ashStairs;
    public final ItemStack resourceStorageApatite;
    public final ItemStack resourceStorageTin;
    public final ItemStack resourceStorageCopper;
    public final ItemStack resourceStorageBronze;
    
    public BlockRegistryCore() {
        this.registerBlock(this.analyzer = new BlockCore(BlockTypeCoreTesr.ANALYZER), new ItemBlockForestry<Object>(this.analyzer), "analyzer");
        this.registerBlock(this.escritoire = new BlockCore(BlockTypeCoreTesr.ESCRITOIRE), new ItemBlockForestry<Object>(this.escritoire), "escritoire");
        this.registerBlock(this.bogEarth = new BlockBogEarth(), new ItemBlockForestry<Object>(this.bogEarth), "bog_earth");
        this.bogEarth.setHarvestLevel("shovel", 0);
        this.registerBlock(this.humus = new BlockHumus(), new ItemBlockForestry<Object>(this.humus), "humus");
        this.humus.setHarvestLevel("shovel", 0);
        this.registerBlock(this.resources = new BlockResourceOre(), new ItemBlockForestry<Object>(this.resources), "resources");
        this.resources.setHarvestLevel("pickaxe", 1);
        OreDictionary.registerOre("oreApatite", this.resources.get(EnumResourceType.APATITE, 1));
        OreDictionary.registerOre("oreCopper", this.resources.get(EnumResourceType.COPPER, 1));
        OreDictionary.registerOre("oreTin", this.resources.get(EnumResourceType.TIN, 1));
        final BlockResourceStorage resourceStorage = new BlockResourceStorage();
        this.registerBlock(resourceStorage, new ItemBlockForestry<Object>(resourceStorage), "resource_storage");
        resourceStorage.setHarvestLevel("pickaxe", 0);
        OreDictionary.registerOre("blockApatite", this.resourceStorageApatite = resourceStorage.get(EnumResourceType.APATITE));
        OreDictionary.registerOre("blockCopper", this.resourceStorageCopper = resourceStorage.get(EnumResourceType.COPPER));
        OreDictionary.registerOre("blockTin", this.resourceStorageTin = resourceStorage.get(EnumResourceType.TIN));
        OreDictionary.registerOre("blockBronze", this.resourceStorageBronze = resourceStorage.get(EnumResourceType.BRONZE));
        this.registerBlock(this.ashBrick = new BlockAshBrick(), new ItemBlockForestry<Object>(this.ashBrick), "ash_brick");
        this.registerBlock(this.ashStairs = new BlockAshStairs(this.ashBrick.func_176223_P()), new ItemBlockForestry<Object>(this.ashStairs), "ash_stairs");
        OreDictionary.registerOre("craftingTableWood", Blocks.field_150462_ai);
        OreDictionary.registerOre("trapdoorWood", Blocks.field_150415_aT);
    }
}
