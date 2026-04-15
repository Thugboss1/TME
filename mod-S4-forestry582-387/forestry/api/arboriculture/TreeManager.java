// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

public class TreeManager
{
    @Nullable
    public static ITreeRoot treeRoot;
    public static IWoodAccess woodAccess;
    @Nullable
    public static ITreeFactory treeFactory;
    @Nullable
    public static ITreeMutationFactory treeMutationFactory;
    @Nullable
    public static ICharcoalManager charcoalManager;
    @Deprecated
    public static List<ICharcoalPileWall> pileWalls;
    
    static {
        TreeManager.pileWalls = new ArrayList<ICharcoalPileWall>();
    }
}
