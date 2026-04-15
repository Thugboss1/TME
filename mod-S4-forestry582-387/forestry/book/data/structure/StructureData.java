// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data.structure;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class StructureData
{
    public int[] size;
    public BlockData[] structure;
    
    public StructureData() {
        this.size = new int[0];
        this.structure = new BlockData[0];
    }
}
