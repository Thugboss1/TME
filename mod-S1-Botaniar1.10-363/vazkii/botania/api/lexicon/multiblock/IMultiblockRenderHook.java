// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon.multiblock;

import java.util.HashMap;
import vazkii.botania.api.lexicon.multiblock.component.MultiblockComponent;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import java.util.Map;

public interface IMultiblockRenderHook
{
    public static final Map<Block, IMultiblockRenderHook> renderHooks = new HashMap<Block, IMultiblockRenderHook>();
    
    void renderBlockForMultiblock(final IBlockAccess p0, final Multiblock p1, final IBlockState p2, final MultiblockComponent p3);
    
    boolean needsTranslate(final IBlockState p0);
}
