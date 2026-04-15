// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data.structure;

import java.util.Map;
import com.google.gson.JsonObject;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class BlockData
{
    public int[] pos;
    public int[] endPos;
    public String block;
    public byte meta;
    public JsonObject nbt;
    public Map<String, String> state;
}
