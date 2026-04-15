// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class IndexData
{
    public IndexEntry[] entries;
    
    public IndexData() {
        this.entries = new IndexEntry[0];
    }
}
