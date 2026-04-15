// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders;

import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;
import net.optifine.config.MatchBlock;

public class BlockAlias
{
    private int blockAliasId;
    private MatchBlock[] matchBlocks;
    
    public BlockAlias(final int blockAliasId, final MatchBlock[] matchBlocks) {
        this.blockAliasId = blockAliasId;
        this.matchBlocks = matchBlocks;
    }
    
    public int getBlockAliasId() {
        return this.blockAliasId;
    }
    
    public boolean matches(final int id, final int metadata) {
        for (int i = 0; i < this.matchBlocks.length; ++i) {
            final MatchBlock matchBlock = this.matchBlocks[i];
            if (matchBlock.matches(id, metadata)) {
                return true;
            }
        }
        return false;
    }
    
    public int[] getMatchBlockIds() {
        final Set<Integer> blockIdSet = new HashSet<Integer>();
        for (int i = 0; i < this.matchBlocks.length; ++i) {
            final MatchBlock matchBlock = this.matchBlocks[i];
            final int blockId = matchBlock.getBlockId();
            blockIdSet.add(blockId);
        }
        final Integer[] blockIdsArr = blockIdSet.toArray(new Integer[blockIdSet.size()]);
        final int[] blockIds = Config.toPrimitive(blockIdsArr);
        return blockIds;
    }
    
    public MatchBlock[] getMatchBlocks(final int matchBlockId) {
        final List<MatchBlock> listMatchBlock = new ArrayList<MatchBlock>();
        for (int i = 0; i < this.matchBlocks.length; ++i) {
            final MatchBlock mb = this.matchBlocks[i];
            if (mb.getBlockId() == matchBlockId) {
                listMatchBlock.add(mb);
            }
        }
        final MatchBlock[] mbs = listMatchBlock.toArray(new MatchBlock[listMatchBlock.size()]);
        return mbs;
    }
    
    @Override
    public String toString() {
        return "block." + this.blockAliasId + "=" + Config.arrayToString(this.matchBlocks);
    }
}
