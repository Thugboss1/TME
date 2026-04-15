// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.structure;

import net.ilexiconn.llibrary.server.structure.rule.PlaceRule;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import net.ilexiconn.llibrary.server.structure.rule.RepeatRule;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import java.util.HashMap;

public class ComponentInfo
{
    public HashMap<BlockPos, BlockList> blocks;
    public List<RepeatRule> repeats;
    public EnumFacing front;
    public EnumFacing top;
    
    public ComponentInfo() {
        this.front = EnumFacing.EAST;
        this.top = EnumFacing.UP;
        this.blocks = new HashMap<BlockPos, BlockList>();
        (this.repeats = new ArrayList<RepeatRule>()).add(new PlaceRule());
    }
}
