// 
// Decompiled by Procyon v0.6.0
// 

package appeng.debug;

import net.minecraft.world.World;
import java.util.List;
import appeng.core.AppEng;
import net.minecraft.block.material.Material;
import net.minecraftforge.common.ForgeChunkManager;
import appeng.block.AEBaseTileBlock;

public class BlockChunkloader extends AEBaseTileBlock implements ForgeChunkManager.LoadingCallback
{
    public BlockChunkloader() {
        super(Material.field_151573_f);
        ForgeChunkManager.setForcedChunkLoadingCallback((Object)AppEng.instance(), (ForgeChunkManager.LoadingCallback)this);
    }
    
    public void ticketsLoaded(final List<ForgeChunkManager.Ticket> tickets, final World world) {
    }
}
