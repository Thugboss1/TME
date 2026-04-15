// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.blocks;

import net.minecraft.block.Block;
import forestry.core.items.ItemBlockNBT;
import net.minecraft.item.ItemBlock;
import forestry.core.items.ItemBlockForestry;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistryFactory extends BlockRegistry
{
    public final BlockFactoryTESR bottler;
    public final BlockFactoryTESR carpenter;
    public final BlockFactoryTESR centrifuge;
    public final BlockFactoryTESR fermenter;
    public final BlockFactoryTESR moistener;
    public final BlockFactoryTESR squeezer;
    public final BlockFactoryTESR still;
    public final BlockFactoryTESR rainmaker;
    public final BlockFactoryPlain fabricator;
    public final BlockFactoryPlain raintank;
    
    public BlockRegistryFactory() {
        this.registerBlock(this.bottler = new BlockFactoryTESR(BlockTypeFactoryTesr.BOTTLER), new ItemBlockForestry<Object>(this.bottler), "bottler");
        this.registerBlock(this.carpenter = new BlockFactoryTESR(BlockTypeFactoryTesr.CARPENTER), new ItemBlockForestry<Object>(this.carpenter), "carpenter");
        this.registerBlock(this.centrifuge = new BlockFactoryTESR(BlockTypeFactoryTesr.CENTRIFUGE), new ItemBlockForestry<Object>(this.centrifuge), "centrifuge");
        this.registerBlock(this.fermenter = new BlockFactoryTESR(BlockTypeFactoryTesr.FERMENTER), new ItemBlockForestry<Object>(this.fermenter), "fermenter");
        this.registerBlock(this.moistener = new BlockFactoryTESR(BlockTypeFactoryTesr.MOISTENER), new ItemBlockForestry<Object>(this.moistener), "moistener");
        this.registerBlock(this.squeezer = new BlockFactoryTESR(BlockTypeFactoryTesr.SQUEEZER), new ItemBlockForestry<Object>(this.squeezer), "squeezer");
        this.registerBlock(this.still = new BlockFactoryTESR(BlockTypeFactoryTesr.STILL), new ItemBlockForestry<Object>(this.still), "still");
        this.registerBlock(this.rainmaker = new BlockFactoryTESR(BlockTypeFactoryTesr.RAINMAKER), new ItemBlockForestry<Object>(this.rainmaker), "rainmaker");
        this.registerBlock(this.fabricator = new BlockFactoryPlain(BlockTypeFactoryPlain.FABRICATOR), new ItemBlockNBT(this.fabricator), "fabricator");
        this.registerBlock(this.raintank = new BlockFactoryPlain(BlockTypeFactoryPlain.RAINTANK), new ItemBlockNBT(this.raintank), "raintank");
    }
}
