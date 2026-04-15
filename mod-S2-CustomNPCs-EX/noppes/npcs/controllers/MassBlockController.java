// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers;

import noppes.npcs.entity.EntityNPCInterface;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.controllers.data.BlockData;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class MassBlockController
{
    private static Queue<IMassBlock> queue;
    private static MassBlockController Instance;
    
    public MassBlockController() {
        MassBlockController.queue = new LinkedList<IMassBlock>();
        MassBlockController.Instance = this;
    }
    
    public static void Update() {
        final MassBlockController instance = MassBlockController.Instance;
        if (MassBlockController.queue.isEmpty()) {
            return;
        }
        final IMassBlock imb = MassBlockController.queue.remove();
        final World world = imb.getNpc().field_70170_p;
        final BlockPos pos = imb.getNpc().func_180425_c();
        final int range = imb.getRange();
        final List<BlockData> list = new ArrayList<BlockData>();
        for (int x = -range; x < range; ++x) {
            for (int z = -range; z < range; ++z) {
                if (world.func_175667_e(new BlockPos(x + pos.func_177958_n(), 64, z + pos.func_177952_p()))) {
                    for (int y = 0; y < range; ++y) {
                        final BlockPos blockPos = pos.func_177982_a(x, y - range / 2, z);
                        list.add(new BlockData(blockPos, world.func_180495_p(blockPos), null));
                    }
                }
            }
        }
        imb.processed(list);
    }
    
    public static void Queue(final IMassBlock imb) {
        final MassBlockController instance = MassBlockController.Instance;
        MassBlockController.queue.add(imb);
    }
    
    public interface IMassBlock
    {
        EntityNPCInterface getNpc();
        
        int getRange();
        
        void processed(final List<BlockData> p0);
    }
}
