// 
// Decompiled by Procyon v0.6.0
// 

package forestry.greenhouse.blocks;

import net.minecraft.item.ItemBlock;
import forestry.core.items.ItemBlockForestry;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistryGreenhouse extends BlockRegistry
{
    public final BlockGreenhouse greenhouseBlock;
    public final BlockClimatiser climatiserBlock;
    public final BlockGreenhouseWindow window;
    public final BlockGreenhouseWindow roofWindow;
    
    public BlockRegistryGreenhouse() {
        this.registerBlock(this.greenhouseBlock = new BlockGreenhouse(), new ItemBlockForestry<Object>(this.greenhouseBlock), "greenhouse");
        this.registerBlock(this.climatiserBlock = new BlockClimatiser(), new ItemBlockForestry<Object>(this.climatiserBlock), "climatiser");
        this.registerBlock(this.window = new BlockGreenhouseWindow(), new ItemBlockForestry<Object>(this.window), "greenhouse.window");
        this.registerBlock(this.roofWindow = new BlockGreenhouseWindow(), new ItemBlockForestry<Object>(this.roofWindow), "greenhouse.window_up");
    }
}
